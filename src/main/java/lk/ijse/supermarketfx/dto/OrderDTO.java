package lk.ijse.supermarketfx.dto;

import lombok.*;

import java.sql.Date;
import java.util.ArrayList;



@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class OrderDTO {
    private String orderId;
    private String customerId;
    private Date orderDate;
    private ArrayList<CartDTO> cartList;
}
