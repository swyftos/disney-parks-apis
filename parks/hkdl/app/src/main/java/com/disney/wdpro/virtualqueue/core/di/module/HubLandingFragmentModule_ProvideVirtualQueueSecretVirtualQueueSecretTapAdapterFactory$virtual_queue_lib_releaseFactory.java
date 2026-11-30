package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class HubLandingFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory implements e<VirtualQueueSecretTapAdapter.Factory> {
    private final j<PeekViewActions> actionsProvider;
    private final HubLandingFragmentModule module;
    private final j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private HubLandingFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory(HubLandingFragmentModule hubLandingFragmentModule, j<VirtualQueueThemer> jVar, j<VirtualQueueAnalytics> jVar2, j<PeekViewActions> jVar3) {
        this.module = hubLandingFragmentModule;
        this.vqThemerProvider = jVar;
        this.virtualQueueAnalyticsProvider = jVar2;
        this.actionsProvider = jVar3;
    }

    public static HubLandingFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory create(HubLandingFragmentModule hubLandingFragmentModule, j<VirtualQueueThemer> jVar, j<VirtualQueueAnalytics> jVar2, j<PeekViewActions> jVar3) {
        return new HubLandingFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory(hubLandingFragmentModule, jVar, jVar2, jVar3);
    }

    public static VirtualQueueSecretTapAdapter.Factory provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(HubLandingFragmentModule hubLandingFragmentModule, VirtualQueueThemer virtualQueueThemer, VirtualQueueAnalytics virtualQueueAnalytics, PeekViewActions peekViewActions) {
        return (VirtualQueueSecretTapAdapter.Factory) i.e(hubLandingFragmentModule.provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(virtualQueueThemer, virtualQueueAnalytics, peekViewActions));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueSecretTapAdapter.Factory m148get() {
        return provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueThemer) this.vqThemerProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get(), (PeekViewActions) this.actionsProvider.get());
    }
}
