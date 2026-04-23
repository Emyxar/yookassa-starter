package ru.emyxar.yookassastarter.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.emyxar.yookassastarter.dto.createPayment.CreatePaymentRq;
import ru.emyxar.yookassastarter.dto.createPayment.CreatePaymentRs;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class YookassaPaymantClient {

    @Value("${yookassa.credential.shopId}")
    private String shopId;
    @Value("${yookassa.credential.secretKey}")
    private String secretKey;

    @Value("${yookassa.service.createPayment}")
    private String createPaymentUrl;

    private final RestTemplate restTemplate;

    public CreatePaymentRs createPayment(CreatePaymentRq rq){
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(shopId, secretKey);
        headers.set("Idempotence-Key", UUID.randomUUID().toString());
        headers.set("Content-Type", "application/json");

        HttpEntity<CreatePaymentRq> entity = new HttpEntity<>(rq, headers);
        return restTemplate.exchange(createPaymentUrl, HttpMethod.POST, entity, CreatePaymentRs.class).getBody();
    }
}
