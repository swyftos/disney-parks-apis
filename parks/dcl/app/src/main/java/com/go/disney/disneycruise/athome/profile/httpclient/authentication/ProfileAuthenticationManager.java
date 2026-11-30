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

/* JADX INFO: loaded from: classes5.dex */
public class ProfileAuthenticationManager extends OAuthAuthenticationManager {
    @Inject
    ProfileAuthenticationManager(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment environment, AuthenticationApiClient authApiClient, AuthenticatorHandler authListener, AuthenticationDataProvider authenticationDataProvider, UserMinimumProfileProvider userDataProvider, AuthenticationAnalyticsHelper authAnalyticsHelper) {
        super(context, disneyAccountManager, environment, authApiClient, authListener, authenticationDataProvider, userDataProvider, authAnalyticsHelper);
    }

    @Override // com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager, com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public UserMinimumProfile getUserData() {
        return (UserMinimumProfile) super.getUserData();
    }
}
