package ru.emyxar.yookassastarter.dto.enums;

public enum ConfirmationType {
    REDIRECT("redirect");

    private final String value;

    ConfirmationType(String value) {
        this.value = value;
    }

    public String getValue(){
        return value;
    }
}
