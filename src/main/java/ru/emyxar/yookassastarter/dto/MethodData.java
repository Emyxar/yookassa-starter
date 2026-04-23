package ru.emyxar.yookassastarter.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MethodData {
    private String id;
    private Boolean saved;
    private String type;
    @JsonProperty("sbp_operation_id")
    private String sbpOperationId;
}
