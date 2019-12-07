package x.y.z.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
public class Julystudyboard {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    public Long idx;
    public String nickname;
    public String content;
    public String password;
    public LocalDateTime createdate;
    public LocalDateTime updatedate;
    public int isShow = 1;
    public int isDelete = 0;
}
