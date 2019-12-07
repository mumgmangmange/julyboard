<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>test</title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/july/css/bootstrap.css" />">
    <meta charset="UTF-8">
    <script  src="http://code.jquery.com/jquery-latest.min.js"></script>
    <script type="text/javascript" src="<c:url value="/july/js/july.js" />"></script>
    <script type="text/javascript" src="<c:url value="/july/js/bootstrap.js" />"></script>
</head>
<body>

<div class="row">
    <div class="col-md-6">
        <%@include file="crud.jsp"%>
    </div>
    <div class="col-md-6">
    </div>
</div>

</body>
</html>
