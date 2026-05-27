package ra.edu.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromotionRequest {

    @NotNull
    private Long orderId;

    @NotBlank
    private String promoCode;
}