package com.javarush;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class UserServletTest {

    @Test
    void testDoPostWithUsername() throws Exception {

        UserServlet servlet = new UserServlet();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("username")).thenReturn("Alex");
        when(request.getSession()).thenReturn(session);
        when(request.getRequestDispatcher("/WEB-INF/welcome.jsp"))
                .thenReturn(dispatcher);

        servlet.doPost(request, response);

        verify(session).setAttribute("username", "Alex");
        verify(dispatcher).forward(request, response);
    }

    @Test
    void testDoPostWithEmptyUsername() throws Exception {

        UserServlet servlet = new UserServlet();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("username")).thenReturn("");
        when(request.getSession()).thenReturn(session);
        when(request.getRequestDispatcher("/WEB-INF/welcome.jsp"))
                .thenReturn(dispatcher);

        servlet.doPost(request, response);

        verify(session).setAttribute("username", "Космічний мандрівник");
        verify(dispatcher).forward(request, response);
    }
}



