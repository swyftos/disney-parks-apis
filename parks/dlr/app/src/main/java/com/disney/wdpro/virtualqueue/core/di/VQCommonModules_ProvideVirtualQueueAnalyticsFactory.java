package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQCommonModules_ProvideVirtualQueueAnalyticsFactory implements tk0.e<VirtualQueueAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<FacilityUtils> facilityUtilsProvider;
    private final VQCommonModules module;
    private final j<n> parkAppConfigurationProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VQCommonModules_ProvideVirtualQueueAnalyticsFactory(VQCommonModules vQCommonModules, j<k> jVar, j<n> jVar2, j<VirtualQueueThemer> jVar3, j<FacilityUtils> jVar4) {
        this.module = vQCommonModules;
        this.analyticsHelperProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.vqThemerProvider = jVar3;
        this.facilityUtilsProvider = jVar4;
    }

    public static VQCommonModules_ProvideVirtualQueueAnalyticsFactory create(VQCommonModules vQCommonModules, j<k> jVar, j<n> jVar2, j<VirtualQueueThemer> jVar3, j<FacilityUtils> jVar4) {
        return new VQCommonModules_ProvideVirtualQueueAnalyticsFactory(vQCommonModules, jVar, jVar2, jVar3, jVar4);
    }

    public static VirtualQueueAnalytics provideVirtualQueueAnalytics(VQCommonModules vQCommonModules, k kVar, n nVar, VirtualQueueThemer virtualQueueThemer, FacilityUtils facilityUtils) {
        return (VirtualQueueAnalytics) i.e(vQCommonModules.provideVirtualQueueAnalytics(kVar, nVar, virtualQueueThemer, facilityUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueAnalytics m101get() {
        return provideVirtualQueueAnalytics(this.module, (k) this.analyticsHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get());
    }
}
