import java.io.*;             // ✅ Added import for IOException and PrintWriter
import javax.servlet.*;
import javax.servlet.http.*;

public class servlet extends HttpServlet {   // ✅ Better to use uppercase class name
    public void init() throws ServletException {
        System.out.println("Servlet Initialized");
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();   // ✅ Corrected capitalization
        out.println("<h2>Hello from My First Servlet!</h2>");
    }

    public void destroy() {
        System.out.println("Servlet Destroyed");
    }
}
