package com.disney.wdpro.payments.models.enums;

import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public enum SessionTypeEnum implements Serializable {
    PAYMENT(PaymentsConstants.PAYMENT_KEY),
    REFUND("refund"),
    RECURRING_PAYMENT("recurringPayment"),
    VALIDATE_CARD(PaymentsConstants.VALIDATE_CARD);

    private final String value;

    SessionTypeEnum(String str) {
        this.value = str;
    }

    public static SessionTypeEnum fromValue(String str) {
        for (SessionTypeEnum sessionTypeEnum : values()) {
            if (sessionTypeEnum.value.equals(str)) {
                return sessionTypeEnum;
            }
        }
        throw new IllegalArgumentException(str);
    }

    public String value() {
        return this.value;
    }
}
