package x.y.z.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import x.y.z.dto.JulyDto;
import x.y.z.dto.JulyDto.RequestDto;
import x.y.z.service.JulyService;

import java.util.List;

@RestController
public class JulyController {

    @Autowired private JulyService julyService;

    /**
     * 메인화면
     */
    @GetMapping("/")
    public ModelAndView main() {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("main");
        return mv;
    }


    /**
     * 리스트 호출
     */
    @PostMapping("/list")
    public List<JulyDto.ListResponse.Listdata> mainList(@RequestParam("page") Integer page, @RequestParam("pagerow") Integer pagerow) {
        return this.julyService.list(page, pagerow).getBoardlist();
    }


    /**
     * 등록
     * */
    @PostMapping(value = "/insert")
    public void insert(@ModelAttribute RequestDto requestDto) {
        this.julyService.insert(requestDto.getNickname(), requestDto.getContents(), requestDto.getPassword());
    }

    /**
     * 수정
     */
    @PostMapping(value = "/update")
    public @ResponseBody Integer update(@ModelAttribute RequestDto requestDto) {
        return this.julyService.update(requestDto.getIdx(), requestDto.getNickname(), requestDto.getContents());
    }

    /**
     * 삭제
     */
    @PostMapping(value = "/delete")
    public @ResponseBody Integer delete(@RequestParam("idx") Integer idx) {
        return this.julyService.delete(idx);
    }

    /**
     * 비밀번호 확인
     */
    @PostMapping(value = "/passwordCheck")
    public @ResponseBody Boolean passwordCheck(Integer idx, String password) {
        return this.julyService.passwordCheck(idx, password);
    }
}
