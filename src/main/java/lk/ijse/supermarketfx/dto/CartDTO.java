package lk.ijse.supermarketfx.dto;

import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
// OrderDetailsDTO
public class CartDTO {
    private String orderId;
    private String itemId;
    private int qty;
    private double unitPrice;
}
