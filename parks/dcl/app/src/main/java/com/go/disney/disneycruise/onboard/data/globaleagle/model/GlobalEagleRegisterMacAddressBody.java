package com.go.disney.disneycruise.onboard.data.globaleagle.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalEagleRegisterMacAddressBody {

    @SerializedName("expiresAt")
    private String expiresAt;

    @SerializedName("mac")
    private String mac;

    public String getMac() {
        return this.mac;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public String getExpiresAt() {
        return this.expiresAt;
    }

    public void setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
    }
}
