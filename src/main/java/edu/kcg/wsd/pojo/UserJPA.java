//
// 此文件是由 Eclipse Implementation of JAXB v4.0.6 生成的
// 请访问 https://eclipse-ee4j.github.io/jaxb-ri 
// 在重新编译源模式时, 对此文件的所有修改都将丢失。
//


package edu.kcg.wsd.pojo;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Entity
@Table(name = "users")
public class UserJPA {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    @Column(name = "username", nullable = false, length = 100)
    private String name;

    @Column(name = "birthday", nullable = false, length = 100)
    private String birthday;

    @Column(name = "occupation", nullable = false, length = 150)
    private String occupation;

    @Column(name = "created_at")

    private LocalDateTime createdAt;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    @PrePersist

    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
