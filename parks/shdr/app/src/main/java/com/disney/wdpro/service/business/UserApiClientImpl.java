package com.disney.wdpro.service.business;

import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.UserBaseInfoRequest;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.disney.wdpro.service.model.ValidatePushRequestBody;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserApiClientImpl implements UserApiClient {
    private ProfileEnvironment environment;
    private OAuthApiClient httpApiClient;
    private PushEnvironment pushEnvironment;

    @Inject
    public UserApiClientImpl(OAuthApiClient oAuthApiClient, ProfileEnvironment profileEnvironment, PushEnvironment pushEnvironment) {
        this.httpApiClient = oAuthApiClient;
        this.environment = profileEnvironment;
        this.pushEnvironment = pushEnvironment;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public void bindDeviceWithProfile(ValidatePushRequestBody validatePushRequestBody, String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            this.httpApiClient.post(this.pushEnvironment.getNotificationServiceBaseUrl(), Void.class).withPublicAuthentication().appendEncodedPath("guest/device/").appendPath(str5).withHeader(HttpHeaders.ACCEPT_LANGUAGE, str6).withBody(validatePushRequestBody).acceptsJson().setJsonContentType().execute();
        } catch (IOException e) {
            e.getMessage();
        }
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public UserBaseInfoResponse getUserBaseInfo() throws IOException {
        return (UserBaseInfoResponse) this.httpApiClient.post(this.environment.getProfileServiceBaseUrl(), UserBaseInfoResponse.class).withGuestAuthentication().appendEncodedPath(UserMinimumProfileProvider.ACCOUNT_QUERY_SERVICE).appendEncodedPath(UserMinimumProfileProvider.APP_BASE_INFO).withBody(new UserBaseInfoRequest("SHDR_APP_Android", "API_GW")).acceptsJson().setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public UserApiClient noCache() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public UserApiClient preload() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }
}
