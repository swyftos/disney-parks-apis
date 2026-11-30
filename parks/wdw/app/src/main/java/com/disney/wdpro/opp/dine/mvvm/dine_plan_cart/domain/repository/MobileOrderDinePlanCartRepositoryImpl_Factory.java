package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderDinePlanCartRepositoryImpl_Factory implements e<MobileOrderDinePlanCartRepositoryImpl> {
    private final j<ApplicabilityApi> applicabilityApiProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<OppTrustDefenderManager> oppTrustDefenderManagerProvider;
    private final j<OrderTotalApi> orderTotalApiProvider;
    private final j<OppProfileManager> profileManagerProvider;
    private final j<x> timeProvider;
    private final j<CartUpsellApi> upsellApiProvider;

    private MobileOrderDinePlanCartRepositoryImpl_Factory(j<OppSession> jVar, j<ApplicabilityApi> jVar2, j<OppTimeFormatter> jVar3, j<OppProfileManager> jVar4, j<OrderTotalApi> jVar5, j<x> jVar6, j<AuthenticationManager> jVar7, j<OppTrustDefenderManager> jVar8, j<MobileOrderLiveConfigurations> jVar9, j<CartUpsellApi> jVar10) {
        this.oppSessionProvider = jVar;
        this.applicabilityApiProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.orderTotalApiProvider = jVar5;
        this.timeProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.oppTrustDefenderManagerProvider = jVar8;
        this.mobileOrderLiveConfigurationsProvider = jVar9;
        this.upsellApiProvider = jVar10;
    }

    public static MobileOrderDinePlanCartRepositoryImpl_Factory create(j<OppSession> jVar, j<ApplicabilityApi> jVar2, j<OppTimeFormatter> jVar3, j<OppProfileManager> jVar4, j<OrderTotalApi> jVar5, j<x> jVar6, j<AuthenticationManager> jVar7, j<OppTrustDefenderManager> jVar8, j<MobileOrderLiveConfigurations> jVar9, j<CartUpsellApi> jVar10) {
        return new MobileOrderDinePlanCartRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static MobileOrderDinePlanCartRepositoryImpl newInstance(OppSession oppSession, ApplicabilityApi applicabilityApi, OppTimeFormatter oppTimeFormatter, OppProfileManager oppProfileManager, OrderTotalApi orderTotalApi, x xVar, AuthenticationManager authenticationManager, OppTrustDefenderManager oppTrustDefenderManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, CartUpsellApi cartUpsellApi) {
        return new MobileOrderDinePlanCartRepositoryImpl(oppSession, applicabilityApi, oppTimeFormatter, oppProfileManager, orderTotalApi, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations, cartUpsellApi);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartRepositoryImpl m96get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (ApplicabilityApi) this.applicabilityApiProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppProfileManager) this.profileManagerProvider.get(), (OrderTotalApi) this.orderTotalApiProvider.get(), (x) this.timeProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OppTrustDefenderManager) this.oppTrustDefenderManagerProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (CartUpsellApi) this.upsellApiProvider.get());
    }
}
