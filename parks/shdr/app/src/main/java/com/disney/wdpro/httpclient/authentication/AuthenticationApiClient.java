package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.CodeVerifyUtil;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.authentication.model.LogoutReminderResponse;
import com.disney.wdpro.httpclient.authentication.model.RefreshTokenResponse;
import com.disney.wdpro.httpclient.authentication.model.ValidateTokenResponse;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AuthenticationApiClient {
    private final HttpApiClient client;
    private final AuthEnvironment environment;

    private static class LoginRequest {
        private String countryCode;
        private String loginValue;
        private String password;
        private String regPhoneCountryCodeISO2;

        public LoginRequest(String str, String str2) {
            this.loginValue = str;
            this.password = str2;
        }

        public LoginRequest(String str, String str2, String str3) {
            this(str2, str3);
            this.countryCode = str;
        }

        public LoginRequest(String str, String str2, String str3, String str4) {
            this(str, str2, str3);
            this.regPhoneCountryCodeISO2 = str4;
        }
    }

    private static class LogoutReminderRequest {
        private String accessTokenValue;
        private String businessCode;
        private String channelCode;
        private String entryCode;

        public LogoutReminderRequest(String str, String str2, String str3) {
            this.channelCode = str;
            this.businessCode = str2;
            this.accessTokenValue = str3;
        }

        public String getAccessTokenValue() {
            return this.accessTokenValue;
        }

        public String getBusinessCode() {
            return this.businessCode;
        }

        public String getChannelCode() {
            return this.channelCode;
        }

        public String getEntryCode() {
            return this.entryCode;
        }

        public void setAccessTokenValue(String str) {
            this.accessTokenValue = str;
        }

        public void setBusinessCode(String str) {
            this.businessCode = str;
        }

        public void setChannelCode(String str) {
            this.channelCode = str;
        }

        public void setEntryCode(String str) {
            this.entryCode = str;
        }
    }

    private static class RefreshTokenRequest {
        private String businessCode;
        private String channelCode;
        private String nonce;
        private String refreshToken;
        private String signature;
        private long timestamp;

        public RefreshTokenRequest(String str, String str2, String str3, String str4, long j, String str5) {
            this.refreshToken = str;
            this.channelCode = str2;
            this.businessCode = str3;
            this.timestamp = j;
            this.nonce = str5;
            this.signature = str4;
        }

        public String getBusinessCode() {
            return this.businessCode;
        }

        public String getChannelCode() {
            return this.channelCode;
        }

        public String getRefreshToken() {
            return this.refreshToken;
        }

        public void setBusinessCode(String str) {
            this.businessCode = str;
        }

        public void setChannelCode(String str) {
            this.channelCode = str;
        }

        public void setRefreshToken(String str) {
            this.refreshToken = str;
        }
    }

    private static class ValidateTokenRequest {
        private String accessToken;
        private String businessCode;
        private String channelCode;
        private String encodedAccessToken;

        public ValidateTokenRequest(String str, String str2, String str3, String str4) {
            this.encodedAccessToken = str;
            this.channelCode = str2;
            this.businessCode = str3;
            this.accessToken = str4;
        }

        public String getAccessToken() {
            return this.accessToken;
        }

        public String getBusinessCode() {
            return this.businessCode;
        }

        public String getChannelCode() {
            return this.channelCode;
        }

        public String getEncodedAccessToken() {
            return this.encodedAccessToken;
        }

        public void setAccessToken(String str) {
            this.accessToken = str;
        }

        public void setBusinessCode(String str) {
            this.businessCode = str;
        }

        public void setChannelCode(String str) {
            this.channelCode = str;
        }

        public void setEncodedAccessToken(String str) {
            this.encodedAccessToken = str;
        }
    }

    @Inject
    public AuthenticationApiClient(HttpApiClient httpApiClient, AuthEnvironment authEnvironment) {
        this.environment = (AuthEnvironment) Preconditions.checkNotNull(authEnvironment, "The AuthEnvironment cannot be null.");
        Preconditions.checkNotNull(authEnvironment.getAuthzServiceUrl());
        Preconditions.checkNotNull(authEnvironment.getProfileServiceBaseUrl());
        Preconditions.checkNotNull(authEnvironment.getAuthzClientId());
        this.client = (HttpApiClient) Preconditions.checkNotNull(httpApiClient);
    }

    private String getEncodeToken(String str) {
        return Base64.getEncoder().encodeToString((str + "&SHDR_APP_Android&API_GW").getBytes(StandardCharsets.UTF_8));
    }

    private String getSignature(String str, String str2, long j, String str3) {
        return CodeVerifyUtil.getHashVerifierString("businessCode=API_GW&channelCode=SHDR_APP_Android&nonce=" + str + "&refreshToken=" + str2 + "&timestamp=" + j + '&' + str3);
    }

    public LogoutReminderResponse getLogoutReminderStatus(String str, String str2, String str3) throws IOException {
        return (LogoutReminderResponse) this.client.post(this.environment.getProfileServiceBaseUrl(), LogoutReminderResponse.class).appendEncodedPath("api/v1/ext/guest/query-logout-reminder").withBody(new LogoutReminderRequest(str, str2, str3)).setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
    }

    public ValidateTokenResponse getTokenStatus(String str) throws IOException {
        return (ValidateTokenResponse) this.client.post(this.environment.getServiceBaseUrl(), ValidateTokenResponse.class).appendEncodedPath("ctoken-service/api/v1/ext/token/validate").withBody(new ValidateTokenRequest(getEncodeToken(str), "SHDR_APP_Android", "API_GW", str)).setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
    }

    public RefreshTokenResponse refreshToken(String str, String str2) throws IOException {
        String randomString = CodeVerifyUtil.getRandomString(43, 128);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (RefreshTokenResponse) this.client.post(this.environment.getServiceBaseUrl(), RefreshTokenResponse.class).appendEncodedPath("ctoken-service/api/v1/ext/token/refresh").withBody(new RefreshTokenRequest(str2, "SHDR_APP_Android", "API_GW", getSignature(randomString, str2, jCurrentTimeMillis, str), jCurrentTimeMillis, randomString)).setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
    }
}
