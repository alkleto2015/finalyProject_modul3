
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.Date" %>

<html>
<head>
    <title>
    Привітання- Введіть своє ім`я
    </title>

    <style>
         body {
             margin: 0;
             height: 100vh;

             background-image: url("img2/sky2-3.png");
             background-size: cover;
             background-position: center;
             background-repeat: no-repeat;

             display: flex;
             flex-direction: column;
             justify-content: center;
             align-items: center;

             color: yellow;
             text-align: center;
         }

         .input-label {
             font-size: 32px;
             text-shadow: 0 0 10px cyan,
                          0 0 20px cyan,
                          0 0 40px cyan;
         }

        a {
            color: yellow;
            font-size: 20px;
            text-decoration: none;
            font-weight: bold;

            /* Для пульсаціі текста */
            animation: cosmicGlow 2s infinite;
        }

        a:hover {
            color: #ffff00;
        }

        h1 {
            font-size: 70px;
            text-shadow: 0 0 10px #00ffff,
                         0 0 20px #00ffff,
                         0 0 40px #00ffff;

            animation: cosmicGlow 2s infinite;
        }

        h2 {
            font-size: 50px;
            text-shadow: 0 0 10px #00ffff,
                         0 0 20px #00ffff,
                         0 0 40px #00ffff;

            animation: cosmicGlow 2s infinite;
        }

        h3 {
            font-size: 42px;
            text-shadow: 0 0 10px #00ffff,
                         0 0 20px #00ffff,
                         0 0 40px #00ffff;

            animation: cosmicGlow 2s infinite;
        }

        /* Пульсуюча анімация космічного світла */
        @keyframes cosmicGlow {
            0% {
                text-shadow: 0 0 10px #00ffff, 0 0 20px #00ffff, 0 0 40px #0088ff;
            }
            50% {
                text-shadow: 0 0 20px #00ffff, 0 0 40px #00ffff, 0 0 80px #0088ff;
            }
            100% {
                text-shadow: 0 0 10px #00ffff, 0 0 20px #00ffff, 0 0 40px #0088ff;
            }
        }

    </style>
</head>

<body>

<h1>Введіть своє ім`я, космічний мандрівник: </h1>

<%-- Форма отправляет данные на сервлет /user --%>
<form action="<%=request.getContextPath()%>/user" method="post">
    <input type="text" name="username" placeholder="Ваше ім'я">
    <input type="submit" value="OK">
</form>

<%
 Date currentDate = new Date();
%>
<p>Поточна дата і час: <%=currentDate%></p>

</body>
</html>