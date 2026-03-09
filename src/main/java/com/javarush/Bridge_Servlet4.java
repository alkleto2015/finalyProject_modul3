package com.javarush;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/Bridge_Servlet4")
public class Bridge_Servlet4 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {

        String choice = request.getParameter("choice");

        if ("reject".equals(choice)) {

            request.getRequestDispatcher("/WEB-INF/lose_bridge.jsp")
                    .forward(request, response);
        } else if ("accept".equals(choice)) {

            request.getRequestDispatcher("/WEB-INF/who_are_you.jsp")
                    .forward(request, response);
        } else {

            request.getRequestDispatcher("/finalyProject_modul3/index.jsp")
                    .forward(request, response);
        }
    }
}


