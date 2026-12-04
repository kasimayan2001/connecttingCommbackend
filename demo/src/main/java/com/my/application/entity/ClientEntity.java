package com.my.application.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Clientdata")
public class ClientEntity {
@Id
    @GeneratedValue
    @Column(name = "SNO")
    private long sno;
    @Column(name = "date")
    private String date="";

    @Column(name = "customerName")
    private String customerName="";

    @Column(name = "numberOfBags")
    private String numberOfBags="";

    @Column(name = "bagRate")
    private String bagRate="";

    @Column(name = "PaddyType")
    private String paddyType="";

    @Column(name = "rateOfBags")
    private String rateOfBags="";

    @Column(name = "commission")
    private String commission="";

    @Column(name = "commissionAmount")
    private String commissionAmount="";

    @Column(name = "subofcommission")
    private String subofcommission="";
}
