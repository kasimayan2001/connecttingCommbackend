package com.my.application.entity;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DirectpurchaseEntity {
    @Id
    @Column(name = "SNO")
    @GeneratedValue
    private long sno;
    @Column(name = "DATE")
    private String date ="";
    @Column(name = "CUSTOMER_NAME")
    private String customerName = "";
    @Column(name = "NOOFBAGS")
    private String noOfBags = "";
    @Column (name = "PaddyType")
    private String paddyType="";
    @Column(name = "RATEPERBAGS")
    private String ratePerBags ="";
    @Column (name = "WEIGHTBRIDGEWEIGHT")
    private String weighbridgeweight;
    @Column (name = "BAGSWEIGHT")
    private String bagweight;
    @Column (name = "KILO")
    private String kilo ="";
    @Column(name = "KILORATE")
    private String kilorate="";
   @Column (name = "TOTAL")
    private String total;
}
