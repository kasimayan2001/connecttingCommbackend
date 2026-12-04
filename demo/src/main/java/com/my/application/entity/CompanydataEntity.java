package com.my.application.entity;


import lombok.*;

import javax.persistence.*;
@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "companyname")
public class CompanydataEntity {
    @GeneratedValue
    @Id
    @Column(name = "ID")
   private int id;
    @Column(name = "Companyname" )
   private String companyname ="";
    @Column(name = "GSTNO")
   private String gstNO ="";
    @Column(name = "Phonenumber")
   private String phonenumber="";
    @Column(name = "Address")
   private String address="";
    @Column(name = "AccountName")
   private String accountName="";
    @Column(name = "AccountNumber")
    private String accountNumber="";
    @Column(name = "IFSCCode")
    private String ifscCode="";
}
