package com.disney.wdpro.httpclient.authentication.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class DisneyToken {
    private final String ttl;
    private final String type;
    private final String value;

    public DisneyToken(String str, String str2, String str3) {
        this.type = str;
        this.value = str2;
        this.ttl = str3;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public String getTTL() {
        return this.ttl;
    }
}
