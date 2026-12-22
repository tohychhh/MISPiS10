import java.util.*;
import java.time.LocalDate;
public class Main {
    static University sample() {
        var university = new University("Университет");
        var systems = new Institute("информационных систем", "ул. Учебная, 1");
        var applied = new Institute("прикладной математики", "ул. Учебная, 2");
        var databases = new Course(101, "Базы данных", 4);
        var statistics = new Course(102, "Статистика", 2);
        university.addCourse(databases);
        university.addCourse(statistics);

        var orlova = new Lecturer(11, "Анна Орлова", "anna@example.org",
                "Базы данных", systems, databases);
        var kotov = new Lecturer(12, "Иван Котов", "ivan@example.org",
                "Моделирование", applied, statistics);
        var sokolova = new ResearchAssociate(13, "Вера Соколова", "vera@example.org",
                "Анализ данных", systems);
        sokolova.attach(applied);
        var belov = new AdministrativeEmployee(14, "Олег Белов", "oleg@example.org");
        for (Employee person : List.of(orlova, kotov, sokolova, belov)) university.register(person);

        university.faculties.add(new Faculty("Информатика", orlova, systems));
        university.faculties.add(new Faculty("Математика", kotov, applied));
        university.projects.add(new Project("Электронная библиотека",
                LocalDate.parse("2026-02-01"), LocalDate.parse("2026-12-31"), orlova, 80));
        return university;
    }

    static int read(Scanner input, String prompt) {
        System.out.print(prompt + " > ");
        String value = input.nextLine().strip();
        if (Boolean.getBoolean("demo.echo")) System.out.println(value);
        return Integer.parseInt(value);
    }

    static void structure(University u) {
        for (var faculty : u.faculties) {
            System.out.printf("%s  |  Декан: %s%n", faculty.name, faculty.dean.name);
            for (var unit : faculty.institutes)
                System.out.printf("   Кафедра %s  •  %s%n", unit.name, unit.address);
        }
    }

    static void projects(University u) {
        int number = 1;
        for (var project : u.projects) System.out.printf("%d. %s%n", number++, project.info());
    }

    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        var u = sample();
        var input = new Scanner(System.in);
        System.out.println("Университетская информационная система");
        System.out.println("Лабораторная № 10  •  Кончаков Антон  •  Группа 3\n");
        System.out.println("1  Факультеты и кафедры       4  Добавить участника проекта");
        System.out.println("2  Сотрудники и курсы         5  Назначить курс преподавателю");
        System.out.println("3  Проекты и часы             0  Выход\n");
        while (true) {
            try {
                switch (read(input, "Выбор")) {
                    case 0 -> { return; }
                    case 1 -> structure(u);
                    case 2 -> {
                        System.out.printf("В штате: %d%n", u.employeeCount());
                        for (var employee : u.employees) System.out.println(employee.info());
                    }
                    case 3 -> projects(u);
                    case 4 -> {
                        int person = read(input, "Код сотрудника");
                        int project = read(input, "Номер проекта");
                        int hours = read(input, "Часы");
                        u.enroll(person, project, hours);
                        System.out.println("Участник добавлен");
                        projects(u);
                    }
                    case 5 -> {
                        for (var item : u.courses) System.out.println(item.info());
                        int teacher = read(input, "Код преподавателя");
                        u.assignCourse(teacher, read(input, "Номер курса"));
                        System.out.println(u.findEmployee(teacher).info());
                    }
                    default -> System.out.println("Допустимые пункты меню: 0–5");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Введите целое число");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            } catch (NoSuchElementException end) {
                return;
            }
        }
    }
}
