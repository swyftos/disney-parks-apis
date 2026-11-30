package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentResponse extends HybridResponse {
    private String selectedPaymentMethod;
    private String sessionId;

    public String getSelectedPaymentMethod() {
        return this.selectedPaymentMethod;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSelectedPaymentMethod(String str) {
        this.selectedPaymentMethod = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }
}
