public class Main {
    public static void main(String[] args) {
        Faculty faculty = new Faculty("Факультет компьютерных наук");
        Department software = faculty.addDepartment("ПиИТ");
        Department analytics = faculty.addDepartment("ИС");

        Dean dean = new Dean(101, "Крыловецкий А. А.", "-", "-");
        Lecturer lecturer = new Lecturer(102, "Чекмарев А. И.", "Языки программирования", "старший преподаватель");
        Researcher researcher = new Researcher(103, "Фролова В. В.", "Информационные системы");

        software.registerEmployee(lecturer);
        analytics.registerEmployee(researcher);
        faculty.appointDean(dean);

        Course course = new Course("Языки и системы программирования");
        course.assignLecturer(lecturer);

        ResearchProject project = new ResearchProject("Исследование возможностей платформы Moodle");
        boolean first = project.addParticipant(researcher, 32);
        boolean second = project.addParticipant(lecturer, 16);
        boolean duplicate = project.addParticipant(researcher, 10);
        boolean invalid = project.addParticipant(dean, -5);

        System.out.println("=== Университетская информационная система ===");
        System.out.println(faculty.getName());
        System.out.println("Декан: " + faculty.getDean().getFullName());
        for (Department department : faculty.getDepartments()) {
            System.out.println("\nКафедра: " + department.getName());
            for (Employee employee : department.getEmployees()) {
                System.out.printf("  №%d %s%n", employee.getId(), employee.getFullName());
            }
        }
        System.out.println("\nДисциплина: " + course.getTitle());
        System.out.println("Преподаватель: " + course.getLecturer().getFullName());

        System.out.println("\nНаучный проект: " + project.getTitle());
        for (Participation participation : project.getParticipants()) {
            System.out.printf("  %s — %d ч.%n",
                    participation.getResearcher().getFullName(), participation.getHours());
        }
        System.out.println("\nДобавление исследователя: " + result(first));
        System.out.println("Добавление преподавателя: " + result(second));
        System.out.println("Повторная запись: " + result(duplicate));
        System.out.println("Некорректные часы: " + result(invalid));

        if (!first || !second || duplicate || invalid || project.getParticipants().length != 2) {
            throw new IllegalStateException("Ошибка проверки участия");
        }
        System.out.println("\nПроверка пройдена: в проекте 2 участника.");
    }

    private static String result(boolean success) {
        return success ? "успешно" : "отказ";
    }
}
