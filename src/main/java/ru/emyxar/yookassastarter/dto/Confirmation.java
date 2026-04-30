package ru.emyxar.yookassastarter.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import ru.emyxar.yookassastarter.dto.enums.ConfirmationType;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Confirmation {
    private ConfirmationType type;
    @JsonProperty("return_url")
    private String returnUrl;
    @JsonProperty("confirmation_url")
    private String confirmationUrl;
}
