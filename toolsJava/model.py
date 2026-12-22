"""Generate Java declarations from this Visual Paradigm project and check javap output."""
import re
import sqlite3
import subprocess
from pathlib import Path

root = Path(__file__).resolve().parents[1]
db = sqlite3.connect((root / "University.vpp").as_uri() + "?mode=ro", uri=True)
assert db.execute("pragma integrity_check").fetchone() == ("ok",)
types = dict(db.execute("select id, name from model_element"))
parents = {"Lecturer": "ResearchAssociate", "ResearchAssociate": "Employee",
           "AdministrativeEmployee": "Employee"}
target = root / "generated"
target.mkdir(exist_ok=True)


def datatype(block, key="type"):
    direct = re.search(r'\b' + key + r'_string="([^"]+)"', block)
    reference = re.search(r"\b" + key + r"=<([^>]+)>", block)
    if direct:
        return direct[1].split(".")[-1]
    return types[reference[1]] if reference else "void"


def declarations(name, text):
    blocks = re.split(r'\n\t\t\{[^:]+:"(\w+)":(Operation|Attribute) \{', text)[1:]
    for field, kind, body in zip(*[iter(blocks)] * 3):
        if kind == "Attribute":
            t = datatype(body)
            if 'multiplicity="' in body and "*" in body:
                t = f"List<{t}>"
            yield f"{t} {field};"
        else:
            parts = re.split(r':"(\w+)":Parameter \{', body)
            args = [datatype(b) + " " + p for p, b in zip(parts[1::2], parts[2::2])]
            prefix = "" if name == field else datatype(parts[0], "returnType") + " "
            if name == "Main":
                prefix = "static " + prefix
                if field == "main":
                    args = ["String[] args"]
            yield f"{prefix}{field}({', '.join(args)})"


uml = ["@startuml", "hide empty members"]
for name, raw in db.execute("select name, definition from model_element where model_type='Class' order by name"):
    base = " extends " + parents[name] if name in parents else ""
    head = ("abstract " if name == "Employee" else "") + "class " + name
    members = list(declarations(name, raw.decode()))
    code = ["import java.util.*;", "import java.time.LocalDate;", head + base + " {"]
    for m in members:
        if m.endswith(";"):
            code.append("    " + m)
            continue
        init = ""
        if base and m.startswith(name + "("):
            args = "ssNo, name, email" + (", field, primary" if name == "Lecturer" else "")
            init = f"super({args}); "
        code.append("    " + m + " { " + init + "throw new UnsupportedOperationException(); }")
    (target / (name + ".java")).write_text("\n".join(code + ["}",""]), encoding="utf-8")
    if not (root / "out" / (name + ".class")).exists():
        continue
    compiled = subprocess.check_output(["javap", "-classpath", str(root / "out"), name], text=True)
    compiled = re.sub(r"java\.(lang|time|util)\.|\b(public|final) ", "", compiled)
    actual = [line.strip().rstrip(";") for line in compiled.splitlines() if line.startswith("  ")]
    expected = [re.sub(r" \w+(?=[,)])", "", m).rstrip(";") for m in members]
    if name == "Main":
        actual.remove("Main()")
    assert sorted(expected) == sorted(actual), (name, set(expected) ^ set(actual))
    uml.append(head + " {")
    uml.extend("  " + item for item in actual)
    uml.append("}")
    if base:
        assert head + base in compiled
        uml.append(parents[name] + " <|-- " + name)
if len(uml) > 2:
    links = (root / "toolsJava/links.txt").read_text(encoding="utf-8")
    (root / "diagrams/reverse.puml").write_text("\n".join(uml + [links, "@enduml", ""]), encoding="utf-8")
    print("Verified Java signatures against University.vpp")
