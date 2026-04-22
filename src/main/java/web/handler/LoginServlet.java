package web.handler;

import java.io.IOException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.LoginService;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");   // MUST be password
        String dob = request.getParameter("dob");

        boolean result = LoginService.login(username, password, dob);

        if(result) {
            response.getWriter().println(
                "<html><head><title>success</title></head><body>Success</body></html>");
        } else {
            response.getWriter().println(
                "<html><head><title>fail</title></head><body>Fail</body></html>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        doPost(request, response);
    }
}