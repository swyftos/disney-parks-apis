package com.disney.wdpro.httpclient.authentication.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RefreshTokenResponse {
    private String code;
    private RefreshTokenData data;
    private String msg;
    private String traceId;

    public static class RefreshTokenData {
        private String accessToken;
        private Integer accessTokenExpireIn;
        private String refreshToken;
        private Integer refreshTokenExpireIn;
        private String swid;

        public String getAccessToken() {
            return this.accessToken;
        }

        public Integer getAccessTokenExpireIn() {
            return this.accessTokenExpireIn;
        }

        public String getRefreshToken() {
            return this.refreshToken;
        }

        public Integer getRefreshTokenExpireIn() {
            return this.refreshTokenExpireIn;
        }

        public String getSwid() {
            return this.swid;
        }

        public void setAccessToken(String str) {
            this.accessToken = str;
        }

        public void setAccessTokenExpireIn(Integer num) {
            this.accessTokenExpireIn = num;
        }

        public void setRefreshToken(String str) {
            this.refreshToken = str;
        }

        public void setRefreshTokenExpireIn(Integer num) {
            this.refreshTokenExpireIn = num;
        }

        public void setSwid(String str) {
            this.swid = str;
        }
    }

    public String getCode() {
        return this.code;
    }

    public RefreshTokenData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setData(RefreshTokenData refreshTokenData) {
        this.data = refreshTokenData;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }
}
