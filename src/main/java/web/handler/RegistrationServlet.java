package web.handler;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.RegistrationService;

import java.io.IOException;

@SuppressWarnings("serial")
public class RegistrationServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

	    String fName = req.getParameter("fname");
	    String lName = req.getParameter("lname");
	    String email = req.getParameter("email");
	    String dob = req.getParameter("dob");

	    boolean result = RegistrationService.register(fName, lName, email, dob);

	    if (result) {
	        resp.getWriter().println(
	            "<html><head><title>success</title></head><body>Registration Success</body></html>"
	        );
	    } else {
	        resp.getWriter().println(
	            "<html><head><title>fail</title></head><body>Registration Failed</body></html>"
	        );
	    }
	}
}