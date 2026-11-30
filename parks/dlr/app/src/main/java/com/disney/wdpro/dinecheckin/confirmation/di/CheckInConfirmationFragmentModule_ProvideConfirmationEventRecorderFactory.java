package com.disney.wdpro.dinecheckin.confirmation.di;

import com.disney.wdpro.dinecheckin.monitoring.confirmation.DineCheckInConfirmationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.confirmation.DineCheckInConfirmationEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInConfirmationFragmentModule_ProvideConfirmationEventRecorderFactory implements e<DineCheckInConfirmationEventRecorder> {
    private final j<DineCheckInConfirmationEventRecorderImpl> implProvider;
    private final CheckInConfirmationFragmentModule module;

    private CheckInConfirmationFragmentModule_ProvideConfirmationEventRecorderFactory(CheckInConfirmationFragmentModule checkInConfirmationFragmentModule, j<DineCheckInConfirmationEventRecorderImpl> jVar) {
        this.module = checkInConfirmationFragmentModule;
        this.implProvider = jVar;
    }

    public static CheckInConfirmationFragmentModule_ProvideConfirmationEventRecorderFactory create(CheckInConfirmationFragmentModule checkInConfirmationFragmentModule, j<DineCheckInConfirmationEventRecorderImpl> jVar) {
        return new CheckInConfirmationFragmentModule_ProvideConfirmationEventRecorderFactory(checkInConfirmationFragmentModule, jVar);
    }

    public static DineCheckInConfirmationEventRecorder provideConfirmationEventRecorder(CheckInConfirmationFragmentModule checkInConfirmationFragmentModule, DineCheckInConfirmationEventRecorderImpl dineCheckInConfirmationEventRecorderImpl) {
        return (DineCheckInConfirmationEventRecorder) i.e(checkInConfirmationFragmentModule.provideConfirmationEventRecorder(dineCheckInConfirmationEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInConfirmationEventRecorder m31get() {
        return provideConfirmationEventRecorder(this.module, (DineCheckInConfirmationEventRecorderImpl) this.implProvider.get());
    }
}
