package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class MyQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory implements e<VirtualQueueSecretTapAdapter.Factory> {
    private final j<PeekViewActions> actionsProvider;
    private final MyQueueFragmentModule module;
    private final j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private MyQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory(MyQueueFragmentModule myQueueFragmentModule, j<VirtualQueueThemer> jVar, j<VirtualQueueAnalytics> jVar2, j<PeekViewActions> jVar3) {
        this.module = myQueueFragmentModule;
        this.vqThemerProvider = jVar;
        this.virtualQueueAnalyticsProvider = jVar2;
        this.actionsProvider = jVar3;
    }

    public static MyQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory create(MyQueueFragmentModule myQueueFragmentModule, j<VirtualQueueThemer> jVar, j<VirtualQueueAnalytics> jVar2, j<PeekViewActions> jVar3) {
        return new MyQueueFragmentModule_ProvideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_releaseFactory(myQueueFragmentModule, jVar, jVar2, jVar3);
    }

    public static VirtualQueueSecretTapAdapter.Factory provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(MyQueueFragmentModule myQueueFragmentModule, VirtualQueueThemer virtualQueueThemer, VirtualQueueAnalytics virtualQueueAnalytics, PeekViewActions peekViewActions) {
        return (VirtualQueueSecretTapAdapter.Factory) i.e(myQueueFragmentModule.provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(virtualQueueThemer, virtualQueueAnalytics, peekViewActions));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueSecretTapAdapter.Factory m154get() {
        return provideVirtualQueueSecretVirtualQueueSecretTapAdapterFactory$virtual_queue_lib_release(this.module, (VirtualQueueThemer) this.vqThemerProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get(), (PeekViewActions) this.actionsProvider.get());
    }
}
