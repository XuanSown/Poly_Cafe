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

public class Bill {
 private Long id;
 private String username;
 private Integer cardId;
 @Builder.Default
 private Date checkin = new Date();
 private Date checkout;
 private int status;

}
