package com.my.application.model;



import lombok.*;

import javax.persistence.Column;


@Data

@Getter

@Setter

@NoArgsConstructor

@AllArgsConstructor



public class CustomerDTO {



    private int Sno;

    private String date;

    private String customerName;

    private String noOfBags;

    private String kilo ;

    private String kilorate;

    private String paddyType;

    private String ratePerBags;

    private String totalofbagsandrate;

    private String commissionPercent;

    private String commissionAmount;

    private String subofcommission;

    private String transportbags;

    private String trpbags; //Transport amount per bags;

    private String tramount; //Transport amount;

    private String suboftransport;

    private String labourbags;

    private String lrpbags; //Labour amount per bags;

    private String lramount; //Labour amount;

    private String suboflabour;

    private String totalamount;



}

