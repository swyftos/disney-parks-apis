package com.disney.wdpro.support.international_phone_numbers;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class UICountry {
    private final String code;
    private String dialCode;
    private final String name;

    public UICountry(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public UICountry(String name, String code, String dialCode) {
        this.name = name;
        this.code = code;
        this.dialCode = dialCode;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }

    public String getDialCode() {
        return this.dialCode;
    }

    public String toString() {
        return this.name;
    }
}
