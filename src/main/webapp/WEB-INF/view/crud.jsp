<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div class="col-md-12">
    <div style="display: table;float:right;">
        <button type="button" name="insertGo" id="insertGo" class="btn btn-success" style="background-color:goldenrod;border-color:gold;margin-bottom: 5px;">등록</button>
    </div>
    <div>
        <span style="display: flex;">닉네임</span>
        <span><input class="form-control" type="text" name="nickname" id="nickname"></span>
    </div>
    <div>
        <span style="display: flex;">비밀번호</span>
        <span><input class="form-control" type="password" name="password" id="password"></span>
    </div>
    <div>
        <span style="display: flex;">내용</span>
        <span><textarea class="form-control" style="width:100%;height:20%" name="contents" id="contents"></textarea></span>
    </div>
</div>
<div class="col-md-12">
    <ul class="list-group" id="subListArea"></ul>
</div>

<%@include file="password.jsp"%>