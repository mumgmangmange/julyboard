package x.y.z.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import x.y.z.dto.CrudDto;
import x.y.z.dto.CrudDto.RequestDto;
import x.y.z.service.CrudService;

import java.util.List;

@RestController
public class CrudController {

    @Autowired private CrudService crudService;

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
    public List<CrudDto.ListResponse.Listdata> mainList(@RequestParam("page") Integer page, @RequestParam("pagerow") Integer pagerow) {
        return this.crudService.list(page, pagerow).getBoardlist();
    }


    /**
     * 등록
     * */
    @PostMapping(value = "/insert")
    public void insert(@ModelAttribute RequestDto requestDto) {
        this.crudService.insert(requestDto.getNickname(), requestDto.getContents(), requestDto.getPassword());
    }

    /**
     * 수정
     */
    @PostMapping(value = "/update")
    public @ResponseBody void update(@ModelAttribute RequestDto requestDto) {
        this.crudService.update(requestDto.getIdx(), requestDto.getNickname(), requestDto.getContents());
    }

    /**
     * 삭제
     */
    @PostMapping(value = "/delete")
    public @ResponseBody Integer delete(@RequestParam("idx") Long idx) {
        return this.crudService.delete(idx);
    }

    /**
     * 비밀번호 확인
     */
    @PostMapping(value = "/passwordCheck")
    public @ResponseBody Boolean passwordCheck(Long idx, String password) {
        return this.crudService.passwordCheck(idx, password);
    }
}
