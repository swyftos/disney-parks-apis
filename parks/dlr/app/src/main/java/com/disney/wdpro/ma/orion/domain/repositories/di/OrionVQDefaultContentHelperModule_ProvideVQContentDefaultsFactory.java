package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionVQDefaultContentHelperModule_ProvideVQContentDefaultsFactory implements e<OrionVQDefaultContentHelperModule.OrionVQContentDefaults> {
    private final OrionVQDefaultContentHelperModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionVQDefaultContentHelperModule_ProvideVQContentDefaultsFactory(OrionVQDefaultContentHelperModule orionVQDefaultContentHelperModule, j<MAParkAppConfiguration> jVar) {
        this.module = orionVQDefaultContentHelperModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static OrionVQDefaultContentHelperModule_ProvideVQContentDefaultsFactory create(OrionVQDefaultContentHelperModule orionVQDefaultContentHelperModule, j<MAParkAppConfiguration> jVar) {
        return new OrionVQDefaultContentHelperModule_ProvideVQContentDefaultsFactory(orionVQDefaultContentHelperModule, jVar);
    }

    public static OrionVQDefaultContentHelperModule.OrionVQContentDefaults provideVQContentDefaults(OrionVQDefaultContentHelperModule orionVQDefaultContentHelperModule, MAParkAppConfiguration mAParkAppConfiguration) {
        return (OrionVQDefaultContentHelperModule.OrionVQContentDefaults) i.e(orionVQDefaultContentHelperModule.provideVQContentDefaults(mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVQDefaultContentHelperModule.OrionVQContentDefaults m25get() {
        return provideVQContentDefaults(this.module, (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
