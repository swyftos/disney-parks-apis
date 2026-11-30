package com.disney.wdpro.httpclient.authentication.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TokenResponse {
    private String access_token;
    private String assertion_type;
    private String client_id;
    private long expire_time;
    private int expires_in;
    private String grant_type;
    private String scope;
    private String token_type;

    public String getAccessToken() {
        return this.access_token;
    }

    public String getAssertionType() {
        return this.assertion_type;
    }

    public String getClientId() {
        return this.client_id;
    }

    public long getExpireTime() {
        return this.expire_time;
    }

    public int getExpiresIn() {
        return this.expires_in;
    }

    public String getGrantType() {
        return this.grant_type;
    }

    public String getScope() {
        return this.scope;
    }

    public String getTokenType() {
        return this.token_type;
    }

    public void setAccess_token(String str) {
        this.access_token = str;
    }

    public void setAssertionType(String str) {
        this.assertion_type = str;
    }

    public void setClientId(String str) {
        this.client_id = str;
    }

    public void setExpireTime(long j) {
        this.expire_time = j;
    }

    public void setExpiresIn(int i) {
        this.expires_in = i;
    }

    public void setGrantType(String str) {
        this.grant_type = str;
    }

    public void setScope(String str) {
        this.scope = str;
    }

    public void setTokenType(String str) {
        this.token_type = str;
    }
}
