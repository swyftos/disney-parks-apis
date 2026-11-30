package com.disney.wdpro.opp.dine.mvvm.promo.domain.repository;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsRepositoryImpl_Factory implements e<MobileOrderPromotionsRepositoryImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<b> dispatcherProvider;
    private final j<MobileOrderApiClient> mobileOrderApiClientProvider;

    private MobileOrderPromotionsRepositoryImpl_Factory(j<b> jVar, j<MobileOrderApiClient> jVar2, j<f> jVar3) {
        this.dispatcherProvider = jVar;
        this.mobileOrderApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static MobileOrderPromotionsRepositoryImpl_Factory create(j<b> jVar, j<MobileOrderApiClient> jVar2, j<f> jVar3) {
        return new MobileOrderPromotionsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderPromotionsRepositoryImpl newInstance(b bVar, MobileOrderApiClient mobileOrderApiClient, f fVar) {
        return new MobileOrderPromotionsRepositoryImpl(bVar, mobileOrderApiClient, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderPromotionsRepositoryImpl m287get() {
        return newInstance((b) this.dispatcherProvider.get(), (MobileOrderApiClient) this.mobileOrderApiClientProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
