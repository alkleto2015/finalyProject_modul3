package com.javarush;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/Lose_And_BridgeServlet3")
public class Lose_And_BridgeServlet3 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {

        String choice = request.getParameter("choice");

        if ("reject".equals(choice)) {

            request.getRequestDispatcher("/WEB-INF/lose.jsp")
                    .forward(request, response);
        } else if ("accept".equals(choice)) {

            request.getRequestDispatcher("/WEB-INF/bridge.jsp")
                    .forward(request, response);
        } else {

            request.getRequestDispatcher("/finalyProject_modul3/index.jsp")
                    .forward(request, response);
        }
    }
}

