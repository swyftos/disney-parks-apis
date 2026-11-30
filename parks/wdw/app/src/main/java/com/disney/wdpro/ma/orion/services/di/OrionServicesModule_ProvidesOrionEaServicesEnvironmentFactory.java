package com.disney.wdpro.ma.orion.services.di;

import com.disney.wdpro.ma.orion.services.ea.environment.OrionEaEnvironment;
import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes12.dex */
public final class OrionServicesModule_ProvidesOrionEaServicesEnvironmentFactory implements e<OrionEaEnvironment> {
    private final j<OrionEnvironment> environmentProvider;
    private final OrionServicesModule module;

    private OrionServicesModule_ProvidesOrionEaServicesEnvironmentFactory(OrionServicesModule orionServicesModule, j<OrionEnvironment> jVar) {
        this.module = orionServicesModule;
        this.environmentProvider = jVar;
    }

    public static OrionServicesModule_ProvidesOrionEaServicesEnvironmentFactory create(OrionServicesModule orionServicesModule, j<OrionEnvironment> jVar) {
        return new OrionServicesModule_ProvidesOrionEaServicesEnvironmentFactory(orionServicesModule, jVar);
    }

    public static OrionEaEnvironment providesOrionEaServicesEnvironment(OrionServicesModule orionServicesModule, OrionEnvironment orionEnvironment) {
        return (OrionEaEnvironment) i.e(orionServicesModule.providesOrionEaServicesEnvironment(orionEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEaEnvironment m13get() {
        return providesOrionEaServicesEnvironment(this.module, (OrionEnvironment) this.environmentProvider.get());
    }
}
