package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileUIModule_ProvideAuthenticationDataProviderFactory implements e<AuthenticationDataProvider> {
    private final j<IdentityClient> identityClientProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideAuthenticationDataProviderFactory(ProfileUIModule profileUIModule, j<IdentityClient> jVar) {
        this.module = profileUIModule;
        this.identityClientProvider = jVar;
    }

    public static ProfileUIModule_ProvideAuthenticationDataProviderFactory create(ProfileUIModule profileUIModule, j<IdentityClient> jVar) {
        return new ProfileUIModule_ProvideAuthenticationDataProviderFactory(profileUIModule, jVar);
    }

    public static AuthenticationDataProvider provideAuthenticationDataProvider(ProfileUIModule profileUIModule, IdentityClient identityClient) {
        return (AuthenticationDataProvider) i.e(profileUIModule.provideAuthenticationDataProvider(identityClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationDataProvider m20get() {
        return provideAuthenticationDataProvider(this.module, (IdentityClient) this.identityClientProvider.get());
    }
}
