<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>test</title>
    <link rel="stylesheet" type="text/css" href="../css/bootstrap.css">
    <script type="text/javascript" src="../js/july.js"></script>
</head>
<body>

<div class="panel panel-default">
    <!-- Default panel contents -->
    <div class="panel-heading">Panel heading</div>
    <div class="panel-body">

        <table>
            <tbody>
                <tr>
                    <td></td>
                    <td>
                        <button id="registGo">등록</button>
                    </td>
                </tr>
                <tr>
                    <td>닉네임</td>
                    <td>
                        <input type="text">
                    </td>
                </tr>
                <tr>
                    <td>비밀번호</td>
                    <td>
                        <input type="password">
                    </td>
                </tr>
                <tr>
                    <td colspan="2">
                    <textarea style="width:300px;"></textarea>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>

    <!-- List group -->
    <ul class="list-group">
        <li class="list-group-item">
            <span class="input-group">
                <input type="text" style="display: inline-table;">
                <button id="updateGo" style="display: inline-table;">수정</button>
                <button id="deleteGo" style="display: inline-table;">삭제</button>
            </span>

        </li>
    </ul>
</div>

<div>
    <input type="password" placeholder="비밀번호 입력" style="display: inline-table;">
    <button id="passwordCheckGo" style="display: inline-table;">확인</button>
</div>

</body>
</html>
