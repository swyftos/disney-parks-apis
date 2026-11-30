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

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public ProfileAuthenticationManager get() {
        return newInstance(this.contextProvider.get(), this.disneyAccountManagerProvider.get(), this.environmentProvider.get(), this.authApiClientProvider.get(), this.authListenerProvider.get(), this.authenticationDataProvider.get(), this.userDataProvider.get(), this.authAnalyticsHelperProvider.get());
    }

    public static ProfileAuthenticationManager_Factory create(Provider<Context> contextProvider, Provider<DisneyAccountManager> disneyAccountManagerProvider, Provider<AuthEnvironment> environmentProvider, Provider<AuthenticationApiClient> authApiClientProvider, Provider<AuthenticatorHandler> authListenerProvider, Provider<AuthenticationDataProvider> authenticationDataProvider, Provider<UserMinimumProfileProvider> userDataProvider, Provider<AuthenticationAnalyticsHelper> authAnalyticsHelperProvider) {
        return new ProfileAuthenticationManager_Factory(contextProvider, disneyAccountManagerProvider, environmentProvider, authApiClientProvider, authListenerProvider, authenticationDataProvider, userDataProvider, authAnalyticsHelperProvider);
    }

    public static ProfileAuthenticationManager newInstance(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment environment, AuthenticationApiClient authApiClient, AuthenticatorHandler authListener, AuthenticationDataProvider authenticationDataProvider, UserMinimumProfileProvider userDataProvider, AuthenticationAnalyticsHelper authAnalyticsHelper) {
        return new ProfileAuthenticationManager(context, disneyAccountManager, environment, authApiClient, authListener, authenticationDataProvider, userDataProvider, authAnalyticsHelper);
    }
}
