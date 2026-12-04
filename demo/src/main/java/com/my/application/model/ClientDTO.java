package com.my.application.model;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {
    private long sno;
    private String date ;
    private String customerName;
    private String numberOfBags;
    private String bagRate;
    private String paddyType;
    private String rateOfBags;
    private String commission;
    private String commissionAmount;
    private String subofcommission;
}
