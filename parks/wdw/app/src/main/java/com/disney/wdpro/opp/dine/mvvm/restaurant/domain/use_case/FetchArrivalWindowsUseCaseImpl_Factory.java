package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class FetchArrivalWindowsUseCaseImpl_Factory implements e<FetchArrivalWindowsUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;

    private FetchArrivalWindowsUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2) {
        this.arrivalWindowsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static FetchArrivalWindowsUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2) {
        return new FetchArrivalWindowsUseCaseImpl_Factory(jVar, jVar2);
    }

    public static FetchArrivalWindowsUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, AuthenticationManager authenticationManager) {
        return new FetchArrivalWindowsUseCaseImpl(mobileOrderArrivalWindowsRepository, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchArrivalWindowsUseCaseImpl m302get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
