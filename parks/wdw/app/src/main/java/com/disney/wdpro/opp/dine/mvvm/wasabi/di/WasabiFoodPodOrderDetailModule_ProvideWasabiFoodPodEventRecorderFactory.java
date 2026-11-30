package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodEventRecorderFactory implements e<WasabiFoodPodEventRecorder> {
    private final j<WasabiFoodPodEventRecorderImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodEventRecorderFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<WasabiFoodPodEventRecorderImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodEventRecorderFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<WasabiFoodPodEventRecorderImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodEventRecorderFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static WasabiFoodPodEventRecorder provideWasabiFoodPodEventRecorder(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, WasabiFoodPodEventRecorderImpl wasabiFoodPodEventRecorderImpl) {
        return (WasabiFoodPodEventRecorder) i.e(wasabiFoodPodOrderDetailModule.provideWasabiFoodPodEventRecorder(wasabiFoodPodEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodEventRecorder m339get() {
        return provideWasabiFoodPodEventRecorder(this.module, (WasabiFoodPodEventRecorderImpl) this.implProvider.get());
    }
}
