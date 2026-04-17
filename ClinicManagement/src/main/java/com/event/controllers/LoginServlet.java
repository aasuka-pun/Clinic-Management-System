package com.event.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.event.config.dbConfig;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String success = request.getParameter("success");

        if ("1".equals(success)) {
            request.setAttribute("success", "Registration successful! Please login.");
        }

        request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try (Connection conn = dbConfig.getConnection()) {

            String sql = "SELECT * FROM register WHERE Email=? AND Password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                HttpSession session = request.getSession();
                session.setAttribute("user", rs.getString("Name"));
                session.setAttribute("email", email);

                // ADMIN CHECK
                if ("anneya@gmail.com".equals(email) && "12345".equals(password)) {
                    session.setAttribute("role", "admin");
                    response.sendRedirect("admin");
                    return;
                }

                // USER
                session.setAttribute("role", "user");
                response.sendRedirect("dashboard");

            } else {

                request.setAttribute("error", "Invalid email or password");

                request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                        .forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("error", "Database error: " + e.getMessage());

            request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                    .forward(request, response);
        }
    }
}
