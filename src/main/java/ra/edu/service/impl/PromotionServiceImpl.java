package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.exception.BusinessException;
import ra.edu.model.dto.request.ApplyPromotionRequest;
import ra.edu.model.dto.request.PromotionRequest;
import ra.edu.model.entity.Orders;
import ra.edu.model.entity.Promotion;
import ra.edu.repository.OrderRepository;
import ra.edu.repository.PromotionRepository;
import ra.edu.service.PromotionService;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionServiceImpl
        implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Override
    public Promotion createPromotion(
            PromotionRequest request
    ) {

        Promotion promotion = Promotion.builder()
                .code(request.getCode())
                .discountPercent(
                        request.getDiscountPercent()
                )
                .isActive(request.getIsActive())
                .build();

        log.info("Tạo promotion thành công");

        return promotionRepository.save(promotion);
    }

    @Override
    public Orders applyPromotion(
            ApplyPromotionRequest request
    ) {

        if (request.getPromoCode()
                .equals("EXPIRED")) {

            throw new BusinessException(
                    "Mã giảm giá đã hết hạn"
            );
        }

        if (request.getPromoCode()
                .equals("CRASH")) {

            throw new NullPointerException(
                    "Lỗi hệ thống giả lập"
            );
        }

        Promotion promotion = promotionRepository
                .findByCode(request.getPromoCode())
                .orElseThrow(() ->

                        new BusinessException(
                                "Mã giảm giá không tồn tại"
                        )
                );

        if (!promotion.getIsActive()) {

            throw new BusinessException(
                    "Mã giảm giá đã bị vô hiệu hóa"
            );
        }

        Orders order = orderRepository
                .findById(request.getOrderId())
                .orElseThrow(() ->

                        new BusinessException(
                                "Order không tồn tại"
                        )
                );

        double discountAmount =
                order.getTotalAmount()
                        * promotion.getDiscountPercent()
                        / 100;

        order.setDiscountAmount(
                discountAmount
        );

        order.setFinalAmount(
                order.getTotalAmount()
                        - discountAmount
        );

        log.info("Áp dụng promotion thành công");

        return orderRepository.save(order);
    }
}