package com.go.disney.disneycruise.onboard.data.globaleagle.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalEagleRequestTokenBody {

    @SerializedName("key")
    private String key;

    @SerializedName("secret")
    private String secret;

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getSecret() {
        return this.secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }
}
