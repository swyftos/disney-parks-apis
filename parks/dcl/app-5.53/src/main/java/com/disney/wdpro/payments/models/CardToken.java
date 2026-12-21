package com.disney.wdpro.payments.models;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class CardToken implements Serializable {
    private static final long serialVersionUID = 6833983025565485979L;
    private String securityCode;
    private String token;
    private CardTypeEnum type;

    public CardToken(String str, CardTypeEnum cardTypeEnum) {
        this.token = str;
        this.type = cardTypeEnum;
    }

    public CardToken(String str, CardTypeEnum cardTypeEnum, String str2) {
        this.token = str;
        this.type = cardTypeEnum;
        this.securityCode = str2;
    }

    public String getToken() {
        return this.token;
    }

    public CardTypeEnum getType() {
        return this.type;
    }

    public String getSecurityCode() {
        return this.securityCode;
    }
}
