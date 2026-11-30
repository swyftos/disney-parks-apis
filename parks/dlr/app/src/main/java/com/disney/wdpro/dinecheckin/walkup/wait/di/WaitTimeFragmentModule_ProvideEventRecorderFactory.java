package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideEventRecorderFactory implements e<DineCheckInWaitTimesEventRecorder> {
    private final j<DineCheckInWaitTimesEventRecorderImpl> implProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideEventRecorderFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<DineCheckInWaitTimesEventRecorderImpl> jVar) {
        this.module = waitTimeFragmentModule;
        this.implProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideEventRecorderFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<DineCheckInWaitTimesEventRecorderImpl> jVar) {
        return new WaitTimeFragmentModule_ProvideEventRecorderFactory(waitTimeFragmentModule, jVar);
    }

    public static DineCheckInWaitTimesEventRecorder provideEventRecorder(WaitTimeFragmentModule waitTimeFragmentModule, DineCheckInWaitTimesEventRecorderImpl dineCheckInWaitTimesEventRecorderImpl) {
        return (DineCheckInWaitTimesEventRecorder) i.e(waitTimeFragmentModule.provideEventRecorder(dineCheckInWaitTimesEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInWaitTimesEventRecorder m249get() {
        return provideEventRecorder(this.module, (DineCheckInWaitTimesEventRecorderImpl) this.implProvider.get());
    }
}
