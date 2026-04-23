package ru.emyxar.yookassastarter.dto.createPayment;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import ru.emyxar.yookassastarter.dto.Amount;
import ru.emyxar.yookassastarter.dto.Confirmation;
import ru.emyxar.yookassastarter.dto.MethodData;
import ru.emyxar.yookassastarter.dto.Recipient;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreatePaymentRs {
    private String id;
    private String status;
    private Boolean paid;
    private Amount amount;
    private Confirmation confirmation;
    @JsonProperty("created_at")
    private String createdAt;
    private String description;
    private Object metadata;
    private Recipient recipient;
    private Boolean refundable;
    private Boolean test;
    @JsonProperty("payment_method")
    private MethodData paymentMethod;
}
