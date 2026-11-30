package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class FreezeArrivalWindowUseCaseImpl_Factory implements e<FreezeArrivalWindowUseCaseImpl> {
    private final j<MobileOrderArrivalWindowsRepository> arrivalWindowsRepositoryProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;

    private FreezeArrivalWindowUseCaseImpl_Factory(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2) {
        this.arrivalWindowsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static FreezeArrivalWindowUseCaseImpl_Factory create(j<MobileOrderArrivalWindowsRepository> jVar, j<AuthenticationManager> jVar2) {
        return new FreezeArrivalWindowUseCaseImpl_Factory(jVar, jVar2);
    }

    public static FreezeArrivalWindowUseCaseImpl newInstance(MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, AuthenticationManager authenticationManager) {
        return new FreezeArrivalWindowUseCaseImpl(mobileOrderArrivalWindowsRepository, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FreezeArrivalWindowUseCaseImpl m303get() {
        return newInstance((MobileOrderArrivalWindowsRepository) this.arrivalWindowsRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
