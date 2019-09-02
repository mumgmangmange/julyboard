package x.y.z.entity;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
public class Julystudyboard {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    public int idx;

    @Column(name="nickname", nullable=true)
    public String nickname;

    @Column(name="content", nullable=true)
    public String content;

    @Column(name="password", nullable=true)
    public String password;

    @Column(name="createdate", nullable=true)
    public Date createdate = new Date();

    @Column(name="updatedate", nullable=true)
    public Date updatedate = new Date();

    @Column(name="isShow", nullable=true)
    public int isShow = 1;

    @Column(name="isDelete", nullable=true)
    public int isDelete = 0;
}
