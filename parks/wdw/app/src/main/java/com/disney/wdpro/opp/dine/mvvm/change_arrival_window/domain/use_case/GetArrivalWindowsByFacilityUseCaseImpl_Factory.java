package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class GetArrivalWindowsByFacilityUseCaseImpl_Factory implements e<GetArrivalWindowsByFacilityUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;

    private GetArrivalWindowsByFacilityUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2) {
        this.arrivalWindowsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static GetArrivalWindowsByFacilityUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2) {
        return new GetArrivalWindowsByFacilityUseCaseImpl_Factory(jVar, jVar2);
    }

    public static GetArrivalWindowsByFacilityUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, AuthenticationManager authenticationManager) {
        return new GetArrivalWindowsByFacilityUseCaseImpl(mobileOrderArrivalWindowsRepository, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetArrivalWindowsByFacilityUseCaseImpl m81get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
