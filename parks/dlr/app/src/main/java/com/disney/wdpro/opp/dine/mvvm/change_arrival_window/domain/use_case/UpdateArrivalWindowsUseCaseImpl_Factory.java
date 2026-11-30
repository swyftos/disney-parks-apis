package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class UpdateArrivalWindowsUseCaseImpl_Factory implements e<UpdateArrivalWindowsUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;

    private UpdateArrivalWindowsUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar) {
        this.arrivalWindowsRepositoryProvider = jVar;
    }

    public static UpdateArrivalWindowsUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar) {
        return new UpdateArrivalWindowsUseCaseImpl_Factory(jVar);
    }

    public static UpdateArrivalWindowsUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository) {
        return new UpdateArrivalWindowsUseCaseImpl(mobileOrderArrivalWindowsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdateArrivalWindowsUseCaseImpl m83get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get());
    }
}
