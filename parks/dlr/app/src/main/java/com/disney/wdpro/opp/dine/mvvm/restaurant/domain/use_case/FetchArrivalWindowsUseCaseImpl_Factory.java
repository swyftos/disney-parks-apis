package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FetchArrivalWindowsUseCaseImpl_Factory implements e<FetchArrivalWindowsUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<f> authenticationManagerProvider;

    private FetchArrivalWindowsUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2) {
        this.arrivalWindowsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static FetchArrivalWindowsUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2) {
        return new FetchArrivalWindowsUseCaseImpl_Factory(jVar, jVar2);
    }

    public static FetchArrivalWindowsUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, f fVar) {
        return new FetchArrivalWindowsUseCaseImpl(mobileOrderArrivalWindowsRepository, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchArrivalWindowsUseCaseImpl m302get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
