package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory implements tk0.e<a0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final OppDineDeepLinkModule module;
    private final tk0.j<OppConfiguration> oppConfigurationProvider;

    private OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory(OppDineDeepLinkModule oppDineDeepLinkModule, tk0.j<Context> jVar, tk0.j<yn.l> jVar2, tk0.j<MobileOrderLiveConfigurations> jVar3, tk0.j<OppConfiguration> jVar4) {
        this.module = oppDineDeepLinkModule;
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.mobileOrderLiveConfigurationsProvider = jVar3;
        this.oppConfigurationProvider = jVar4;
    }

    public static OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory create(OppDineDeepLinkModule oppDineDeepLinkModule, tk0.j<Context> jVar, tk0.j<yn.l> jVar2, tk0.j<MobileOrderLiveConfigurations> jVar3, tk0.j<OppConfiguration> jVar4) {
        return new OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory(oppDineDeepLinkModule, jVar, jVar2, jVar3, jVar4);
    }

    public static a0 provideMobileOrderDeepLinkNavigationProvider(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, yn.l lVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppConfiguration oppConfiguration) {
        return (a0) tk0.i.e(oppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider(context, lVar, mobileOrderLiveConfigurations, oppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m1252get() {
        return provideMobileOrderDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
