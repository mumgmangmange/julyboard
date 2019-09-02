package x.y.z.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import x.y.z.entity.Julystudyboard;

import javax.transaction.Transactional;
import java.util.List;

@Transactional
public interface JulystudyboardRepository extends JpaRepository<Julystudyboard, Integer> {

    List<Julystudyboard> findAllByIsShowAndIsDeleteOrderByCreatedateDesc(Integer isShow, Integer isDelete);

    @Modifying
    @Query("update Julystudyboard t set t.content = :content, t.nickname = :nickname where t.idx = :idx")
    int update(@Param("content") String content, @Param("nickname") String nickname, @Param("idx") Integer idx);

    @Modifying
    @Query("update Julystudyboard t set t.isShow = 0, t.isDelete = 1 where t.idx = :idx")
    int deleteUpdate(@Param("idx") Integer idx);

    Boolean existsByIdxAndPassword(@Param("idx") Integer idx, @Param("password") String password);
}
