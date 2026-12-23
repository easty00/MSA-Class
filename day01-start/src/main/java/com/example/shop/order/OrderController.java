package com.example.shop.order;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

// 주문 API. POST /orders, GET /orders?memberId=1
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    // TODO 2-4-1. OrderService를 주입받는다
    private final OrderService orderService;

    // TODO 2-4-2. 주문 생성: POST /orders, 요청 본문은 OrderRequest(검증 포함), 응답 상태 201
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody OrderRequest req) {
        return orderService.create(req);
    }
    // TODO 2-4-3. 회원별 주문 조회: GET /orders?memberId=1
    @GetMapping
    public List<OrderResponse> list(@RequestParam Long memberId) {
        return orderService.listByMember(memberId);
    }

}
