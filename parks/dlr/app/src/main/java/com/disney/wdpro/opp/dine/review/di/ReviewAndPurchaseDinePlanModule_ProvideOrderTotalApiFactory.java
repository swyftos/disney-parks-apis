package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideOrderTotalApiFactory implements e<OrderTotalApi> {
    private final j<OrderTotalApiImpl> implProvider;
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideOrderTotalApiFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<OrderTotalApiImpl> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideOrderTotalApiFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<OrderTotalApiImpl> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideOrderTotalApiFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static OrderTotalApi provideOrderTotalApi(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, OrderTotalApiImpl orderTotalApiImpl) {
        return (OrderTotalApi) i.e(reviewAndPurchaseDinePlanModule.provideOrderTotalApi(orderTotalApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderTotalApi m405get() {
        return provideOrderTotalApi(this.module, (OrderTotalApiImpl) this.implProvider.get());
    }
}
