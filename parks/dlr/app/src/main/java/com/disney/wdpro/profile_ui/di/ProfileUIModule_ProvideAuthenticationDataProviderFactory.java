package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.identity.IdentityClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideAuthenticationDataProviderFactory implements e<com.disney.wdpro.httpclient.authentication.e> {
    private final j<IdentityClient> identityClientProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideAuthenticationDataProviderFactory(ProfileUIModule profileUIModule, j<IdentityClient> jVar) {
        this.module = profileUIModule;
        this.identityClientProvider = jVar;
    }

    public static ProfileUIModule_ProvideAuthenticationDataProviderFactory create(ProfileUIModule profileUIModule, j<IdentityClient> jVar) {
        return new ProfileUIModule_ProvideAuthenticationDataProviderFactory(profileUIModule, jVar);
    }

    public static com.disney.wdpro.httpclient.authentication.e provideAuthenticationDataProvider(ProfileUIModule profileUIModule, IdentityClient identityClient) {
        return (com.disney.wdpro.httpclient.authentication.e) i.e(profileUIModule.provideAuthenticationDataProvider(identityClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.authentication.e m506get() {
        return provideAuthenticationDataProvider(this.module, (IdentityClient) this.identityClientProvider.get());
    }
}
