package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.ApplyPromotionRequest;
import ra.edu.model.dto.request.PromotionRequest;
import ra.edu.model.dto.response.ApiSuccessResponse;
import ra.edu.service.PromotionService;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<?> createPromotion(
            @Valid
            @RequestBody
            PromotionRequest request
    ) {

        return new ResponseEntity<>(

                ApiSuccessResponse.builder()
                        .success(true)
                        .message(
                                "Tạo promotion thành công"
                        )
                        .data(
                                promotionService
                                        .createPromotion(request)
                        )
                        .status(HttpStatus.CREATED)
                        .build(),

                HttpStatus.CREATED
        );
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyPromotion(
            @Valid
            @RequestBody
            ApplyPromotionRequest request
    ) {

        return new ResponseEntity<>(

                ApiSuccessResponse.builder()
                        .success(true)
                        .message(
                                "Áp dụng mã giảm giá thành công"
                        )
                        .data(
                                promotionService
                                        .applyPromotion(request)
                        )
                        .status(HttpStatus.OK)
                        .build(),

                HttpStatus.OK
        );
    }
}