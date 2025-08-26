package org.example.colors;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet(name = "ColorServlet", urlPatterns = {"/color"})
public class ColorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String color = req.getParameter("color");
        if (color != null) color = color.trim().toLowerCase();

        PrintWriter out = resp.getWriter();

        if ("red".equals(color) || "blue".equals(color)) {
            // Create or use existing session
            HttpSession session = req.getSession(true);
            boolean existed = session.getAttribute("color") != null;
            session.setAttribute("color", color);

            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Color Result</title></head>");
            out.println("<body style='font-family:system-ui,sans-serif;'>");
            out.printf("<h1 style='color:%s;'>Logged in with %s</h1>%n", color, color);
            out.printf("<p>Session %s.</p>%n", existed ? "existed" : "created");
            out.println("<p><a href='index.html'>Back</a> | <a href='color'>Check Status</a> | <a href='logout'>Logout</a></p>");
            out.println("</body></html>");
        } else {
            // Any other value → ensure session does NOT exist
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();

            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Color Result</title></head>");
            out.println("<body style='font-family:system-ui,sans-serif;'>");
            out.println("<h1>Only red or blue allowed</h1>");
            out.println("<p>Session not created.</p>");
            out.println("<p><a href='index.html'>Try again</a></p>");
            out.println("</body></html>");
        }
    }

    // GET /color → show whether a session exists, and its color if present
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession(false);

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Session Status</title></head>");
        out.println("<body style='font-family:system-ui,sans-serif;'>");

        if (session != null && session.getAttribute("color") != null) {
            String color = session.getAttribute("color").toString();
            out.printf("<h1 style='color:%s;'>You are logged in with %s</h1>%n", color, color);
            out.println("<p>Session existed.</p>");
        } else {
            out.println("<h1>No active session</h1>");
            out.println("<p>Session not created.</p>");
        }

        out.println("<p><a href='index.html'>Back</a> | <a href='logout'>Logout</a></p>");
        out.println("</body></html>");
    }
}
