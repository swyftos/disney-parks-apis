package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppNavigationConfig;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideOppNavigationConfigFactory implements jm0.e<OppNavigationConfig> {
    private final OppDineModule module;
    private final jm0.j<OppConfiguration> oppConfigurationProvider;

    private OppDineModule_ProvideOppNavigationConfigFactory(OppDineModule oppDineModule, jm0.j<OppConfiguration> jVar) {
        this.module = oppDineModule;
        this.oppConfigurationProvider = jVar;
    }

    public static OppDineModule_ProvideOppNavigationConfigFactory create(OppDineModule oppDineModule, jm0.j<OppConfiguration> jVar) {
        return new OppDineModule_ProvideOppNavigationConfigFactory(oppDineModule, jVar);
    }

    public static OppNavigationConfig provideOppNavigationConfig(OppDineModule oppDineModule, OppConfiguration oppConfiguration) {
        return (OppNavigationConfig) jm0.i.e(oppDineModule.provideOppNavigationConfig(oppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppNavigationConfig m1264get() {
        return provideOppNavigationConfig(this.module, (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
