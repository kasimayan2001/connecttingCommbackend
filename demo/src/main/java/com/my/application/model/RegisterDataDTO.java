package com.my.application.model;
import lombok.*;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDataDTO {
    private int sno;
    private String username;
    private String emailId;
    private String password;
    private String confirmPassword;
}