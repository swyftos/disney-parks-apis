package com.disney.wdpro.hybrid_framework.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TokenModel {
    private String guestToken;
    private boolean isTokenExpire;
    private String tokenType;

    public String getGuestToken() {
        return this.guestToken;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    public boolean isTokenExpire() {
        return this.isTokenExpire;
    }

    public void setGuestToken(String str) {
        this.guestToken = str;
    }

    public void setTokenExpire(boolean z) {
        this.isTokenExpire = z;
    }

    public void setTokenType(String str) {
        this.tokenType = str;
    }
}
