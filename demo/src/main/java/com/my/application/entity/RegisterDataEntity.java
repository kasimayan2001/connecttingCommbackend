package com.my.application.entity;
import lombok.*;
import javax.persistence.*;
@Entity
@Data
@Getter
@Setter
@Table(name = "REGISTERDATA")
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDataEntity {
    @Id
    @Column(name = "SNO")
    @GeneratedValue
    private int sno;
    @Column(name = "Username")
    private String username ="";
    @Column(name = "EmailId")
    private String emailId="";
    @Column(name = "Password")
    private String password="";
    @Column(name = "ConfirmPassword")
    private String confirmPassword="";
}

