package com.disney.wdpro.payments.models;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class StoredCardBalance implements Serializable {
    private static final long serialVersionUID = 1;
    protected Double amount;
    protected String cardClass;
    protected boolean error;
    protected String reason;

    protected StoredCardBalance() {
        this.error = false;
    }

    public Double getAmount() {
        return this.amount;
    }

    public String getCardClass() {
        return this.cardClass;
    }

    public String getReason() {
        return this.reason;
    }

    public Boolean hasError() {
        return Boolean.valueOf(this.error);
    }

    public boolean isSaveToProfile() {
        return this.error;
    }

    public void setAmount(Double d) {
        this.amount = d;
    }

    public void setCardClass(String str) {
        this.cardClass = str;
    }

    public void setError(boolean z) {
        this.error = z;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public StoredCardBalance(Double d, boolean z) {
        this.amount = d;
        this.error = z;
    }

    public StoredCardBalance(Double d, boolean z, String str) {
        this.amount = d;
        this.error = z;
        this.reason = str;
    }

    public StoredCardBalance(Double d, boolean z, String str, String str2) {
        this.amount = d;
        this.error = z;
        this.reason = str;
        this.cardClass = str2;
    }
}
