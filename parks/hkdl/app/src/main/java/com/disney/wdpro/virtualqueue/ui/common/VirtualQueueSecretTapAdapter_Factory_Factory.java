package com.disney.wdpro.virtualqueue.ui.common;

import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueSecretTapAdapter_Factory_Factory implements dl0.e<VirtualQueueSecretTapAdapter.Factory> {
    private final dl0.j<PeekViewActions> actionsProvider;
    private final dl0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueSecretTapAdapter_Factory_Factory(dl0.j<VirtualQueueThemer> jVar, dl0.j<VirtualQueueAnalytics> jVar2, dl0.j<PeekViewActions> jVar3) {
        this.vqThemerProvider = jVar;
        this.virtualQueueAnalyticsProvider = jVar2;
        this.actionsProvider = jVar3;
    }

    public static VirtualQueueSecretTapAdapter_Factory_Factory create(dl0.j<VirtualQueueThemer> jVar, dl0.j<VirtualQueueAnalytics> jVar2, dl0.j<PeekViewActions> jVar3) {
        return new VirtualQueueSecretTapAdapter_Factory_Factory(jVar, jVar2, jVar3);
    }

    public static VirtualQueueSecretTapAdapter.Factory newInstance(VirtualQueueThemer virtualQueueThemer, VirtualQueueAnalytics virtualQueueAnalytics, PeekViewActions peekViewActions) {
        return new VirtualQueueSecretTapAdapter.Factory(virtualQueueThemer, virtualQueueAnalytics, peekViewActions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueSecretTapAdapter.Factory m257get() {
        return newInstance((VirtualQueueThemer) this.vqThemerProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get(), (PeekViewActions) this.actionsProvider.get());
    }
}
