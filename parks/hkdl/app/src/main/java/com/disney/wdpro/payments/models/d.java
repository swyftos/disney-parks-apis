package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class d implements Serializable {
    private static final long serialVersionUID = 6833983025565485979L;

    @SerializedName("masked")
    private String displayNumber;
    private String securityCode;
    private String token;
    private g30.a type;
    public Boolean removable = Boolean.TRUE;
    public Boolean balanceFailure = Boolean.FALSE;

    public d(String str, g30.a aVar, String str2) {
        this.token = str;
        this.type = aVar;
        this.securityCode = str2;
    }
}
