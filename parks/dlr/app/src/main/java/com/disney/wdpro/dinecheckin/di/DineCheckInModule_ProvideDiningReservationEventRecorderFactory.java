package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorderImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideDiningReservationEventRecorderFactory implements tk0.e<DineCheckInReservationDetailsEventRecorder> {
    private final j<DineCheckInReservationDetailsEventRecorderImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideDiningReservationEventRecorderFactory(DineCheckInModule dineCheckInModule, j<DineCheckInReservationDetailsEventRecorderImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideDiningReservationEventRecorderFactory create(DineCheckInModule dineCheckInModule, j<DineCheckInReservationDetailsEventRecorderImpl> jVar) {
        return new DineCheckInModule_ProvideDiningReservationEventRecorderFactory(dineCheckInModule, jVar);
    }

    public static DineCheckInReservationDetailsEventRecorder provideDiningReservationEventRecorder(DineCheckInModule dineCheckInModule, DineCheckInReservationDetailsEventRecorderImpl dineCheckInReservationDetailsEventRecorderImpl) {
        return (DineCheckInReservationDetailsEventRecorder) i.e(dineCheckInModule.provideDiningReservationEventRecorder(dineCheckInReservationDetailsEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInReservationDetailsEventRecorder m107get() {
        return provideDiningReservationEventRecorder(this.module, (DineCheckInReservationDetailsEventRecorderImpl) this.implProvider.get());
    }
}
