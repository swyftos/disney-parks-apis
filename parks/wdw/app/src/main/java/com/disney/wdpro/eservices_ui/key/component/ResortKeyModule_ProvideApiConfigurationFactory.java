package com.disney.wdpro.eservices_ui.key.component;

import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyModule_ProvideApiConfigurationFactory implements e<ApiConfiguration> {
    private final j<DigitalKeyConfiguration> configurationProvider;
    private final ResortKeyModule module;
    private final j<n> parkAppConfigurationProvider;

    private ResortKeyModule_ProvideApiConfigurationFactory(ResortKeyModule resortKeyModule, j<DigitalKeyConfiguration> jVar, j<n> jVar2) {
        this.module = resortKeyModule;
        this.configurationProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static ResortKeyModule_ProvideApiConfigurationFactory create(ResortKeyModule resortKeyModule, j<DigitalKeyConfiguration> jVar, j<n> jVar2) {
        return new ResortKeyModule_ProvideApiConfigurationFactory(resortKeyModule, jVar, jVar2);
    }

    public static ApiConfiguration provideApiConfiguration(ResortKeyModule resortKeyModule, DigitalKeyConfiguration digitalKeyConfiguration, n nVar) {
        return (ApiConfiguration) i.e(resortKeyModule.provideApiConfiguration(digitalKeyConfiguration, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApiConfiguration m57get() {
        return provideApiConfiguration(this.module, (DigitalKeyConfiguration) this.configurationProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
