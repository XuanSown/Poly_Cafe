package poly.cafe.entity;

import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Drink {
 private String id;
 private String name;
 @Builder.Default
 private String image = "product.png";
 private double unitPrice;
 private double discount;
 private boolean available;
 private String categoryId;
}