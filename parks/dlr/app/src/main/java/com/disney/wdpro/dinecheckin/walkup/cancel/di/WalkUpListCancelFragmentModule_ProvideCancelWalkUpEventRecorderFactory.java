package com.disney.wdpro.dinecheckin.walkup.cancel.di;

import com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up.DineCheckInCancelWalkUpEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up.DineCheckInCancelWalkUpEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListCancelFragmentModule_ProvideCancelWalkUpEventRecorderFactory implements e<DineCheckInCancelWalkUpEventRecorder> {
    private final j<DineCheckInCancelWalkUpEventRecorderImpl> implProvider;
    private final WalkUpListCancelFragmentModule module;

    private WalkUpListCancelFragmentModule_ProvideCancelWalkUpEventRecorderFactory(WalkUpListCancelFragmentModule walkUpListCancelFragmentModule, j<DineCheckInCancelWalkUpEventRecorderImpl> jVar) {
        this.module = walkUpListCancelFragmentModule;
        this.implProvider = jVar;
    }

    public static WalkUpListCancelFragmentModule_ProvideCancelWalkUpEventRecorderFactory create(WalkUpListCancelFragmentModule walkUpListCancelFragmentModule, j<DineCheckInCancelWalkUpEventRecorderImpl> jVar) {
        return new WalkUpListCancelFragmentModule_ProvideCancelWalkUpEventRecorderFactory(walkUpListCancelFragmentModule, jVar);
    }

    public static DineCheckInCancelWalkUpEventRecorder provideCancelWalkUpEventRecorder(WalkUpListCancelFragmentModule walkUpListCancelFragmentModule, DineCheckInCancelWalkUpEventRecorderImpl dineCheckInCancelWalkUpEventRecorderImpl) {
        return (DineCheckInCancelWalkUpEventRecorder) i.e(walkUpListCancelFragmentModule.provideCancelWalkUpEventRecorder(dineCheckInCancelWalkUpEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInCancelWalkUpEventRecorder m176get() {
        return provideCancelWalkUpEventRecorder(this.module, (DineCheckInCancelWalkUpEventRecorderImpl) this.implProvider.get());
    }
}
