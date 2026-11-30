package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideCastAsGuestManagerFactory implements e<CastAsGuestManager> {
    private final j<CastAsGuestManagerImpl> castAsGuestManagerProvider;
    private final ProfileUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvideCastAsGuestManagerFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<CastAsGuestManagerImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.castAsGuestManagerProvider = jVar2;
    }

    public static ProfileUIModule_ProvideCastAsGuestManagerFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<CastAsGuestManagerImpl> jVar2) {
        return new ProfileUIModule_ProvideCastAsGuestManagerFactory(profileUIModule, jVar, jVar2);
    }

    public static CastAsGuestManager provideCastAsGuestManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, CastAsGuestManagerImpl castAsGuestManagerImpl) {
        return (CastAsGuestManager) i.e(profileUIModule.provideCastAsGuestManager(proxyFactory, castAsGuestManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CastAsGuestManager m508get() {
        return provideCastAsGuestManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CastAsGuestManagerImpl) this.castAsGuestManagerProvider.get());
    }
}
