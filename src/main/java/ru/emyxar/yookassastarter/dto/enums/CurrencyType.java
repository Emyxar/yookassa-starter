package ru.emyxar.yookassastarter.dto.enums;

public enum CurrencyType {
    RUB("RUB");

    private final String value;

    CurrencyType(String value) {
        this.value = value;
    }

    public String getValue(){
        return value;
    }
}
