package demo.dal;

import demo.model.Student;

import java.util.ArrayList;
import java.util.List;

/**
 * Assumed dummy database
 */
public class StudentDBService {
    static List<Student> students=new ArrayList<>();

    public void add(Student student){
        System.out.println("StudentDBService.add-- Added student");
        students.add(student);
        System.out.println("StudentDBService.add-- Number of students : "+students.size());
    }

    public List<Student> findAll(){
        return students;
    }

}
