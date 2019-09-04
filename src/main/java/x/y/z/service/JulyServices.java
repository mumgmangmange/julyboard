package x.y.z.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.*;
import org.springframework.stereotype.Service;
import x.y.z.dto.JulyDto;
import x.y.z.entity.Julystudyboard;
import x.y.z.repository.JulystudyboardRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class JulyServices {

    @Autowired JulystudyboardRepository julystudyboardRepository;
    @Autowired PasswordEncoder passwordEncoder;

    public JulyDto.listResponse list() {

        JulyDto.listResponse response = new JulyDto.listResponse();
        List<JulyDto.listResponse.boardlist> boardlists = new ArrayList<>();
        Pageable pageable = PageRequest.of(1, 55);

        List<Julystudyboard> lists = this.julystudyboardRepository.findAllByIsShowAndIsDeleteOrderByCreatedateDesc(1,0);

        for (Julystudyboard jsb : lists) {

            JulyDto.listResponse.boardlist boardlist = new JulyDto.listResponse.boardlist();

            boardlist.setContents(jsb.getContent());
            boardlist.setIdx(jsb.getIdx());
            boardlist.setNickname(jsb.getNickname());

            boardlists.add(boardlist);
        }

        response.setBoardlists(boardlists);
        return response;
    }

    public void insert(String nickName, String contents, String password) {

        Julystudyboard julystudyboard = new Julystudyboard();
        julystudyboard.setNickname(nickName);
        julystudyboard.setContent(contents);
        julystudyboard.setPassword(this.passwordEncoder.encode(password));

        this.julystudyboardRepository.save(julystudyboard);
    }

    public Integer update(Integer idx, String nickName, String contents) {
        return this.julystudyboardRepository.update(contents, nickName, idx);
    }

    public Integer delete(Integer idx) {
        return this.julystudyboardRepository.deleteUpdate(idx);
    }

    public Boolean passwordCheck(Integer idx, String password) {

        Julystudyboard julystudyboard = this.julystudyboardRepository.findAllByIdx(idx);

        if (this.passwordEncoder.matches(password, julystudyboard.getPassword())) {
            return true;
        }
        return false;
    }
}
