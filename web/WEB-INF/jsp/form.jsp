<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Calcular IMC</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f0f2f5; }
        h1 { color: #2c3e50; }
        .container {
            background: white;
            padding: 30px;
            border-radius: 8px;
            max-width: 420px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #333; }
        input, select {
            width: 100%;
            padding: 9px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .btn {
            padding: 10px 25px;
            background-color: #27ae60;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 15px;
        }
        .btn:hover { background-color: #219150; }
        a { color: #2980b9; }
    </style>
</head>
<body>
    <h1>Calcular &Iacute;ndice de Masa Corporal</h1>
    <div class="container">
        <form:form method="POST"
                   action="${pageContext.request.contextPath}/calcular"
                   modelAttribute="persona">
            <div class="form-group">
                <label>Nombre:</label>
                <form:input path="nombre" placeholder="Ingrese su nombre"/>
            </div>
            <div class="form-group">
                <label>Edad:</label>
                <form:input path="edad" type="number" placeholder="Ej: 25"/>
            </div>
            <div class="form-group">
                <label>Altura (cm):</label>
                <form:input path="altura" type="number" step="0.1" placeholder="Ej: 170"/>
            </div>
            <div class="form-group">
                <label>Peso (kg):</label>
                <form:input path="peso" type="number" step="0.1" placeholder="Ej: 70"/>
            </div>
            <div class="form-group">
                <label>Sexo:</label>
                <form:select path="sexo">
                    <form:option value="Masculino">Masculino</form:option>
                    <form:option value="Femenino">Femenino</form:option>
                </form:select>
            </div>
            <button type="submit" class="btn">Calcular IMC</button>
        </form:form>
    </div>
    <br/>
    <a href="${pageContext.request.contextPath}/">&larr; Ver registros</a>
</body>
</html>
