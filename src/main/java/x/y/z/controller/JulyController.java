package x.y.z.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import x.y.z.dto.JulyDto.RequestDto;
import x.y.z.service.JulyServices;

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
    public String insertGo(@ModelAttribute RequestDto requestDto) {
        this.julyServices.insert(requestDto.getNickname(), requestDto.getContents(), requestDto.getPassword());
        return "redirect:/";
    }

    /**
     * 수정
     */
    @PostMapping(value = "/updateGo")
    public String updateGo(@ModelAttribute RequestDto requestDto) {
        this.julyServices.update(requestDto.getIdx(), requestDto.getNickname(), requestDto.getContents());
        return "redirect:/";
    }

    /**
     * 삭제
     */
    @PostMapping(value = "/deleteGo")
    public String deleteGo(@RequestParam("idx") Integer idx) {
        this.julyServices.delete(idx);
        return "redirect:/";
    }

    /**
     * 비밀번호 확인
     */
    @PostMapping(value = "/passwordCheck")
    public @ResponseBody Boolean passwordCheck(Integer idx, String password) {
        return this.julyServices.passwordCheck(idx, password);
    }
}
