package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.AffiliationsAnalyticsManager;
import com.disney.wdpro.profile_ui.manager.AffiliationsAnalyticsManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvidesAffiliationsAnalyticsManagerFactory implements e<AffiliationsAnalyticsManager> {
    private final j<AffiliationsAnalyticsManagerImpl> affiliationsAnalyticsManagerProvider;
    private final ProfileUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvidesAffiliationsAnalyticsManagerFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<AffiliationsAnalyticsManagerImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.affiliationsAnalyticsManagerProvider = jVar2;
    }

    public static ProfileUIModule_ProvidesAffiliationsAnalyticsManagerFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<AffiliationsAnalyticsManagerImpl> jVar2) {
        return new ProfileUIModule_ProvidesAffiliationsAnalyticsManagerFactory(profileUIModule, jVar, jVar2);
    }

    public static AffiliationsAnalyticsManager providesAffiliationsAnalyticsManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, AffiliationsAnalyticsManagerImpl affiliationsAnalyticsManagerImpl) {
        return (AffiliationsAnalyticsManager) i.e(profileUIModule.providesAffiliationsAnalyticsManager(proxyFactory, affiliationsAnalyticsManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationsAnalyticsManager m522get() {
        return providesAffiliationsAnalyticsManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AffiliationsAnalyticsManagerImpl) this.affiliationsAnalyticsManagerProvider.get());
    }
}
