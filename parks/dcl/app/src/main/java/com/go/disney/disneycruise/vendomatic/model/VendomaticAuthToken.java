package com.go.disney.disneycruise.vendomatic.model;

import com.disney.id.android.Token;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class VendomaticAuthToken {

    @SerializedName(Token.ACCESS_TOKEN)
    private String accessToken;

    @SerializedName("token_type")
    private String tokenType;

    public String getAccessTokenAsHeader() {
        return this.tokenType + " " + this.accessToken;
    }
}
