package com.javarush;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LoseAndBridgeServlet3Test {

    @Test
    void testRejectChoice() throws Exception {

        Lose_And_BridgeServlet3 servlet = new Lose_And_BridgeServlet3();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("choice")).thenReturn("reject");
        when(request.getRequestDispatcher("/WEB-INF/lose.jsp"))
                .thenReturn(dispatcher);

        servlet.doGet(request, response);

        verify(dispatcher).forward(request, response);
    }

    @Test
    void testAcceptChoice() throws Exception {

        Lose_And_BridgeServlet3 servlet = new Lose_And_BridgeServlet3();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("choice")).thenReturn("accept");
        when(request.getRequestDispatcher("/WEB-INF/bridge.jsp"))
                .thenReturn(dispatcher);

        servlet.doGet(request, response);

        verify(dispatcher).forward(request, response);
    }

    @Test
    void testDefaultChoice() throws Exception {

        Lose_And_BridgeServlet3 servlet = new Lose_And_BridgeServlet3();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("choice")).thenReturn("other");
        when(request.getRequestDispatcher("/finalyProject_modul3/index.jsp"))
                .thenReturn(dispatcher);

        servlet.doGet(request, response);

        verify(dispatcher).forward(request, response);
    }
}

