package com.operationoracle.controllers;

import com.operationoracle.dao.UserDAO;
import com.operationoracle.models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.mindrot.jbcrypt.BCrypt;

import javax.sql.DataSource;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;

//@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DataSource dataSource = (DataSource) getServletContext().getAttribute("dataSource");
        UserDAO userDAO = new UserDAO(dataSource);

        User user = new User();
        user.setUsername(request.getParameter("username"));
        String plainPassword = request.getParameter("password");
        user.setBirthDate(Date.valueOf(request.getParameter("birth_date")));
        user.setBirthTime(Time.valueOf(request.getParameter("birth_time") + ":00"));

        String hashedPassword = BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
        user.setPasswordHash(hashedPassword);

        try {
            userDAO.saveUser(user);
            response.sendRedirect("login.jsp?success=true");
        } catch (SQLException e) {
            // Handle duplicate username or other SQL errors
            e.printStackTrace();
            response.sendRedirect("register.jsp?error=true");
        }
    }
}
