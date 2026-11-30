package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.facilityui.fragments.detail.config.c2;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory implements jm0.e<c2> {
    private final jm0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final MobileOrderFinderModule module;

    private MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory(MobileOrderFinderModule mobileOrderFinderModule, jm0.j<MobileOrderLiveConfigurations> jVar) {
        this.module = mobileOrderFinderModule;
        this.mobileOrderLiveConfigurationsProvider = jVar;
    }

    public static MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory create(MobileOrderFinderModule mobileOrderFinderModule, jm0.j<MobileOrderLiveConfigurations> jVar) {
        return new MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory(mobileOrderFinderModule, jVar);
    }

    public static c2 providesMobileOrderFinderConfig(MobileOrderFinderModule mobileOrderFinderModule, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return (c2) jm0.i.e(mobileOrderFinderModule.providesMobileOrderFinderConfig(mobileOrderLiveConfigurations));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c2 m1249get() {
        return providesMobileOrderFinderConfig(this.module, (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get());
    }
}
