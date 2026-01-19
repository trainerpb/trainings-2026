package demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Arrays;

@WebServlet("/hello")
public class MyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out=resp.getWriter();
//        String a=req.getParameter("name");
//        String b=req.getParameter("friend");
//        String c=req.getParameter("anotherFriend");
//
//        System.out.println("Name is "+a);
//        System.out.println("Name friend is "+b);
//        System.out.println("Name another friend is "+c);
//
//        out.println("<h1>Welcome time is "+ LocalDateTime.now() +"</h1>");
//        out.println("<ol>Friends list <li>"+ a +"</li><li>"+ b +"</li><li>"+ c +"</li></ol>");

        String name=req.getParameter("name");
        String gender=req.getParameter("gender");
        String age=req.getParameter("age");
        String[] l=req.getParameterValues("language");
        String stream=req.getParameter("batch");
        String response="""
        Name: %s
        Age : %s
        Languages : %s
        Stream: %s
        Gender: %s
        """;
        System.out.println(gender.length());
        out.print("<div>"+
                String.format(response,name,age, Arrays.toString(l),stream,gender)
                +"</div>");


    }
}
