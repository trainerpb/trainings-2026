import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sayan.dal.DummyUserDBService;
import sayan.model.User;

import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    DummyUserDBService a = new DummyUserDBService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("username");
        String password = req.getParameter("password");
        User u = a.login(email,password);
        if(null==u){
            resp.getWriter().println("<h1 style='color:red'>Login Failed Try to Login Again</h1>");
            req.getRequestDispatcher("login.html").include(req,resp);
//            req.getServletContext().getRequestDispatcher("/login.html").forward(req,resp);
//            resp.sendRedirect("login.html");
            resp.getWriter().println("this line will not execute");
        }else{
//            resp.getWriter().println("welcome "+u.getEmail());
            req.setAttribute("x",u);
            req.getRequestDispatcher("/home").forward(req,resp);
//            resp.sendRedirect("home");
        }


    }
}
