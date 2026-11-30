package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderArrivalWindowsRepositoryImpl_Factory implements e<MobileOrderArrivalWindowsRepositoryImpl> {
    private final j<ArrivalWindowServiceApiClient> apiClientProvider;
    private final j<f> authenticationManagerProvider;
    private final j<b> dispatcherProvider;

    private MobileOrderArrivalWindowsRepositoryImpl_Factory(j<b> jVar, j<ArrivalWindowServiceApiClient> jVar2, j<f> jVar3) {
        this.dispatcherProvider = jVar;
        this.apiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static MobileOrderArrivalWindowsRepositoryImpl_Factory create(j<b> jVar, j<ArrivalWindowServiceApiClient> jVar2, j<f> jVar3) {
        return new MobileOrderArrivalWindowsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderArrivalWindowsRepositoryImpl newInstance(b bVar, ArrivalWindowServiceApiClient arrivalWindowServiceApiClient, f fVar) {
        return new MobileOrderArrivalWindowsRepositoryImpl(bVar, arrivalWindowServiceApiClient, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderArrivalWindowsRepositoryImpl m141get() {
        return newInstance((b) this.dispatcherProvider.get(), (ArrivalWindowServiceApiClient) this.apiClientProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
