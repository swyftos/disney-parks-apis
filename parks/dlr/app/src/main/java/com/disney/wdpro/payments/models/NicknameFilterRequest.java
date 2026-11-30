package com.disney.wdpro.payments.models;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class NicknameFilterRequest implements Serializable {
    private static final long serialVersionUID = 8429683789691458901L;
    private String stringToCheck;

    public NicknameFilterRequest(String str) {
        this.stringToCheck = str;
    }

    public String getStringToCheck() {
        return this.stringToCheck;
    }

    public void setStringToCheck(String str) {
        this.stringToCheck = str;
    }
}
