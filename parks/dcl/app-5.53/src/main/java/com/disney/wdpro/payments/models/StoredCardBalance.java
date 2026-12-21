package com.disney.wdpro.payments.models;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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
