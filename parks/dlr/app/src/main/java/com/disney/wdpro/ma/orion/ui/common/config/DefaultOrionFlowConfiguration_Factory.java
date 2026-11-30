package com.disney.wdpro.ma.orion.ui.common.config;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class DefaultOrionFlowConfiguration_Factory implements e<DefaultOrionFlowConfiguration> {
    private final j<o> crashHelperProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private DefaultOrionFlowConfiguration_Factory(j<OrionDestination> jVar, j<o> jVar2) {
        this.orionDestinationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DefaultOrionFlowConfiguration_Factory create(j<OrionDestination> jVar, j<o> jVar2) {
        return new DefaultOrionFlowConfiguration_Factory(jVar, jVar2);
    }

    public static DefaultOrionFlowConfiguration newInstance(OrionDestination orionDestination, o oVar) {
        return new DefaultOrionFlowConfiguration(orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultOrionFlowConfiguration m48get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
