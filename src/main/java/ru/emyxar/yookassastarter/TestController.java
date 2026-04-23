package ru.emyxar.yookassastarter;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.emyxar.yookassastarter.dto.createPayment.CreatePaymentRq;
import ru.emyxar.yookassastarter.dto.createPayment.CreatePaymentRs;
import ru.emyxar.yookassastarter.service.YookassaPaymantClient;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final YookassaPaymantClient client;

    @PostMapping()
    public CreatePaymentRs createPaymentRs(@RequestBody CreatePaymentRq rq){
        return client.createPayment(rq);
    }
}
