package com.disney.wdpro.ma.das.ui.common.config;

import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DefaultDasFlowConfiguration_Factory implements e<DefaultDasFlowConfiguration> {
    private final j<n> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;

    private DefaultDasFlowConfiguration_Factory(j<DasDestination> jVar, j<n> jVar2) {
        this.dasDestinationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DefaultDasFlowConfiguration_Factory create(j<DasDestination> jVar, j<n> jVar2) {
        return new DefaultDasFlowConfiguration_Factory(jVar, jVar2);
    }

    public static DefaultDasFlowConfiguration newInstance(DasDestination dasDestination, n nVar) {
        return new DefaultDasFlowConfiguration(dasDestination, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultDasFlowConfiguration m154get() {
        return newInstance((DasDestination) this.dasDestinationProvider.get(), (n) this.crashHelperProvider.get());
    }
}
