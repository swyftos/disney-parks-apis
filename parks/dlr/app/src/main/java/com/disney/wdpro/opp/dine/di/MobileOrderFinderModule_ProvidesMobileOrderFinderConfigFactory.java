package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.facilityui.fragments.detail.config.e2;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory implements tk0.e<e2> {
    private final tk0.j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final MobileOrderFinderModule module;

    private MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory(MobileOrderFinderModule mobileOrderFinderModule, tk0.j<MobileOrderLiveConfigurations> jVar) {
        this.module = mobileOrderFinderModule;
        this.mobileOrderLiveConfigurationsProvider = jVar;
    }

    public static MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory create(MobileOrderFinderModule mobileOrderFinderModule, tk0.j<MobileOrderLiveConfigurations> jVar) {
        return new MobileOrderFinderModule_ProvidesMobileOrderFinderConfigFactory(mobileOrderFinderModule, jVar);
    }

    public static e2 providesMobileOrderFinderConfig(MobileOrderFinderModule mobileOrderFinderModule, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return (e2) tk0.i.e(mobileOrderFinderModule.providesMobileOrderFinderConfig(mobileOrderLiveConfigurations));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public e2 m1249get() {
        return providesMobileOrderFinderConfig(this.module, (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get());
    }
}
