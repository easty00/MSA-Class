package com.example.shop.order;

// import com.example.shop.member.Member;
// import com.example.shop.product.Product;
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

    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "member_id", nullable = false)
    @Column(nullable = false)
    private Long memberId;

    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "product_id", nullable = false)
    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private int quantity;

    // @Column(nullable = false)
    // private int totalPrice;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public static Order of(Long memberId, Long productId, int quantity) {
        Order order = new Order();
        order.memberId = memberId;
        order.productId = productId;
        order.quantity = quantity;
        // order.totalPrice = product.getPrice() * quantity;
        order.createdAt = LocalDateTime.now();
        return order;
    }
}
