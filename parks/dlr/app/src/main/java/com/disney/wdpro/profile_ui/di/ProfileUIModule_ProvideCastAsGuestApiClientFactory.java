package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideCastAsGuestApiClientFactory implements e<CastAsGuestApiClient> {
    private final j<CastAsGuestApiClientImpl> castAsGuestApiClientProvider;
    private final ProfileUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvideCastAsGuestApiClientFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<CastAsGuestApiClientImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.castAsGuestApiClientProvider = jVar2;
    }

    public static ProfileUIModule_ProvideCastAsGuestApiClientFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<CastAsGuestApiClientImpl> jVar2) {
        return new ProfileUIModule_ProvideCastAsGuestApiClientFactory(profileUIModule, jVar, jVar2);
    }

    public static CastAsGuestApiClient provideCastAsGuestApiClient(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, CastAsGuestApiClientImpl castAsGuestApiClientImpl) {
        return (CastAsGuestApiClient) i.e(profileUIModule.provideCastAsGuestApiClient(proxyFactory, castAsGuestApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CastAsGuestApiClient m507get() {
        return provideCastAsGuestApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CastAsGuestApiClientImpl) this.castAsGuestApiClientProvider.get());
    }
}
