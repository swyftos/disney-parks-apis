package com.disney.wdpro.payments.models;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public class TokenizedCard implements Serializable {
    private static final long serialVersionUID = -6229692727139583336L;
    private String cardProductName;

    @SerializedName("masked")
    private String displayNumber;
    private boolean isDisneyVisa;
    private IssuerNameEnum issuer;
    private String token;
    private CardTypeEnum type;

    public String getDisplayCardNumber() {
        return this.displayNumber;
    }

    public IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    public String getToken() {
        return this.token;
    }

    public CardTypeEnum getType() {
        return this.type;
    }

    public boolean isDisneyVisa() {
        return this.isDisneyVisa;
    }

    public String getCardProductName() {
        return this.cardProductName;
    }
}
