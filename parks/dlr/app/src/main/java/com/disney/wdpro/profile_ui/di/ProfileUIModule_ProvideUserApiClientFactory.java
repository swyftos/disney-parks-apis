package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.business.UserApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideUserApiClientFactory implements e<UserApiClient> {
    private final ProfileUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<UserApiClientImpl> userApiClientProvider;

    private ProfileUIModule_ProvideUserApiClientFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<UserApiClientImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.userApiClientProvider = jVar2;
    }

    public static ProfileUIModule_ProvideUserApiClientFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<UserApiClientImpl> jVar2) {
        return new ProfileUIModule_ProvideUserApiClientFactory(profileUIModule, jVar, jVar2);
    }

    public static UserApiClient provideUserApiClient(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, UserApiClientImpl userApiClientImpl) {
        return (UserApiClient) i.e(profileUIModule.provideUserApiClient(proxyFactory, userApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserApiClient m519get() {
        return provideUserApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (UserApiClientImpl) this.userApiClientProvider.get());
    }
}
