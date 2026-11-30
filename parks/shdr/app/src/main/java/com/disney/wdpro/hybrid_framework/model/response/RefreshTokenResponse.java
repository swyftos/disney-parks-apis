package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RefreshTokenResponse extends HybridResponse {
    private String guestToken;
    private String publicToken;

    public String getGuestToken() {
        return this.guestToken;
    }

    public String getPublicToken() {
        return this.publicToken;
    }

    public void setGuestToken(String str) {
        this.guestToken = str;
    }

    public void setPublicToken(String str) {
        this.publicToken = str;
    }
}
