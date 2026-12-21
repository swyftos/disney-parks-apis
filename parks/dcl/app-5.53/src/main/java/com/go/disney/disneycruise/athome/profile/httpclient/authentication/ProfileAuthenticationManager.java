package com.go.disney.disneycruise.athome.profile.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.disney.wdpro.service.model.UserMinimumProfile;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ProfileAuthenticationManager extends OAuthAuthenticationManager {
    @Inject
    ProfileAuthenticationManager(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment environment, AuthenticationApiClient authApiClient, AuthenticatorHandler authListener, AuthenticationDataProvider authenticationDataProvider, UserMinimumProfileProvider userDataProvider, AuthenticationAnalyticsHelper authAnalyticsHelper) {
        super(context, disneyAccountManager, environment, authApiClient, authListener, authenticationDataProvider, userDataProvider, authAnalyticsHelper);
    }

    /* JADX INFO: renamed from: getUserData, reason: merged with bridge method [inline-methods] */
    public UserMinimumProfile m462getUserData() {
        return (UserMinimumProfile) super.getUserData();
    }
}
