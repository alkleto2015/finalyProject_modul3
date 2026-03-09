package com.javarush;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/user")
public class UserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {

        // Отримуємо ім'я пользователя юзер з форми
        String username = request.getParameter("username");

        // Перевірка,що ім'я не пусте
        if(username == null || username.trim().isEmpty()){
            username = "Космічний мандрівник"; // дефолтне ім'я
        }

        // Создаємо сессію та зберігаємо ім'я
        HttpSession session = request.getSession();
        session.setAttribute("username", username);

        // Forward на welcome.jsp в WEB-INF
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/welcome.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        // якщо хтось зайшов на /user напрямую — редирект на index.jsp
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }
}





