package annotation_based_config;

import java.util.ArrayList;
import java.util.List;

public class LocalDatabase {
    static List<Student> listOfStudent =new ArrayList<>();

    public static void showStudents() {
        for (Student s: listOfStudent) {
           s.showStudentDetails();
        }
    }
}
