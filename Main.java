package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

    final static void CURRENT_YEAR = 2026;
    static List<Integer> agesStudentList = new ArrayList<>();

    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Saludos estudiantes de Java"

        String[] namesStudents = {"Juan", "Maria", "Pedro", "Ana", "Luis"};
        int[] birthYears {2000, 1998, 2002, 1995, 2001};

        showMessage(GREETING_MESSAGE);


        List<int[]> agesStudentList = new ArrayList<>();

    }

    void showMessage(String message) {
        System.out.println(message);
    }
    static int calcutateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    static List<Integer> fillAgesList(int [] birthYears) {;
        for (int birthYear : birthYears) {
            int age = calcutateAge(birthYear);
            agesStudentList.add(age);
        }
        return agesStudentList;
    }
static void liststudents(string[]nameStudentes, List<integer> agesStudent)
    System.out.println("Lista de estudiantes");
    for (int i =0;i<nameStudents.length;i++){
        System.out.println(nameStudentes[i]+"-Edad:"+agesStudent.get(i));
    }


}