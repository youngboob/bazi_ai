package com.operationoracle.controllers;

import com.operationoracle.dao.FortunePoemDAO;
import com.operationoracle.dao.UserDAO;
import com.operationoracle.models.FortunePoem;
import com.operationoracle.models.User;
import com.operationoracle.services.AzureAiClient;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import javax.sql.DataSource;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;


//@WebServlet("/fortune")
public class FortuneServlet extends HttpServlet {
    private AzureAiClient aiClient;

    @Override
    public void init() throws ServletException {
        this.aiClient = new AzureAiClient();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/fortune.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        User user = (User) session.getAttribute("loggedInUser");
        DataSource dataSource = (DataSource) getServletContext().getAttribute("dataSource");
        UserDAO userDAO = new UserDAO(dataSource);
        FortunePoemDAO poemDAO = new FortunePoemDAO(dataSource);

        try {
            // Step 1: Get or calculate Bazi
            String bazi = user.getBaziEightCharacters();
            if (bazi == null || bazi.trim().isEmpty() || bazi.equals("Error: Could not parse AI response.")) {
                bazi = aiClient.getBaziPillars(user.getDateTimeOfBirth());
                userDAO.updateBazi(user.getId(), bazi);
                user.setBaziEightCharacters(bazi); // Update user object in session
                session.setAttribute("loggedInUser", user);
            }
            // Step 2: Deterministic algorithm for poem ID
            int poemId = getDeterministicPoemId(bazi, LocalDate.now());

            // Step 3: Fetch poem from DB
            FortunePoem poem = poemDAO.findById(poemId);
            if (poem == null) {
                throw new ServletException("Could not find fortune poem with ID: " + poemId);
            }

            // Step 4: Get user interests and request AI interpretation
            List<String> interests = Arrays.asList(request.getParameterValues("interests"));
            String language = request.getParameter("language");
            String interpretation = aiClient.getFortuneInterpretation(poem.getPoemText(), interests, language);

            // Step 5: Set attributes and forward to result page
            request.setAttribute("user", user);
            request.setAttribute("poem", poem);
            request.setAttribute("interpretation", interpretation);

            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/result.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Database error during fortune telling.", e);
        } catch (IOException e) {
            throw new ServletException("Error communicating with AI service.", e);
        }
    }

    private int getDeterministicPoemId(String bazi, LocalDate today) {
        String combinedString = bazi + ":" + today.toString();
        int hashCode = combinedString.hashCode();
        return (Math.abs(hashCode) % 96) + 1;
    }
}

