package ru.emyxar.yookassastarter.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import ru.emyxar.yookassastarter.dto.Amount;
import ru.emyxar.yookassastarter.dto.Confirmation;
import ru.emyxar.yookassastarter.dto.enums.ConfirmationType;
import ru.emyxar.yookassastarter.dto.enums.CurrencyType;
import ru.emyxar.yookassastarter.dto.createPayment.CreatePaymentRq;
import ru.emyxar.yookassastarter.dto.createPayment.CreatePaymentRs;
import ru.emyxar.yookassastarter.service.YookassaPaymentClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.emyxar.yookassastarter.JsonUtils.fromJsonFile;

@ExtendWith(MockitoExtension.class)
public class CreatePaymentTest {

    @InjectMocks
    private YookassaPaymentClient client;

    @Mock
    private RestTemplate restTemplate;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(client, "shopId", "test");
        ReflectionTestUtils.setField(client, "secretKey", "test");
        ReflectionTestUtils.setField(client, "createPaymentUrl", "http://localhost");
    }

    @Test
    void createPaymentSuccess(){
        CreatePaymentRq mockReq = mockRequest();
        CreatePaymentRs mockResponse = fromJsonFile("createPayment/CreatePaymentRs.json", CreatePaymentRs.class);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreatePaymentRs.class)
        )).thenReturn(ResponseEntity.ok(mockResponse));

        CreatePaymentRs result = client.createPayment(mockReq);

        assertThat(result).isNotNull();
        assertThat(result.getId())
                .isEqualTo(mockResponse.getId());
        assertThat(result.getAmount())
                .isEqualTo(mockResponse.getAmount());

        verify(restTemplate).exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreatePaymentRs.class)
        );
    }

    private CreatePaymentRq mockRequest(){
        CreatePaymentRq rq = new CreatePaymentRq();

        Amount amount = new Amount();
        amount.setCurrency(CurrencyType.RUB);
        amount.setValue("100.0");

        Confirmation confirmation = new Confirmation();
        confirmation.setType(ConfirmationType.REDIRECT);
        confirmation.setReturnUrl("https://example.com");

        rq.setAmount(amount);
        rq.setCapture(true);
        rq.setConfirmation(confirmation);
        rq.setDescription("Заказ #1");

        return rq;
    }
}
