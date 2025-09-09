<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Registration Form</title>
  <style>
    body {
        font-family: Arial, sans-serif;
        background: #f2f2f2;
        margin: 0;
        padding: 0;
    }

    .box {
        background: #fff;
        max-width: 400px;
        margin: 50px auto;
        padding: 25px;
        border-radius: 12px;
        box-shadow: 0px 4px 15px rgba(0,0,0,0.1);
    }

    .box h3 {
        font-size: 15px;
        font-weight: 500;
        margin-bottom: 15px;
        color: #333;
    }

    .box span {
        display: block;
        margin-bottom: 6px;
        font-weight: bold;
        color: #444;
    }

    .box input {
        width: 100%;
        padding: 10px;
        font-size: 14px;
        border: 1px solid #ccc;
        border-radius: 8px;
        outline: none;
        transition: 0.3s;
    }

    .box input:focus {
        border-color: #007bff;
        box-shadow: 0px 0px 6px rgba(0,123,255,0.3);
    }

    .box button {
        width: 100%;
        padding: 12px;
        background: #007bff;
        color: #fff;
        border: none;
        border-radius: 8px;
        font-size: 16px;
        cursor: pointer;
        transition: 0.3s;
    }

    .box button:hover {
        background: #0056b3;
    }
  </style>
</head>
<body>

<form action="register" method="post">
   <div class="box">
      <h3>
         <span>Enter your id:</span>
         <input type="number" placeholder="Enter id here" name="id" required>
      </h3>
      
      <h3>
         <span>Enter your name:</span>
         <input type="text" placeholder="Enter name here" name="name" required>
      </h3>
      
      <h3>
         <span>Enter your salary:</span>
         <input type="number" placeholder="Enter salary here" name="salary" required>
      </h3>
      
      <h3>
         <span>Enter your address:</span>
         <input type="text" placeholder="Enter address here" name="address" required>
      </h3>
      
      <h3>
         <button type="register">register</button>
      </h3>
      
      <h1 style="color: green;">${msg }</h1>
   </div>
</form>

</body>
</html>
