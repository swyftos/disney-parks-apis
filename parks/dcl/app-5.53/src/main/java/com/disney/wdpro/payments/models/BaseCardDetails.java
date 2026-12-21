package com.disney.wdpro.payments.models;

import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class BaseCardDetails implements Serializable {
    private static final long serialVersionUID = -2235910031794807510L;
    protected Double amount;
    protected Map<String, String> confirmation;
    protected Boolean failedUnlock;
    protected IssuerNameEnum issuer;

    @SerializedName(alternate = {"savedToProfile"}, value = "saveToProfile")
    protected boolean saveToProfile = false;
    protected CardTypeEnum type;

    protected BaseCardDetails() {
    }

    public Map<String, String> getConfirmation() {
        return this.confirmation;
    }

    public void setConfirmation(Map<String, String> map) {
        this.confirmation = map;
    }

    public Boolean failedToUnlock() {
        return this.failedUnlock;
    }

    public Double getAmount() {
        return this.amount;
    }

    public void setAmount(Double d) {
        this.amount = d;
    }

    public boolean isSaveToProfile() {
        return this.saveToProfile;
    }

    public void setSaveToProfile(boolean z) {
        this.saveToProfile = z;
    }

    public IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    public void setIssuer(IssuerNameEnum issuerNameEnum) {
        this.issuer = issuerNameEnum;
    }

    public CardTypeEnum getType() {
        return this.type;
    }
}
