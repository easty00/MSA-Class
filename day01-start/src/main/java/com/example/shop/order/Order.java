package com.example.shop.order;

import com.example.shop.member.Member;
import com.example.shop.product.Product;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

// 주문 엔티티. 테이블 이름은 orders (order는 SQL 예약어라 쓸 수 없다)
@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO 2-1-1. 주문한 회원: Member를 @ManyToOne(지연 로딩)으로 참조한다. 컬럼 이름 member_id

    // TODO 2-1-2. 주문한 상품: Product를 @ManyToOne(지연 로딩)으로 참조한다. 컬럼 이름 product_id

    // TODO 2-1-3. 수량(quantity), 총액(totalPrice), 주문 시각(createdAt) 필드를 만든다

    // TODO 2-1-4. 정적 생성 메서드 of(member, product, quantity)
    //               총액 = 상품 가격 × 수량, 주문 시각 = 지금
}
