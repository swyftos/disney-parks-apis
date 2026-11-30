package com.disney.wdpro.opp.dine.mvvm.promo.domain.repository;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import jm0.e;
import jm0.j;
import oq.b;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderPromotionsRepositoryImpl_Factory implements e<MobileOrderPromotionsRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<b> dispatcherProvider;
    private final j<MobileOrderApiClient> mobileOrderApiClientProvider;

    private MobileOrderPromotionsRepositoryImpl_Factory(j<b> jVar, j<MobileOrderApiClient> jVar2, j<AuthenticationManager> jVar3) {
        this.dispatcherProvider = jVar;
        this.mobileOrderApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static MobileOrderPromotionsRepositoryImpl_Factory create(j<b> jVar, j<MobileOrderApiClient> jVar2, j<AuthenticationManager> jVar3) {
        return new MobileOrderPromotionsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderPromotionsRepositoryImpl newInstance(b bVar, MobileOrderApiClient mobileOrderApiClient, AuthenticationManager authenticationManager) {
        return new MobileOrderPromotionsRepositoryImpl(bVar, mobileOrderApiClient, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderPromotionsRepositoryImpl m287get() {
        return newInstance((b) this.dispatcherProvider.get(), (MobileOrderApiClient) this.mobileOrderApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
