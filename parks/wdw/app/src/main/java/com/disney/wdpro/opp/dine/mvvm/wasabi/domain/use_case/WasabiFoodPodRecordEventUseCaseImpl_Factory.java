package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class WasabiFoodPodRecordEventUseCaseImpl_Factory implements e<WasabiFoodPodRecordEventUseCaseImpl> {
    private final j<WasabiFoodPodEventRecorder> wasabiFoodPodEventRecorderProvider;

    private WasabiFoodPodRecordEventUseCaseImpl_Factory(j<WasabiFoodPodEventRecorder> jVar) {
        this.wasabiFoodPodEventRecorderProvider = jVar;
    }

    public static WasabiFoodPodRecordEventUseCaseImpl_Factory create(j<WasabiFoodPodEventRecorder> jVar) {
        return new WasabiFoodPodRecordEventUseCaseImpl_Factory(jVar);
    }

    public static WasabiFoodPodRecordEventUseCaseImpl newInstance(WasabiFoodPodEventRecorder wasabiFoodPodEventRecorder) {
        return new WasabiFoodPodRecordEventUseCaseImpl(wasabiFoodPodEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodRecordEventUseCaseImpl m350get() {
        return newInstance((WasabiFoodPodEventRecorder) this.wasabiFoodPodEventRecorderProvider.get());
    }
}
