package com.disney.wdpro.payments.models.enums;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public enum CardTypeEnum {
    CREDIT_CARD("CreditCard"),
    DEBIT_CARD("DebitCard"),
    GIFT_CARD("GiftCard"),
    REWARDS_CARD("RewardsCard"),
    DVIC("DisneyVisaInstantCredit");

    private final String value;

    CardTypeEnum(String str) {
        this.value = str;
    }

    public String value() {
        return this.value;
    }
}
