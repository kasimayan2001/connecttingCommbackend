package com.my.application.entity;
import lombok.*;
import javax.persistence.*;
@Entity
@Data
@Getter
@Setter
@Table(name = "CUSTOMERDATAS")
@NoArgsConstructor
@AllArgsConstructor
public class CustomerEntity {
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
    @Column (name = "KILO")
    private String kilo ="";
    @Column(name = "KILORATE")
    private String kilorate="";
    @Column(name = "TOTALOF_BAG_AND_RATE")
    private String totalofbagsandrate ="";
    @Column(name = "COMMISSION_PERCENT")
    private String  commissionPercent;
    @Column(name = "COMMISSION_AMOUNT")
    private String commissionAmount;
    @Column(name = "SUB_COMMISSION")
    private String subofcommission="";
    @Column(name = "TRANSPORT_BAGS")
    private String transportbags="";
    @Column(name = "TRPBAGS")
    private String trpbags=""; //Transport amount per bags;
    @Column(name = "TRAMOUNT")
    private String tramount=""; //Transport amount;
    @Column (name = "SUB_TRANSPORT")
    private String suboftransport="";
    @Column(name = "LABOUR_BAGS")
    private String labourbags="";
    @Column(name = "LRPBAGS")
    private String lrpbags=""; //Labour amount per bags;
    @Column(name = "LRAMOUNT")
    private String lramount=""; //Labour amount;
    @Column(name = "SUB_LABOUR")
    private String suboflabour="";
    @Column(name = "TOTAL_AMOUNT")
    private String totalamount="";

}

