package com.disney.wdpro.opp.dine.mvvm.menu.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderMenuRepositoryImpl_Factory implements e<MobileOrderMenuRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderApiClient> mobileOrderApiClientProvider;
    private final j<OrderPlatformApiClient> orderPlatformApiClientProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;

    private MobileOrderMenuRepositoryImpl_Factory(j<MobileOrderApiClient> jVar, j<AuthenticationManager> jVar2, j<ProfileManager> jVar3, j<x> jVar4, j<OrderPlatformApiClient> jVar5) {
        this.mobileOrderApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.orderPlatformApiClientProvider = jVar5;
    }

    public static MobileOrderMenuRepositoryImpl_Factory create(j<MobileOrderApiClient> jVar, j<AuthenticationManager> jVar2, j<ProfileManager> jVar3, j<x> jVar4, j<OrderPlatformApiClient> jVar5) {
        return new MobileOrderMenuRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderMenuRepositoryImpl newInstance(MobileOrderApiClient mobileOrderApiClient, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, OrderPlatformApiClient orderPlatformApiClient) {
        return new MobileOrderMenuRepositoryImpl(mobileOrderApiClient, authenticationManager, profileManager, xVar, orderPlatformApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuRepositoryImpl m220get() {
        return newInstance((MobileOrderApiClient) this.mobileOrderApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (x) this.timeProvider.get(), (OrderPlatformApiClient) this.orderPlatformApiClientProvider.get());
    }
}
