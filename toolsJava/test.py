"""Exercise all five menu actions and rejection paths in one Java process."""
import subprocess

steps = [
    ("1", "Декан: Анна Орлова"),
    ("2", "В штате: 4"),
    ("3", "Всего: 80 ч"),
    ("4 13 1 40", "Всего: 120 ч"),
    ("4 13 1 40", "уже участвует"),
    ("4 12 1 0", "положительными"),
    ("4 14 1 40", "Нужен научный сотрудник"),
    ("4 99 1 40", "Сотрудник не найден"),
    ("4 12 2 15", "Проект не найден"),
    ("4 x", "Введите целое число"),
    ("3", "Всего: 120 ч"),
    ("5 11 102", "Анна Орлова"),
    ("5 11 102", "уже есть"),
    ("5 13 101", "Только преподаватель"),
    ("5 12 999", "Неизвестный курс"),
]
answers = "\n".join(keys.replace(" ", "\n") for keys, _ in steps) + "\n0\n"
log = subprocess.check_output(["java", "-cp", "out", "Main"], input=answers, encoding="utf-8")
segments = log.split("Выбор > ")[1:-1]
assert len(segments) == len(steps), log
for (keys, expected), segment in zip(steps, segments):
    assert expected in segment, (keys, expected, segment)
assert "Вера Соколова — 40 ч" in segments[3]
assert segments[11].count("Статистика") == 2
print(f"OK: {len(steps)} scenarios")
