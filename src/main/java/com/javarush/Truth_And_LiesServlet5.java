package com.javarush;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/Truth_And_LiesServlet5")
public class Truth_And_LiesServlet5 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {

        String choice = request.getParameter("choice");

        if ("reject".equals(choice)) {

            request.getRequestDispatcher("/WEB-INF/a_lie_about_you.jsp")
                    .forward(request, response);
        } else if ("accept".equals(choice)) {

            request.getRequestDispatcher("/WEB-INF/the_truth_about you.jsp")
                    .forward(request, response);
        } else {

            request.getRequestDispatcher("/finalyProject_modul3/index.jsp")
                    .forward(request, response);
        }
    }
}


