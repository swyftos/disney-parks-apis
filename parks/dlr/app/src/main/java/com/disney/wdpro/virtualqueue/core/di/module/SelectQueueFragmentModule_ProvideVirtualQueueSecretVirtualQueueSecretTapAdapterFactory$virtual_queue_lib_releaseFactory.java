package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SelectQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory implements e<VirtualQueueSecretTapAdapter.Factory> {
    private final j<PeekViewActions> actionsProvider;
    private final SelectQueueFragmentModule module;
    private final j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private SelectQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory(SelectQueueFragmentModule selectQueueFragmentModule, j<VirtualQueueThemer> jVar, j<VirtualQueueAnalytics> jVar2, j<PeekViewActions> jVar3) {
        this.module = selectQueueFragmentModule;
        this.vqThemerProvider = jVar;
        this.virtualQueueAnalyticsProvider = jVar2;
        this.actionsProvider = jVar3;
    }

    public static SelectQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory create(SelectQueueFragmentModule selectQueueFragmentModule, j<VirtualQueueThemer> jVar, j<VirtualQueueAnalytics> jVar2, j<PeekViewActions> jVar3) {
        return new SelectQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory(selectQueueFragmentModule, jVar, jVar2, jVar3);
    }

    public static VirtualQueueSecretTapAdapter.Factory provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(SelectQueueFragmentModule selectQueueFragmentModule, VirtualQueueThemer virtualQueueThemer, VirtualQueueAnalytics virtualQueueAnalytics, PeekViewActions peekViewActions) {
        return (VirtualQueueSecretTapAdapter.Factory) i.e(selectQueueFragmentModule.provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(virtualQueueThemer, virtualQueueAnalytics, peekViewActions));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueSecretTapAdapter.Factory m151get() {
        return provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueThemer) this.vqThemerProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get(), (PeekViewActions) this.actionsProvider.get());
    }
}
