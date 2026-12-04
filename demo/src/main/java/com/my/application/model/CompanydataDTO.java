package com.my.application.model;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanydataDTO {
    private long id;
    private String companyname;
    private String gstNO;
    private String phonenumber;
    private String address;
    private String accountName;
    private String accountNumber;
    private String ifscCode;

}

