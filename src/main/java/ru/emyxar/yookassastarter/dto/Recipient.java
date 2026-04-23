package ru.emyxar.yookassastarter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Recipient {
    @JsonProperty("account_id")
    private String accountId;
    @JsonProperty("gateway_id")
    private String gatewayId;
}
