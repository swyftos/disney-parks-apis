package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueAnalytics_Factory implements tk0.e<VirtualQueueAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueAnalytics_Factory(j<k> jVar, j<n> jVar2, j<VirtualQueueThemer> jVar3, j<FacilityUtils> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.vqThemerProvider = jVar3;
        this.facilityUtilsProvider = jVar4;
    }

    public static VirtualQueueAnalytics_Factory create(j<k> jVar, j<n> jVar2, j<VirtualQueueThemer> jVar3, j<FacilityUtils> jVar4) {
        return new VirtualQueueAnalytics_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static VirtualQueueAnalytics newInstance(k kVar, n nVar, VirtualQueueThemer virtualQueueThemer, FacilityUtils facilityUtils) {
        return new VirtualQueueAnalytics(kVar, nVar, virtualQueueThemer, facilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueAnalytics m168get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get());
    }
}
