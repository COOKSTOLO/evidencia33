<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resultado IMC</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f0f2f5; }
        h1 { color: #2c3e50; }
        .result-box {
            background: white;
            padding: 30px;
            border-radius: 8px;
            max-width: 420px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        .result-box p { margin: 8px 0; font-size: 15px; }
        hr { border: none; border-top: 1px solid #ddd; margin: 15px 0; }
        .label-imc { font-size: 16px; color: #555; }
        .imc-value { font-size: 2.5em; font-weight: bold; color: #27ae60; margin: 5px 0; }
        .clasificacion { font-size: 1.2em; color: #e67e22; font-weight: bold; }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
            margin-right: 8px;
            margin-top: 10px;
        }
        .btn-save  { background-color: #2980b9; }
        .btn-save:hover  { background-color: #1f6391; }
        .btn-nuevo { background-color: #27ae60; }
        .btn-nuevo:hover { background-color: #219150; }
        .btn-lista { background-color: #7f8c8d; }
        .btn-lista:hover { background-color: #636e72; }
    </style>
</head>
<body>
    <h1>Resultado del IMC</h1>
    <div class="result-box">
        <p><strong>Nombre:</strong> ${persona.nombre}</p>
        <p><strong>Edad:</strong> ${persona.edad} a&ntilde;os</p>
        <p><strong>Altura:</strong> ${persona.altura} cm</p>
        <p><strong>Peso:</strong> ${persona.peso} kg</p>
        <p><strong>Sexo:</strong> ${persona.sexo}</p>
        <hr/>
        <p class="label-imc">El &iacute;ndice de masa corporal es:</p>
        <p class="imc-value">${persona.imc}</p>
        <p class="clasificacion">${clasificacion}</p>
    </div>

    <!-- Formulario oculto para guardar en BD -->
    <form method="POST" action="${pageContext.request.contextPath}/guardar" style="display:inline;">
        <input type="hidden" name="nombre"  value="${persona.nombre}"/>
        <input type="hidden" name="edad"    value="${persona.edad}"/>
        <input type="hidden" name="altura"  value="${persona.altura}"/>
        <input type="hidden" name="peso"    value="${persona.peso}"/>
        <input type="hidden" name="sexo"    value="${persona.sexo}"/>
        <input type="hidden" name="imc"     value="${persona.imc}"/>
        <button type="submit" class="btn btn-save">Guardar en Base de Datos</button>
    </form>

    <a href="${pageContext.request.contextPath}/form"  class="btn btn-nuevo">Nuevo C&aacute;lculo</a>
    <a href="${pageContext.request.contextPath}/"      class="btn btn-lista">Ver Registros</a>
</body>
</html>
