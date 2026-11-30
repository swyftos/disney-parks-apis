package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetArrivalWindowsByFacilityUseCaseImpl_Factory implements e<GetArrivalWindowsByFacilityUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<f> authenticationManagerProvider;

    private GetArrivalWindowsByFacilityUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2) {
        this.arrivalWindowsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static GetArrivalWindowsByFacilityUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<f> jVar2) {
        return new GetArrivalWindowsByFacilityUseCaseImpl_Factory(jVar, jVar2);
    }

    public static GetArrivalWindowsByFacilityUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, f fVar) {
        return new GetArrivalWindowsByFacilityUseCaseImpl(mobileOrderArrivalWindowsRepository, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetArrivalWindowsByFacilityUseCaseImpl m81get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
