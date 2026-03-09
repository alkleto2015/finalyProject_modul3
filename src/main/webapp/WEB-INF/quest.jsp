<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Квест - Початок</title>

    <style>
        body {
            margin: 0;
            height: 100vh;
            background-image: url("img3/sky3.png");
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
            font-size: 50px;
            text-shadow: 0 0 10px #00ffff,
                         0 0 20px #00ffff,
                         0 0 40px #00ffff;
        }
        /* класс кнопка */
        .button {
            display: inline-block;
            margin: 15px;
            padding: 15px 40px;
            font-size: 24px;
            font-weight: bold;
            color: black;
            background: linear-gradient(45deg, #ffff00, #ffcc00);
            border-radius: 40px;
            text-decoration: none;
            box-shadow: 0 0 15px #ffff00,
                        0 0 30px #ffcc00;
            transition: all 0.2s ease;
        }

        /* Еффект кнопки */
        .button:hover {
            transform: scale(1.1);
            box-shadow: 0 0 30px #ffff00,
                        0 0 60px #ffcc00;
        }

        .button:active {
            transform: scale(1.2);
        }

        .result {
            margin-top: 30px;
            font-size: 32px;
            color: cyan;
            text-shadow: 0 0 10px cyan,
                         0 0 20px cyan;
        }

        .lose {
            color: red;
            text-shadow: 0 0 10px red,
                         0 0 20px darkred;
        }

     </style>
</head>

<body>

<h1>Ви втрачаєте пам'ять...
<br>Прийняти виклик НЛО???</h1>

<!-- Кнопки передают параметр choice -->
<a href="Lose_And_BridgeServlet3?choice=accept" class="button">Прийняти виклик</a>
<a href="Lose_And_BridgeServlet3?choice=reject" class="button">Відхилити виклик</a>

</body>
</html>