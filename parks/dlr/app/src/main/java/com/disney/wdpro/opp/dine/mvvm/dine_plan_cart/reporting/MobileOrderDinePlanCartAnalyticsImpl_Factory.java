package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting;

import com.disney.wdpro.opp.dine.analytics.CartScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartAnalyticsImpl_Factory implements e<MobileOrderDinePlanCartAnalyticsImpl> {
    private final j<OppAnalyticsHelper> analyticsHelperProvider;
    private final j<CartScreenAnalyticsManager> cartScreenAnalyticsProvider;
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private MobileOrderDinePlanCartAnalyticsImpl_Factory(j<OppAnalyticsHelper> jVar, j<CartScreenAnalyticsManager> jVar2, j<MobileOrderDinePlanCartRepository> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.cartScreenAnalyticsProvider = jVar2;
        this.repositoryProvider = jVar3;
    }

    public static MobileOrderDinePlanCartAnalyticsImpl_Factory create(j<OppAnalyticsHelper> jVar, j<CartScreenAnalyticsManager> jVar2, j<MobileOrderDinePlanCartRepository> jVar3) {
        return new MobileOrderDinePlanCartAnalyticsImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderDinePlanCartAnalyticsImpl newInstance(OppAnalyticsHelper oppAnalyticsHelper, CartScreenAnalyticsManager cartScreenAnalyticsManager, MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        return new MobileOrderDinePlanCartAnalyticsImpl(oppAnalyticsHelper, cartScreenAnalyticsManager, mobileOrderDinePlanCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartAnalyticsImpl m140get() {
        return newInstance((OppAnalyticsHelper) this.analyticsHelperProvider.get(), (CartScreenAnalyticsManager) this.cartScreenAnalyticsProvider.get(), (MobileOrderDinePlanCartRepository) this.repositoryProvider.get());
    }
}
