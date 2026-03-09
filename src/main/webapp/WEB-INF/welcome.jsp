
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Ласкаво просимо!</title>
    <style>
        body {
            margin: 0;
            height: 100vh;
            background-image: url("img2/sky2-3.png");
            background-size: cover;
            background-position: center;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            color: yellow;
            text-align: center;
            font-family: Arial, sans-serif;
        }

        h1 {
            font-size: 60px;
            text-shadow: 0 0 10px #00ffff,
                         0 0 20px #00ffff,
                         0 0 40px #00ffff;
        }

        h2 {
            font-size: 50px;
            text-shadow: 0 0 10px #00ffff,
                         0 0 20px #00ffff,
                         0 0 40px #00ffff;
        }

        /* КНОПКА START */
        .start-button {
            display: inline-block;
            padding: 20px 60px;
            font-size: 40px;
            font-weight: bold;
            color: black;
            background: linear-gradient(45deg, #00ffff, #0088ff);
            border-radius: 50px;
            text-decoration: none;
            box-shadow: 0 0 20px #00ffff,
                        0 0 40px #0088ff;
            transition: all 0.3s ease;
        }

        .start-button {
            display: inline-block;
            padding: 15px 40px;       /* меньше кнопка */
            font-size: 28px;          /* меньше текст */
            font-weight: bold;
            color: black;
            background: linear-gradient(45deg, #ffff00, #ffcc00); /* жёлтый градиент */
            border-radius: 40px;
            text-decoration: none;

            box-shadow: 0 0 15px #ffff00,
                        0 0 30px #ffcc00;
        }

        .start-button:hover {
            transform: scale(1.3);
            transition: 0.2s;
        }

        .start-button:active {
            transform: scale(1.6);
        }

    </style>
</head>

<body>

<%
    String username = (String) session.getAttribute("username");
%>

<h1>Вітаю тебе, <%= username %> на нашому космічному квесті</h1>
<h2>Пристебнись,натисни на Start і летимо</h2>
<a href="<%=request.getContextPath()%>/QuestServlet2" class="start-button">
    START
</a>

</body>
</html>