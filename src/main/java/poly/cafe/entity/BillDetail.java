package poly.cafe.entity;

import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class BillDetail {
 private Long id;
 private Long billId;
 private String drinkId;
 private double unitPrice;
 private double discount;
 private int quantity;
 
 private String drinkName;
}

