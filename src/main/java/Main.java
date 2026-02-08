public class Main {

    public static void main(String[] args) {

        System.out.println("Exersice 1");
        String fullName = "Ivanov Ivan Ivanovich";
        String[] fio = fullName.split(" ");
        String firstName = fio[0];
        String middleName = fio[1];
        String lastName = fio[2];
        System.out.println("Ф. И. О. сотрудника — " + fullName);
        System.out.printf("Ф. И. О. сотрудника — %s %s %s%n", firstName, middleName, lastName);
        System.out.println("___________________________");

        System.out.println("Exersice 2");
        fullName = "Ivanov Ivan Ivanovich";
        String fullNameBigLetter = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameBigLetter);
        System.out.println("___________________________");

        System.out.println("Exersice 3");
        fullName = "Иванов Семён Семёнович";
        String newName = fullName.replace("ё", "е");
        System.out.println("Ф. И. О. сотрудника — " + newName);
        System.out.println("___________________________");
    }
}
