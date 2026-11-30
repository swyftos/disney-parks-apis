package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueAnalytics_Factory implements dl0.e<VirtualQueueAnalytics> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueAnalytics_Factory(j<qm.j> jVar, j<n> jVar2, j<VirtualQueueThemer> jVar3, j<FacilityUtils> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.vqThemerProvider = jVar3;
        this.facilityUtilsProvider = jVar4;
    }

    public static VirtualQueueAnalytics_Factory create(j<qm.j> jVar, j<n> jVar2, j<VirtualQueueThemer> jVar3, j<FacilityUtils> jVar4) {
        return new VirtualQueueAnalytics_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static VirtualQueueAnalytics newInstance(qm.j jVar, n nVar, VirtualQueueThemer virtualQueueThemer, FacilityUtils facilityUtils) {
        return new VirtualQueueAnalytics(jVar, nVar, virtualQueueThemer, facilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueAnalytics m185get() {
        return newInstance((qm.j) this.analyticsHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get());
    }
}
