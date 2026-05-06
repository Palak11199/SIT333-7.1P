package web;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.ResourceHandler;
import org.eclipse.jetty.server.handler.HandlerList;

import org.eclipse.jetty.servlet.ServletContextHandler;
import web.handler.LoginServlet;
import web.handler.RegistrationServlet;
import web.handler.WelcomeServlet;

public class MyServer {

    private static final int PORT = 8082;

    public void start() throws Exception {

        Server server = new Server(PORT);

        // ✅ STATIC HTML FILES
        ResourceHandler resourceHandler = new ResourceHandler();
        resourceHandler.setResourceBase("D:/Down/java_projects/task7_1P/pages");
        resourceHandler.setWelcomeFiles(new String[]{"register.html"});
        resourceHandler.setDirectoriesListed(true);

        // ✅ SERVLETS
        ServletContextHandler servletHandler =
                new ServletContextHandler(ServletContextHandler.SESSIONS);
        servletHandler.setContextPath("/");
        servletHandler.addServlet(WelcomeServlet.class, "/welcome");
        servletHandler.addServlet(LoginServlet.class, "/login");
        servletHandler.addServlet(RegistrationServlet.class, "/reg");

        HandlerList handlers = new HandlerList();
        handlers.addHandler(resourceHandler);
        handlers.addHandler(servletHandler);

        server.setHandler(handlers);

        System.out.println("Server running at http://localhost:" + PORT);
        server.start();
        server.join();
    }

    public static void main(String[] args) throws Exception {
        new MyServer().start();
    }
}