package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import oo.m;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory implements jm0.e<c0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<m> facilityRepositoryProvider;
    private final jm0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final OppDineDeepLinkModule module;
    private final jm0.j<OppConfiguration> oppConfigurationProvider;

    private OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory(OppDineDeepLinkModule oppDineDeepLinkModule, jm0.j<Context> jVar, jm0.j<m> jVar2, jm0.j<MobileOrderLiveConfigurations> jVar3, jm0.j<OppConfiguration> jVar4) {
        this.module = oppDineDeepLinkModule;
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.mobileOrderLiveConfigurationsProvider = jVar3;
        this.oppConfigurationProvider = jVar4;
    }

    public static OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory create(OppDineDeepLinkModule oppDineDeepLinkModule, jm0.j<Context> jVar, jm0.j<m> jVar2, jm0.j<MobileOrderLiveConfigurations> jVar3, jm0.j<OppConfiguration> jVar4) {
        return new OppDineDeepLinkModule_ProvideMobileOrderDeepLinkNavigationProviderFactory(oppDineDeepLinkModule, jVar, jVar2, jVar3, jVar4);
    }

    public static c0 provideMobileOrderDeepLinkNavigationProvider(OppDineDeepLinkModule oppDineDeepLinkModule, Context context, m mVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppConfiguration oppConfiguration) {
        return (c0) jm0.i.e(oppDineDeepLinkModule.provideMobileOrderDeepLinkNavigationProvider(context, mVar, mobileOrderLiveConfigurations, oppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m1252get() {
        return provideMobileOrderDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get(), (m) this.facilityRepositoryProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
