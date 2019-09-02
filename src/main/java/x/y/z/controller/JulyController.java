package x.y.z.controller;

import com.sun.org.apache.xpath.internal.operations.Bool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import x.y.z.dto.JulyDto.RequestDto;
import x.y.z.entity.Julystudyboard;
import x.y.z.service.JulyServices;

import java.util.Objects;

@Controller
public class JulyController {

    @Autowired private JulyServices julyServices;

    /**
     * 메인리스트
     */
    @GetMapping("/")
    public ModelAndView main () {

        // 데이터와 뷰를 동시에 설정이 가능
        ModelAndView mv = new ModelAndView();
        mv.setViewName("main"); // 뷰의 이름
        mv.addObject("boardlists", this.julyServices.list().getBoardlists()); // 뷰로 보낼 데이터 값
        return mv;
    }

    /**
     * 등록
     * */
    @PostMapping(value = "/insertGo")
    public ModelAndView insertGo(@ModelAttribute RequestDto requestDto) {
        this.julyServices.insert(requestDto.getNickname(), requestDto.getContents(), requestDto.getPassword());
        return this.main();
    }

    /**
     * 수정
     */
    @PostMapping(value = "/updateGo")
    public Integer updateGo(@ModelAttribute RequestDto requestDto) {
        return this.julyServices.update(requestDto.getIdx(), requestDto.getNickname(), requestDto.getContents());
    }

    /**
     * 삭제
     */
    @PostMapping(value = "/deleteGo")
    public Integer deleteGo(@RequestParam("idx") Integer idx) {
        return this.julyServices.delete(idx);
    }

    /**
     * 비밀번호 확인
     */
    @PostMapping(value = "/passwordCheck")
    public @ResponseBody Boolean passwordCheck(Integer idx, String password) {
        return this.julyServices.passwordCheck(idx, password);
    }
}
