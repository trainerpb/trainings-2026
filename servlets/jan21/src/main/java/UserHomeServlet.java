import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sayan.model.User;

import java.io.IOException;

@WebServlet("/home")
public class UserHomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().println("<h1>User home</h1>");
        User u= (User) req.getAttribute("x");
        resp.getWriter().println("""
                <p>
                Account No: %s
                
                </p>
                """.formatted(u.getAccNo()));
    }
}
