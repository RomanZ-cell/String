public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = "Ivanov Ivan Ivanovich";
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        System.out.println("Задача 2");
        System.out.println(fullName.toUpperCase());

        System.out.println("Задача 3");
        fullName = "Иванов Семён Семёнович";
        String fullNameTrue = fullName.replace("ё", "e");
        System.out.println(fullNameTrue);

    }
    }
