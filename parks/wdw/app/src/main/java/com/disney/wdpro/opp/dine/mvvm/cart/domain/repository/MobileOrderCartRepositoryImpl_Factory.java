package com.disney.wdpro.opp.dine.mvvm.cart.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderCartRepositoryImpl_Factory implements e<MobileOrderCartRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CartUpsellApi> cartUpsellApiProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppTrustDefenderManager> oppTrustDefenderManagerProvider;
    private final j<OrderTotalApi> orderTotalApiProvider;
    private final j<OppProfileManager> profileManagerProvider;
    private final j<OppSession> sessionProvider;
    private final j<x> timeProvider;

    private MobileOrderCartRepositoryImpl_Factory(j<OppSession> jVar, j<CartUpsellApi> jVar2, j<OrderTotalApi> jVar3, j<x> jVar4, j<AuthenticationManager> jVar5, j<OppTrustDefenderManager> jVar6, j<OppProfileManager> jVar7, j<MobileOrderLiveConfigurations> jVar8, j<MobileOrderCopyProvider> jVar9) {
        this.sessionProvider = jVar;
        this.cartUpsellApiProvider = jVar2;
        this.orderTotalApiProvider = jVar3;
        this.timeProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.oppTrustDefenderManagerProvider = jVar6;
        this.profileManagerProvider = jVar7;
        this.mobileOrderLiveConfigurationsProvider = jVar8;
        this.copyProvider = jVar9;
    }

    public static MobileOrderCartRepositoryImpl_Factory create(j<OppSession> jVar, j<CartUpsellApi> jVar2, j<OrderTotalApi> jVar3, j<x> jVar4, j<AuthenticationManager> jVar5, j<OppTrustDefenderManager> jVar6, j<OppProfileManager> jVar7, j<MobileOrderLiveConfigurations> jVar8, j<MobileOrderCopyProvider> jVar9) {
        return new MobileOrderCartRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static MobileOrderCartRepositoryImpl newInstance(OppSession oppSession, CartUpsellApi cartUpsellApi, OrderTotalApi orderTotalApi, x xVar, AuthenticationManager authenticationManager, OppTrustDefenderManager oppTrustDefenderManager, OppProfileManager oppProfileManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderCartRepositoryImpl(oppSession, cartUpsellApi, orderTotalApi, xVar, authenticationManager, oppTrustDefenderManager, oppProfileManager, mobileOrderLiveConfigurations, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartRepositoryImpl m39get() {
        return newInstance((OppSession) this.sessionProvider.get(), (CartUpsellApi) this.cartUpsellApiProvider.get(), (OrderTotalApi) this.orderTotalApiProvider.get(), (x) this.timeProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppTrustDefenderManager) this.oppTrustDefenderManagerProvider.get(), (OppProfileManager) this.profileManagerProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
