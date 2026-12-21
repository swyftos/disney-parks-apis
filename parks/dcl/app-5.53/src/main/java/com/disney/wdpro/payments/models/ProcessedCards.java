package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class ProcessedCards implements Serializable {
    private static final long serialVersionUID = -3020912484453988141L;
    private Map<String, BaseCardDetails> approved;
    private Map<String, BaseCardDetails> declined;
    private Map<String, ?> errors;
    private Map<String, BaseCardDetails> failed;
    private final String paidAmount;
    private String suggestedErrorKey;

    public Map<String, BaseCardDetails> getApproved() {
        return this.approved;
    }

    public Map<String, BaseCardDetails> getDeclined() {
        return this.declined;
    }

    public Map<String, BaseCardDetails> getFailed() {
        return this.failed;
    }

    public String getPaidAmount() {
        return this.paidAmount;
    }

    public Map<String, ?> getErrors() {
        return this.errors;
    }

    public String getSuggestedErrorKey() {
        return this.suggestedErrorKey;
    }
}
