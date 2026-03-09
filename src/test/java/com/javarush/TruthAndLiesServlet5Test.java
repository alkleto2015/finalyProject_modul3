package com.javarush;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class TruthAndLiesServlet5Test {

    @Test
    void testRejectChoice() throws Exception {

        Truth_And_LiesServlet5 servlet = new Truth_And_LiesServlet5();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("choice")).thenReturn("reject");
        when(request.getRequestDispatcher("/WEB-INF/a_lie_about_you.jsp"))
                .thenReturn(dispatcher);

        servlet.doGet(request, response);

        verify(dispatcher).forward(request, response);
    }

    @Test
    void testAcceptChoice() throws Exception {

        Truth_And_LiesServlet5 servlet = new Truth_And_LiesServlet5();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("choice")).thenReturn("accept");
        when(request.getRequestDispatcher("/WEB-INF/the_truth_about you.jsp"))
                .thenReturn(dispatcher);

        servlet.doGet(request, response);

        verify(dispatcher).forward(request, response);
    }

    @Test
    void testDefaultChoice() throws Exception {

        Truth_And_LiesServlet5 servlet = new Truth_And_LiesServlet5();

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


