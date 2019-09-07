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

    @Column(name="nickname")
    public String nickname;

    @Column(name="content")
    public String content;

    @Column(name="password")
    public String password;

    @Column(name="createdate")
    public Date createdate = new Date();

    @Column(name="updatedate")
    public Date updatedate = new Date();

    @Column(name="isShow")
    public int isShow = 1;

    @Column(name="isDelete")
    public int isDelete = 0;
}
