<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Record</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #f2f2f2;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    form {
        background: #fff;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 4px 8px rgba(0,0,0,0.2);
        width: 320px;
        text-align: center;
    }

    h3 {
        margin-bottom: 20px;
        font-size: 18px;
        color: #333;
    }

    span {
        display: block;
        margin-bottom: 8px;
        font-weight: bold;
    }

    input[type="number"] {
        width: 90%;
        padding: 10px;
        border: 1px solid #ccc;
        border-radius: 8px;
        outline: none;
        font-size: 16px;
        transition: 0.3s;
    }

    input[type="number"]:focus {
        border-color: #007BFF;
        box-shadow: 0 0 5px rgba(0,123,255,0.5);
    }

    button {
        margin-top: 15px;
        padding: 12px 25px;
        background: #ff4d4d;
        color: white;
        border: none;
        border-radius: 8px;
        font-size: 16px;
        cursor: pointer;
        transition: background 0.3s ease;
    }

    button:hover {
        background: #cc0000;
    }
</style>

</head>
<body>

<form action="delete" method="post">
    <div>
        <h3>
            <span>Enter your ID:</span>
            <input type="number" name="id" required>
        </h3>
        <h3>
            <button type="delete">delete</button>
        </h3>
    </div>
</form>

</body>
</html>
