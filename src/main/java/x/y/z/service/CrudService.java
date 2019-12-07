package x.y.z.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import x.y.z.dto.CrudDto;
import x.y.z.entity.Julystudyboard;
import x.y.z.repository.JulystudyboardRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class CrudService {

    @Autowired JulystudyboardRepository julystudyboardRepository;
    @Autowired PasswordEncoder passwordEncoder;

    public CrudDto.ListResponse list(Integer page, Integer pagerow) {

        CrudDto.ListResponse response = new CrudDto.ListResponse();
        List<CrudDto.ListResponse.Listdata> boardlists = new ArrayList<>();
        Pageable pageable = PageRequest.of((page-1), pagerow, new Sort(Sort.Direction.DESC, "idx"));

        List<Julystudyboard> lists = this.julystudyboardRepository.findAllByIsShowAndIsDeleteOrderByIdxDesc(1,0, pageable);

        for (Julystudyboard jsb : lists) {

            CrudDto.ListResponse.Listdata boardlist = new CrudDto.ListResponse.Listdata();

            boardlist.setContents(jsb.getContent());
            boardlist.setIdx(jsb.getIdx());
            boardlist.setNickname(jsb.getNickname());

            boardlists.add(boardlist);
        }

        response.setBoardlist(boardlists);
        return response;
    }

    public void insert(String nickName, String contents, String password) {

        Julystudyboard julystudyboard = new Julystudyboard();
        julystudyboard.setNickname(nickName);
        julystudyboard.setContent(contents);
        julystudyboard.setPassword(this.passwordEncoder.encode(password));

        this.julystudyboardRepository.save(julystudyboard);
    }

    public void update(Long idx, String nickName, String contents) {

        Julystudyboard julystudyboard = new Julystudyboard();
        julystudyboard.setIdx(idx);
        julystudyboard.setContent(contents);
        julystudyboard.setNickname(nickName);
        this.julystudyboardRepository.update(contents, nickName, idx);
    }

    public Integer delete(Long idx) {
        return this.julystudyboardRepository.deleteUpdate(idx);
    }

    public Boolean passwordCheck(Long idx, String password) {

        Julystudyboard julystudyboard = this.julystudyboardRepository.findAllByIdx(idx);

        if (this.passwordEncoder.matches(password, julystudyboard.getPassword())) {
            return true;
        }
        return false;
    }
}
