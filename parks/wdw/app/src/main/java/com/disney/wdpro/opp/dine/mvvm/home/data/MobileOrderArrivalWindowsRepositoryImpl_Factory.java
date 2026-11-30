package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import jm0.e;
import jm0.j;
import oq.b;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderArrivalWindowsRepositoryImpl_Factory implements e<MobileOrderArrivalWindowsRepositoryImpl> {
    private final j<ArrivalWindowServiceApiClient> apiClientProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<b> dispatcherProvider;

    private MobileOrderArrivalWindowsRepositoryImpl_Factory(j<b> jVar, j<ArrivalWindowServiceApiClient> jVar2, j<AuthenticationManager> jVar3) {
        this.dispatcherProvider = jVar;
        this.apiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static MobileOrderArrivalWindowsRepositoryImpl_Factory create(j<b> jVar, j<ArrivalWindowServiceApiClient> jVar2, j<AuthenticationManager> jVar3) {
        return new MobileOrderArrivalWindowsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderArrivalWindowsRepositoryImpl newInstance(b bVar, ArrivalWindowServiceApiClient arrivalWindowServiceApiClient, AuthenticationManager authenticationManager) {
        return new MobileOrderArrivalWindowsRepositoryImpl(bVar, arrivalWindowServiceApiClient, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderArrivalWindowsRepositoryImpl m141get() {
        return newInstance((b) this.dispatcherProvider.get(), (ArrivalWindowServiceApiClient) this.apiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
