package com.txt;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        response.setContentType("text/html");

        if(role.equals("admin") && username.equals("admin") && password.equals("1234")) {
            response.sendRedirect("admin.html");
        }
        else if(role.equals("user") && username.equals("user") && password.equals("1234")) {
            response.sendRedirect("user.html");
        }
        else {
            response.getWriter().println("<h3>Invalid Login</h3>");
            response.getWriter().println("<a href='Login.html'>Try Again</a>");
        }
    }
}