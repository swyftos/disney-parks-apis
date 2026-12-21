package com.go.disney.disneycruise.onboard.data.globaleagle.model;

import com.go.disney.disneycruise.athome.utils.Constants;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GlobalEagleAccessToken {

    @SerializedName(Constants.TOKEN_KEY)
    private String token;

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
