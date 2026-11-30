package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class l implements Serializable {
    private static final long serialVersionUID = 2709690201273349192L;
    private String countryCode;

    @SerializedName("digits")
    private String phoneNumber;

    public l(String str, String str2) {
        this.countryCode = str;
        this.phoneNumber = str2;
    }

    public String a() {
        return this.countryCode;
    }

    public String b() {
        return this.phoneNumber;
    }

    public void c(String str) {
        this.countryCode = str;
    }

    public void d(String str) {
        this.phoneNumber = str;
    }
}
