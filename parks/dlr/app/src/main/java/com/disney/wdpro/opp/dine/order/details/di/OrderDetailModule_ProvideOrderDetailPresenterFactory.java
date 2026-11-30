package com.disney.wdpro.opp.dine.order.details.di;

import com.disney.wdpro.opp.dine.order.details.OrderDetailPresenter;
import com.disney.wdpro.opp.dine.order.details.OrderDetailPresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OrderDetailModule_ProvideOrderDetailPresenterFactory implements e<OrderDetailPresenter> {
    private final j<OrderDetailPresenterImpl> implProvider;
    private final OrderDetailModule module;

    private OrderDetailModule_ProvideOrderDetailPresenterFactory(OrderDetailModule orderDetailModule, j<OrderDetailPresenterImpl> jVar) {
        this.module = orderDetailModule;
        this.implProvider = jVar;
    }

    public static OrderDetailModule_ProvideOrderDetailPresenterFactory create(OrderDetailModule orderDetailModule, j<OrderDetailPresenterImpl> jVar) {
        return new OrderDetailModule_ProvideOrderDetailPresenterFactory(orderDetailModule, jVar);
    }

    public static OrderDetailPresenter provideOrderDetailPresenter(OrderDetailModule orderDetailModule, OrderDetailPresenterImpl orderDetailPresenterImpl) {
        return (OrderDetailPresenter) i.e(orderDetailModule.provideOrderDetailPresenter(orderDetailPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderDetailPresenter m367get() {
        return provideOrderDetailPresenter(this.module, (OrderDetailPresenterImpl) this.implProvider.get());
    }
}
