package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor;
import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideDineReservationCheckInInteractorFactory implements tk0.e<DineReservationCheckInInteractor> {
    private final j<DineReservationCheckInInteractorImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideDineReservationCheckInInteractorFactory(DineCheckInModule dineCheckInModule, j<DineReservationCheckInInteractorImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideDineReservationCheckInInteractorFactory create(DineCheckInModule dineCheckInModule, j<DineReservationCheckInInteractorImpl> jVar) {
        return new DineCheckInModule_ProvideDineReservationCheckInInteractorFactory(dineCheckInModule, jVar);
    }

    public static DineReservationCheckInInteractor provideDineReservationCheckInInteractor(DineCheckInModule dineCheckInModule, DineReservationCheckInInteractorImpl dineReservationCheckInInteractorImpl) {
        return (DineReservationCheckInInteractor) i.e(dineCheckInModule.provideDineReservationCheckInInteractor(dineReservationCheckInInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineReservationCheckInInteractor m105get() {
        return provideDineReservationCheckInInteractor(this.module, (DineReservationCheckInInteractorImpl) this.implProvider.get());
    }
}
