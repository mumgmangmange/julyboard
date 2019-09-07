<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>test</title>
    <link rel="stylesheet" type="text/css" href="<c:url value="/july/css/bootstrap.css" />">
    <script  src="http://code.jquery.com/jquery-latest.min.js"></script>
    <script type="text/javascript" src="<c:url value="/july/js/july.js" />"></script>
    <script type="text/javascript" src="<c:url value="/july/js/bootstrap.js" />"></script>
</head>
<body>

<div class="panel panel-default" style="text-align:center;">
    <!-- Default panel contents -->
    <div class="panel-heading">2019년 7월 30일 부터 만들기 시작한 방명록임다.</div>
    <div class="panel-body" style="display: inline-block;">
        <table>
            <tbody>
                <tr>
                    <td>닉네임</td>
                    <td>
                        <input class="form-control" type="text" name="nickname" id="nickname">
                    </td>
                    <td rowspan="2" style="padding-left: 5px;padding-right: 5px;text-align:center;">
                        <button type="button" name="insertGo" id="insertGo" class="btn btn-success">등록</button>
                    </td>
                </tr>
                <tr>
                    <td>비밀번호</td>
                    <td>
                        <input class="form-control" type="password" name="password" id="password">
                    </td>
                </tr>
                <tr>
                    <td colspan="3">
                        <textarea class="form-control" style="width:500px;" name="contents" id="contents"></textarea>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>

    <div class="row">
        <div class="col-md-12">
            <ul class="list-group" id="subListArea"></ul>
        </div>
    </div>
</div>
<%@include file="password.jsp"%>

</body>
</html>
