package com.disney.wdpro.support.international_phone_numbers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UICountry {
    private final String code;
    private String dialCode;
    private final String name;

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
