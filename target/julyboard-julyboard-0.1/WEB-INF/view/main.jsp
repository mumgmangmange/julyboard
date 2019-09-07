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

<div class="panel panel-default">
    <!-- Default panel contents -->
    <div class="panel-heading">2019년 7월 30일 부터 만들기 시작한 방명록이지</div>
    <div class="panel-body">
        <form method="POST" action="/insertGo" name="frm">
            <table>
                <tbody>
                    <tr>
                        <td>닉네임</td>
                        <td>
                            <input class="form-control" type="text" name="nickname">
                        </td>
                        <td rowspan="2" style="padding-left: 5px;padding-right: 5px;text-align:center;">
                            <button type="submit" name="insertGo" class="btn btn-success">등록</button>
                        </td>
                    </tr>
                    <tr>
                        <td>비밀번호</td>
                        <td>
                            <input class="form-control" type="password" name="password">
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3">
                            <textarea class="form-control" style="width:500px;" name="contents"></textarea>
                        </td>
                    </tr>
                </tbody>
            </table>
        </form>
    </div>

    <!-- List group -->
    <ul class="list-group">
        <c:forEach varStatus="i" items="${boardlists}">
            <li class="list-group-item" id="listArea">
                <span class="input-group">
                    <input type="text" id="nickname_${boardlists[i.index].idx}" class="form-control" value="${boardlists[i.index].nickname}" style=width:100px;">
                    <input type="text" id="contents_${boardlists[i.index].idx}" class="form-control" value="${boardlists[i.index].contents}" style=width:300px;">
                    <button id="update_${boardlists[i.index].idx}" class="btn btn-warning updateGo" data-toggle="modal" data-target="#passwordCheckArea">수정</button>
                    <button id="delete_${boardlists[i.index].idx}" class="btn btn-danger deleteGo" data-toggle="modal" data-target="#passwordCheckArea">삭제</button>
                </span>
            </li>
        </c:forEach>
        <li>
            <span class="input-group">
                <button id="page" class="btn btn-default pages" style="width: 526px;" val="1">더보기</button>
            </span>
        </li>
    </ul>

</div>
<%@include file="password.jsp"%>

</body>
</html>
