package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FreezeArrivalWindowUseCaseImpl_Factory implements e<FreezeArrivalWindowUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<f> authenticationManagerProvider;

    private FreezeArrivalWindowUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2) {
        this.arrivalWindowsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static FreezeArrivalWindowUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2) {
        return new FreezeArrivalWindowUseCaseImpl_Factory(jVar, jVar2);
    }

    public static FreezeArrivalWindowUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, f fVar) {
        return new FreezeArrivalWindowUseCaseImpl(mobileOrderArrivalWindowsRepository, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FreezeArrivalWindowUseCaseImpl m303get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
