package demo.servlet;

import demo.dal.StudentDBService;
import demo.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/viewStudents")
public class StudentViewServlet extends HttpServlet {
    StudentDBService studentDBService=new StudentDBService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Student> students = studentDBService.findAll();
        String strHtmlResponse="<table border='1'><th></th>";

        for(Student s:students){
            strHtmlResponse+="<tr><td>"+s.getName()+"</td><td>"+s.getRoll()+"</td></tr>";
        }
        strHtmlResponse+="</table>";
        resp.getWriter().println(strHtmlResponse);

    }
}
