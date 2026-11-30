package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppNavigationConfig;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideOppNavigationConfigFactory implements tk0.e<OppNavigationConfig> {
    private final OppDineModule module;
    private final tk0.j<OppConfiguration> oppConfigurationProvider;

    private OppDineModule_ProvideOppNavigationConfigFactory(OppDineModule oppDineModule, tk0.j<OppConfiguration> jVar) {
        this.module = oppDineModule;
        this.oppConfigurationProvider = jVar;
    }

    public static OppDineModule_ProvideOppNavigationConfigFactory create(OppDineModule oppDineModule, tk0.j<OppConfiguration> jVar) {
        return new OppDineModule_ProvideOppNavigationConfigFactory(oppDineModule, jVar);
    }

    public static OppNavigationConfig provideOppNavigationConfig(OppDineModule oppDineModule, OppConfiguration oppConfiguration) {
        return (OppNavigationConfig) tk0.i.e(oppDineModule.provideOppNavigationConfig(oppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppNavigationConfig m1264get() {
        return provideOppNavigationConfig(this.module, (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
