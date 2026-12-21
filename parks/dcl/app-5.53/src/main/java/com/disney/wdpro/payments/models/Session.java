package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class Session implements Serializable {
    private static final long serialVersionUID = 3998923467259334100L;
    private Map<String, Object> clientSettings;
    private Map<String, Object> financialSettings;
    private String id;

    public Content getContent() {
        return null;
    }

    public Guest getUser() {
        return null;
    }

    public Map<String, Object> getClientSettings() {
        return this.clientSettings;
    }

    public Map<String, Object> getFinancialSettings() {
        return this.financialSettings;
    }

    public String getId() {
        return this.id;
    }
}
