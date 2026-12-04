
package com.my.application.model;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DirectpurchaseDTO {

    private long sno;
    private String date = "";
    private String customerName = "";
    private String noOfBags = "";
    private String paddyType = "";
    private String ratePerBags = "";
    private String weighbridgeweight = "";
    private String bagweight = "";
    private String kilo = "";
    private String kilorate = "";
    private String total = "";
}
