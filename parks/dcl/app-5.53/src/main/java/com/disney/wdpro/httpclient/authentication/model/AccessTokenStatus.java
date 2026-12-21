package com.disney.wdpro.httpclient.authentication.model;

import com.google.common.base.Strings;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class AccessTokenStatus {
    public static final String INVALID_TOKEN_ERROR = "invalid_token";
    public static final String MISSING_TOKEN_ERROR = "missing_token";
    private final String accessToken;
    private final String error;
    private final int highTrustExpiresIn;
    private final int refreshTtl;
    private final int tokenTtl;

    public AccessTokenStatus(String str, int i, int i2, int i3, String str2) {
        this.accessToken = str;
        this.tokenTtl = i;
        this.refreshTtl = i2;
        this.highTrustExpiresIn = i3;
        this.error = str2;
    }

    public AccessTokenStatus(String str, String str2) {
        this(str, 0, 0, 0, str2);
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public int getTokenTtl() {
        return this.tokenTtl;
    }

    public int getRefreshTtl() {
        return this.refreshTtl;
    }

    public int getHighTrustExpiresIn() {
        return this.highTrustExpiresIn;
    }

    public String getError() {
        return this.error;
    }

    public boolean isAccessTokenValid() {
        return this.tokenTtl > 0;
    }

    public boolean isRefreshTokenValid() {
        return this.refreshTtl > 0;
    }

    public boolean isHighTrust() {
        return this.highTrustExpiresIn > 0;
    }

    public boolean hasError() {
        return !Strings.isNullOrEmpty(this.error);
    }
}
