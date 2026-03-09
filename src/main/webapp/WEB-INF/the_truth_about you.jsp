
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Правда про себе!!!</title>
    <style>
         body {
                 margin: 0;
                 height: 100vh;
                 background-image: url("img9/sky9.png");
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

         .button {
                 display: inline-block;
                 margin: 15px;
                 padding: 18px 50px;
                 font-size: 26px;
                 font-weight: bold;
                 text-decoration: none;
                 color: #00ffff;

                 border: 2px solid #00ffff;
                 border-radius: 30px;

                 background: rgba(0, 0, 0, 0.4);
                 backdrop-filter: blur(5px);

                 box-shadow: 0 0 10px #00ffff,
                             0 0 20px #0088ff,
                       inset 0 0 15px #00ffff;

                 transition: all 0.3s ease;
         }

      /*Еффект на кнопку*/
         .button:hover {
                 transform: scale(1.15);
                 box-shadow: 0 0 20px #00ffff,
                             0 0 40px #0088ff,
                             0 0 80px #00ffff;
         }

         .button:active {
                 transform: scale(0.95);
         }

                          /* При наведенні мишки */
         .button:hover {
                 transform: scale(1.15);
                 color: yellow; /* текст загорается желтым */
                 box-shadow: 0 0 20px #00ffff,
                             0 0 40px #0088ff,
                             0 0 80px #ffff00; /* усиление свечения желтым */
         }

    </style>
</head>
<body>

<h1 style="color:yelow;">Вас повернули додому!!!</h1>
<h2 style="color:red;">ВІТАЮ - ЦЕ ПЕРЕМОГА!!!</h2>
<a href ="index.jsp" class="button">Почати знову</a>

</body>
</html>