package ru.emyxar.yookassastarter.dto.createPayment;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import ru.emyxar.yookassastarter.dto.Amount;
import ru.emyxar.yookassastarter.dto.Confirmation;
import ru.emyxar.yookassastarter.dto.MethodData;

@Data
public class CreatePaymentRq {
    private Amount amount;
    @JsonProperty("payment_method_data")
    private MethodData paymentMethodData;
    private Boolean capture;
    private Confirmation confirmation;
    private String description;
}
