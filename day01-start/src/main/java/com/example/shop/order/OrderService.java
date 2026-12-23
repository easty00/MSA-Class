package com.example.shop.order;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.shop.common.NotFoundException;
import com.example.shop.member.Member;
import com.example.shop.member.MemberRepository;
import com.example.shop.product.Product;
import com.example.shop.product.ProductRepository;

// 주문 서비스. 회원 확인 → 상품 확인 → 재고 차감 → 주문 저장
@Service
@RequiredArgsConstructor
public class OrderService {

    // TODO 2-3-2. 필요한 리포지토리 세 개를 주입받는다 (회원, 상품, 주문)
    private final MemberRepository memberRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    // TODO 2-3-3. 주문 생성: create(OrderRequest req)
    @Transactional
    public OrderResponse create(OrderRequest req) {
        //   ① 회원을 찾는다. 없으면 NotFoundException("회원이 없습니다")
        Member member = memberRepository.findById(req.memberId()).orElseThrow(() -> new NotFoundException("회원이 없습니다"));
        //   ② 상품을 찾는다. 없으면 NotFoundException("상품이 없습니다")
        Product product = productRepository.findById(req.productId()).orElseThrow(() -> new NotFoundException("상품이 없습니다"));
        //   ③ simulateProcessingTime() 을 부른다 (아래에 미리 만들어 둔 메서드)
        simulateProcessingTime();
        //   ④ 상품의 재고를 줄인다
        product.decreaseStock(req.quantity());
        //   ⑤ 주문을 저장하고 OrderResponse로 돌려준다
        Order order = Order.of(member, product, req.quantity());
        return OrderResponse.from(orderRepository.save(order));
    }    //   회원 확인부터 주문 저장까지가 한 트랜잭션으로 묶여야 한다



    // TODO 2-3-4. 회원별 주문 조회: listByMember(Long memberId)
    @Transactional(readOnly = true)
    public List<OrderResponse> listByMember(Long memberId) {
        return orderRepository.findByMemberId(memberId).stream().map(OrderResponse::from).toList();
    }

    // 실제 주문은 결제 확인처럼 시간이 걸리는 일을 한다. 여기서는 0.2초 기다리는 것으로 흉내 낸다
    // (미리 만들어 둔 메서드. 실습 A-3에서 주문 부하를 줄 때 이 0.2초가 쌓인다)
    private void simulateProcessingTime() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
