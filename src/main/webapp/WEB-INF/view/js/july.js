$(document).ready(function(){

    $(".pages").on("click",function(){

    });

    $(".updateGo, .deleteGo").on("click",function(){
        $("#passwordCheckGo").attr("chk",$(this).attr("class"));
    });

    $("#passwordCheckGo").on("click", function(){

        var chk = $(this).attr("chk").split(" ")[2];
        var id = $("."+chk).attr("id");
        var idx = id.split("_")[1];
        var password = $("#passwordValue").val();

        var urls = "./"+chk;
        var datas = {
            "idx" : parseInt(idx)
        };

        if (urls == "./updateGo") {
            datas["nickname"] = $("#nickname_"+idx).val();
            datas["contents"] = $("#contents_"+idx).val();
        }

        passwordCheck(idx, password, function(){

            var datas = {
                "idx" : parseInt(idx)
            };

            if (urls == "./updateGo") {
                datas["nickname"] = $("#nickname_"+idx).val();
                datas["contents"] = $("#contents_"+idx).val();
            }

            $.ajax({
                url : urls,
                type: 'POST',
                data : datas,
                success : function () {
                    console.log("완료!!");
                    location.reload();
                }
            });
        });
    });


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
});