package com.disney.wdpro.hybrid_framework.ui.sync;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Token implements Serializable {
    private String accessToken;
    private String swid;

    public Token(String str, String str2) {
        this.accessToken = str;
        this.swid = str2;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getSwid() {
        return this.swid;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setSwid(String str) {
        this.swid = str;
    }
}
