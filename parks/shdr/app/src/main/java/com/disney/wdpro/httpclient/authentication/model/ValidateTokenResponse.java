package com.disney.wdpro.httpclient.authentication.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ValidateTokenResponse {
    private String code;
    private ValidateTokenData data;
    private String msg;

    public static class ValidateTokenData {
        private String accessToken;
        private long accessTokenExpiration;
        private long accessTokenExpireIn;
        private String refreshToken;
        private long refreshTokenExpiration;
        private long refreshTokenExpireIn;
        private String swid;

        public String getAccessToken() {
            return this.accessToken;
        }

        public long getAccessTokenExpiration() {
            return this.accessTokenExpiration;
        }

        public long getAccessTokenExpireIn() {
            return this.accessTokenExpireIn;
        }

        public String getRefreshToken() {
            return this.refreshToken;
        }

        public long getRefreshTokenExpiration() {
            return this.refreshTokenExpiration;
        }

        public long getRefreshTokenExpireIn() {
            return this.refreshTokenExpireIn;
        }

        public String getSwid() {
            return this.swid;
        }

        public void setAccessToken(String str) {
            this.accessToken = str;
        }

        public void setAccessTokenExpiration(long j) {
            this.accessTokenExpiration = j;
        }

        public void setAccessTokenExpireIn(long j) {
            this.accessTokenExpireIn = j;
        }

        public void setRefreshToken(String str) {
            this.refreshToken = str;
        }

        public void setRefreshTokenExpiration(long j) {
            this.refreshTokenExpiration = j;
        }

        public void setRefreshTokenExpireIn(long j) {
            this.refreshTokenExpireIn = j;
        }

        public void setSwid(String str) {
            this.swid = str;
        }
    }

    public String getCode() {
        return this.code;
    }

    public ValidateTokenData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setData(ValidateTokenData validateTokenData) {
        this.data = validateTokenData;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
