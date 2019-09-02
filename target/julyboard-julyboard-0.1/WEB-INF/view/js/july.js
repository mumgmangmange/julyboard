$(document).ready(function(){

    $(".updateGo, .deleteGo").on("click",function(){
        $("#passwordCheckGo").attr("chk",$(this).attr("class"));
    });

    $("#passwordCheckGo").on("click", function(){

        var chk = $(this).attr("chk").split(" ")[2];
        var id = $("."+chk).attr("id");
        var idx = id.split("_")[1];
        var password = $("#passwordValue").val();
console.log(chk,id,idx,password);

        passwordCheck(idx, password, function(){

            var urls = "./deleteGo";
            var datas = {
                "idx" : parseInt(idx)
            };

            if ($("#passwordCheckGo").attr("chk") == ".updateGo") {
                datas["nickname"] = $("#nickname_"+idx).val();
                datas["contents"] = $("#contents_"+idx).val();
                urls = "./updateGo";
            }
console.log(urls,datas);
            $.ajax({
                url : urls,
                type: 'POST',
                data : datas,
                success:function(data){

                    console.log("data>>",data);

                    if (data) {
                        location.reload();
                    }
                    $("#passwordCheckArea").modal('hide');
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
console.log(data);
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