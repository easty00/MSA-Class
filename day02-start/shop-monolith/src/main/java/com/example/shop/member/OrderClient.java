package com.example.shop.member;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(RestClient.Builder builder, 
                       @Value("${shop.order-service.url}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public List<OrderSummary> findByMemberId(Long memberId) {
        return restClient.get().uri("/orders?memberId={id}", memberId)
            .retrieve().body(new ParameterizedTypeReference<>() {});
    }
}
