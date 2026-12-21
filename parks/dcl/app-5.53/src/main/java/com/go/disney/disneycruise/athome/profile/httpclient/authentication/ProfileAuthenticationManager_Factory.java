package com.go.disney.disneycruise.athome.profile.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ProfileAuthenticationManager_Factory implements Factory<ProfileAuthenticationManager> {
    private final Provider<AuthenticationAnalyticsHelper> authAnalyticsHelperProvider;
    private final Provider<AuthenticationApiClient> authApiClientProvider;
    private final Provider<AuthenticatorHandler> authListenerProvider;
    private final Provider<AuthenticationDataProvider> authenticationDataProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DisneyAccountManager> disneyAccountManagerProvider;
    private final Provider<AuthEnvironment> environmentProvider;
    private final Provider<UserMinimumProfileProvider> userDataProvider;

    private ProfileAuthenticationManager_Factory(Provider<Context> contextProvider, Provider<DisneyAccountManager> disneyAccountManagerProvider, Provider<AuthEnvironment> environmentProvider, Provider<AuthenticationApiClient> authApiClientProvider, Provider<AuthenticatorHandler> authListenerProvider, Provider<AuthenticationDataProvider> authenticationDataProvider, Provider<UserMinimumProfileProvider> userDataProvider, Provider<AuthenticationAnalyticsHelper> authAnalyticsHelperProvider) {
        this.contextProvider = contextProvider;
        this.disneyAccountManagerProvider = disneyAccountManagerProvider;
        this.environmentProvider = environmentProvider;
        this.authApiClientProvider = authApiClientProvider;
        this.authListenerProvider = authListenerProvider;
        this.authenticationDataProvider = authenticationDataProvider;
        this.userDataProvider = userDataProvider;
        this.authAnalyticsHelperProvider = authAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileAuthenticationManager m463get() {
        return newInstance((Context) this.contextProvider.get(), (DisneyAccountManager) this.disneyAccountManagerProvider.get(), (AuthEnvironment) this.environmentProvider.get(), (AuthenticationApiClient) this.authApiClientProvider.get(), (AuthenticatorHandler) this.authListenerProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get(), (UserMinimumProfileProvider) this.userDataProvider.get(), (AuthenticationAnalyticsHelper) this.authAnalyticsHelperProvider.get());
    }

    public static ProfileAuthenticationManager_Factory create(Provider<Context> contextProvider, Provider<DisneyAccountManager> disneyAccountManagerProvider, Provider<AuthEnvironment> environmentProvider, Provider<AuthenticationApiClient> authApiClientProvider, Provider<AuthenticatorHandler> authListenerProvider, Provider<AuthenticationDataProvider> authenticationDataProvider, Provider<UserMinimumProfileProvider> userDataProvider, Provider<AuthenticationAnalyticsHelper> authAnalyticsHelperProvider) {
        return new ProfileAuthenticationManager_Factory(contextProvider, disneyAccountManagerProvider, environmentProvider, authApiClientProvider, authListenerProvider, authenticationDataProvider, userDataProvider, authAnalyticsHelperProvider);
    }

    public static ProfileAuthenticationManager newInstance(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment environment, AuthenticationApiClient authApiClient, AuthenticatorHandler authListener, AuthenticationDataProvider authenticationDataProvider, UserMinimumProfileProvider userDataProvider, AuthenticationAnalyticsHelper authAnalyticsHelper) {
        return new ProfileAuthenticationManager(context, disneyAccountManager, environment, authApiClient, authListener, authenticationDataProvider, userDataProvider, authAnalyticsHelper);
    }
}
