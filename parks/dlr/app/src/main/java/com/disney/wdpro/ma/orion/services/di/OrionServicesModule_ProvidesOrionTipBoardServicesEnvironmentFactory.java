package com.disney.wdpro.ma.orion.services.di;

import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;
import com.disney.wdpro.ma.orion.services.tipboard.environment.OrionTipBoardEnvironment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class OrionServicesModule_ProvidesOrionTipBoardServicesEnvironmentFactory implements e<OrionTipBoardEnvironment> {
    private final j<OrionEnvironment> environmentProvider;
    private final OrionServicesModule module;

    private OrionServicesModule_ProvidesOrionTipBoardServicesEnvironmentFactory(OrionServicesModule orionServicesModule, j<OrionEnvironment> jVar) {
        this.module = orionServicesModule;
        this.environmentProvider = jVar;
    }

    public static OrionServicesModule_ProvidesOrionTipBoardServicesEnvironmentFactory create(OrionServicesModule orionServicesModule, j<OrionEnvironment> jVar) {
        return new OrionServicesModule_ProvidesOrionTipBoardServicesEnvironmentFactory(orionServicesModule, jVar);
    }

    public static OrionTipBoardEnvironment providesOrionTipBoardServicesEnvironment(OrionServicesModule orionServicesModule, OrionEnvironment orionEnvironment) {
        return (OrionTipBoardEnvironment) i.e(orionServicesModule.providesOrionTipBoardServicesEnvironment(orionEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardEnvironment m14get() {
        return providesOrionTipBoardServicesEnvironment(this.module, (OrionEnvironment) this.environmentProvider.get());
    }
}
