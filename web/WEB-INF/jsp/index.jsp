<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Calculadora IMC - Registros</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f0f2f5; }
        h1 { color: #2c3e50; }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            background-color: #27ae60;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            margin-bottom: 20px;
        }
        .btn:hover { background-color: #219150; }
        table {
            border-collapse: collapse;
            width: 100%;
            background: white;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        th {
            background-color: #2c3e50;
            color: white;
            padding: 12px 15px;
            text-align: left;
        }
        td { padding: 10px 15px; border-bottom: 1px solid #ddd; }
        tr:hover { background-color: #f9f9f9; }
    </style>
</head>
<body>
    <h1>Calculadora IMC &mdash; Registros Guardados</h1>
    <a href="${pageContext.request.contextPath}/form" class="btn">+ Nuevo C&aacute;lculo</a>

    <table>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Edad</th>
            <th>Altura (cm)</th>
            <th>Peso (kg)</th>
            <th>Sexo</th>
            <th>IMC</th>
        </tr>
        <c:forEach items="${personas}" var="p">
            <tr>
                <td>${p.id}</td>
                <td>${p.nombre}</td>
                <td>${p.edad}</td>
                <td>${p.altura}</td>
                <td>${p.peso}</td>
                <td>${p.sexo}</td>
                <td>${p.imc}</td>
            </tr>
        </c:forEach>
        <c:if test="${empty personas}">
            <tr><td colspan="7" style="text-align:center; color:#999;">No hay registros.</td></tr>
        </c:if>
    </table>
</body>
</html>
