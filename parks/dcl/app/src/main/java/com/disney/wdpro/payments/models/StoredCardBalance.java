package com.disney.wdpro.payments.models;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public class StoredCardBalance implements Serializable {
    private static final long serialVersionUID = 1;
    protected Double amount;
    protected boolean error = false;
    protected String reason;

    protected StoredCardBalance() {
    }

    public Double getAmount() {
        return this.amount;
    }

    public Boolean hasError() {
        return Boolean.valueOf(this.error);
    }

    public String getReason() {
        return this.reason;
    }
}
