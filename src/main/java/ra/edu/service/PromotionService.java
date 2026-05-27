package ra.edu.service;

import ra.edu.model.dto.request.ApplyPromotionRequest;
import ra.edu.model.dto.request.PromotionRequest;
import ra.edu.model.entity.Orders;
import ra.edu.model.entity.Promotion;

public interface PromotionService {
    Promotion createPromotion(PromotionRequest request);
    Orders applyPromotion(ApplyPromotionRequest request);
}