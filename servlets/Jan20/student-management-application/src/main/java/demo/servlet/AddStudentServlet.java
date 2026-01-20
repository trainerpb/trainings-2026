package demo.servlet;


import demo.dal.StudentDBService;
import demo.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    private StudentDBService studentDBService=new StudentDBService();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String roll=req.getParameter("roll");
        String name=req.getParameter( "name");
        String stream=req.getParameter("stream");
        String age=req.getParameter("age");
        Student student=new Student();
        student.setName(name);
        student.setRoll(roll);

        //...
        // To-DO:
        // do this for other fields




        // finally, pass the student object (create a student class), to an ArrayList
        studentDBService.add(student);

        PrintWriter out=resp.getWriter();

        out.println("<h1 style='color:green'>Added student</h1>");


    }
}