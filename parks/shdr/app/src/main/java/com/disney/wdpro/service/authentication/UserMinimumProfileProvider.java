package com.disney.wdpro.service.authentication;

import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.UserBaseInfoRequest;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserMinimumProfileProvider implements UserDataProvider<UserMinimumProfile> {
    public static final String ACCOUNT_QUERY_SERVICE = "api/v1/ext/account-query/";
    public static final String APP_BASE_INFO = "app-profile-base-info";
    private ProfileEnvironment environment;
    private HttpApiClient httpClient;

    @Inject
    public UserMinimumProfileProvider(HttpApiClient httpApiClient, ProfileEnvironment profileEnvironment) {
        this.environment = (ProfileEnvironment) Preconditions.checkNotNull(profileEnvironment);
        this.httpClient = (HttpApiClient) Preconditions.checkNotNull(httpApiClient);
    }

    private UserMinimumProfile getProfileManually(String str, String str2) throws IOException {
        ((UserBaseInfoResponse) this.httpClient.post(this.environment.getProfileServiceBaseUrl(), UserBaseInfoResponse.class).withHeader("x-disney-ctoken", Base64.getEncoder().encodeToString((str2 + "&SHDR_APP_Android&API_GW").getBytes(StandardCharsets.UTF_8))).appendEncodedPath(ACCOUNT_QUERY_SERVICE).appendEncodedPath(APP_BASE_INFO).withBody(new UserBaseInfoRequest("SHDR_APP_Android", "API_GW")).acceptsJson().setJsonContentType().execute().getPayload()).getData();
        return new UserMinimumProfile();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.httpclient.authentication.UserDataProvider
    public UserMinimumProfile provideUserData(String str, String str2) throws IOException {
        return getProfileManually(str, str2);
    }
}
