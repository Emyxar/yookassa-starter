package ru.emyxar.yookassastarter.dto;

import lombok.Data;
import ru.emyxar.yookassastarter.dto.enums.CurrencyType;

@Data
public class Amount {
  private String value;
  private CurrencyType currency;
}

