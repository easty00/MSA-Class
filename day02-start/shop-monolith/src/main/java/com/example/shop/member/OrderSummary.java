package com.example.shop.member;

import java.time.LocalDateTime;

public record OrderSummary(
    Long id,
    Long memberId,
    Long productId,
    int quantity,
    LocalDateTime createdAt) {

}
