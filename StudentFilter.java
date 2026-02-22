import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.*;

class Student {
    String name;
    int marks;
    String college;

    public Student(String name, int marks, String college) {
        this.name = name;
        this.marks = marks;
        this.college = college;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Marks: " + marks + ", College: " + college;
    }
}

public class StudentFilter {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Krishna", 90, "JJCET"));
        students.add(new Student("Krishna", 90, "JJ"));
        students.add(new Student("Elango", 85, "JJCET"));
        students.add(new Student("Krishna", 90, "IIT Madras"));
        students.add(new Student("Elango", 85, "IIT Madras"));
        Map<String, List<Student>> collegeMap = new LinkedHashMap<>();
        for (Student s : students) {
            collegeMap
                    .computeIfAbsent(s.college, k -> new ArrayList<>())
                    .add(s);
        }
        
        for (String college : collegeMap.keySet()) {
            System.out.println("College: " + college);
            for (Student s : collegeMap.get(college)) {
                System.out.println(s);
            }
            System.out.println(); 
        }
    }
}
