$(document).ready(function(){

    $(document).on("click", ".pages", function(){

        var rowidx = parseInt($(this).attr("id").split("_")[1])+1;
        var pagerow = rowidx * 5;

        listLoad(1, pagerow, rowidx);
    });

    $("#insertGo").on("click",function(){

        var datas = {
            "nickname" : $("#nickname").val(),
            "password" : $("#password").val(),
            "contents" : $("#contents").val()
        };

        $.ajax({
            url : "./insert",
            type: 'POST',
            data : datas,
            success : function () {
                location.reload();
            }
        });
    });

    $(document).on("click", ".update, .delete", function(){

        $("#passwordCheckGo").attr("chk",$(this).attr("id"));
    });

    $("#passwordCheckGo").on("click", function(){

        var chk = $(this).attr("chk").split("_");
        var id = chk[0];
        var idx = chk[1];
        var password = $("#passwordValue").val();
        var urls = "./"+id;

        console.log(id, idx, urls);

        var datas = {
            "idx" : parseInt(idx)
        };

        if (urls == "./update") {
            datas["nickname"] = $("#nickname_"+idx).val();
            datas["contents"] = $("#contents_"+idx).val();
        }

        passwordCheck(idx, password, function(){

            var datas = {
                "idx" : parseInt(idx)
            };

            if (urls == "./update") {
                datas["nickname"] = $("#nickname_"+idx).val();
                datas["contents"] = $("#contents_"+idx).val();
            }

            $.ajax({
                url : urls,
                type: 'POST',
                data : datas,
                success : function () {
                    location.reload();
                }
            });
        });
    });

    listLoad(1, 5, 1);
});

function listLoad(page, pagerow, rowidx) {

    var datas = {
        "page" : page,
        "pagerow" : pagerow
    };

    $.ajax({
        url : "./list",
        type: 'POST',
        data : datas,
        success : function (response) {

            $("#subListArea").html(makeSubListArea(pagerow, response, rowidx));
        }
    });
}

function makeSubListArea(pagerow, datas, rowidx) {

    var tags = "";

    for(var d in datas) {

        var data = datas[d];

        tags += '<li class="list-group-item" id="listArea" style="padding-bottom: 0px;">';
        tags += '<span class="input-group" style="display: inline-block;width:80%">';
        tags += '<input type="text" id="nickname_'+data.idx+'" class="form-control" value="'+data.nickname+'" style="width:20%;">';
        tags += '<input type="text" id="contents_'+data.idx+'" class="form-control" value="'+data.contents+'" style="width:80%;">';
        tags += '</span>';

        tags += '<span class="list-group btn-group" style="display: inline-block;margin-bottom: 15px;padding-top: -10px;margin-top: -10px;margin-left: 5px;">';
        tags += '<button id="update_'+data.idx+'" class="btn btn-warning update" data-toggle="modal" data-target="#passwordCheckArea" style="background-color:forestgreen;border-color:forestgreen">수정</button>';
        tags += '<button id="delete_'+data.idx+'" class="btn btn-danger delete" data-toggle="modal" data-target="#passwordCheckArea" style="background-color:indianred;border-color:indianred">삭제</button>';
        tags += '</span>';
        tags += '</li>';
    }

    if (datas.length >= pagerow) {
        tags += '<li>';
        tags += '<span class="input-group" style="display: block;padding-top: 18px;">';
        tags += '<button id="page_'+rowidx+'" class="btn btn-default pages" style="width: 526px;">더보기</button>';
        tags += '</span>';
        tags += '</li>';
    }
    return tags;
}

function passwordCheck(idx, password, callback) {

    var datas = {
        "idx" : parseInt(idx),
        "password" : password
    };

    $.ajax({
        url : './passwordCheck',
        type: 'POST',
        data : datas,
        success:function(data){

            $("#passwordValue").val("");

            if (data) {
                callback();
            } else {
                alert("비밀번호가 일치하지 않네요!");
                return;
            }
        }
    });
}