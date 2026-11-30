package com.disney.wdpro.ma.das.ui.common.config;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DefaultDasFlowConfiguration_Factory implements e<DefaultDasFlowConfiguration> {
    private final j<o> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;

    private DefaultDasFlowConfiguration_Factory(j<DasDestination> jVar, j<o> jVar2) {
        this.dasDestinationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DefaultDasFlowConfiguration_Factory create(j<DasDestination> jVar, j<o> jVar2) {
        return new DefaultDasFlowConfiguration_Factory(jVar, jVar2);
    }

    public static DefaultDasFlowConfiguration newInstance(DasDestination dasDestination, o oVar) {
        return new DefaultDasFlowConfiguration(dasDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultDasFlowConfiguration m116get() {
        return newInstance((DasDestination) this.dasDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
