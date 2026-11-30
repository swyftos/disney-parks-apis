package com.disney.wdpro.sag.purchases;

import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.purchases.factory.OrderListViewDelegateFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PastPurchasesViewModel_Factory implements e<PastPurchasesViewModel> {
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<MobileCheckoutPastOrdersEventRecorder> eventRecorderProvider;
    private final j<OrderListViewDelegateFactory> orderListViewDelegateFactoryProvider;
    private final j<OrdersRepository> ordersRepositoryProvider;
    private final j<ScanAndGoAnalyticsHelper> scanAndGoAnalyticsHelperProvider;

    private PastPurchasesViewModel_Factory(j<OrdersRepository> jVar, j<OrderListViewDelegateFactory> jVar2, j<ScanAndGoAnalyticsHelper> jVar3, j<MobileCheckoutPastOrdersEventRecorder> jVar4, j<ScanAndGoCopyProvider> jVar5) {
        this.ordersRepositoryProvider = jVar;
        this.orderListViewDelegateFactoryProvider = jVar2;
        this.scanAndGoAnalyticsHelperProvider = jVar3;
        this.eventRecorderProvider = jVar4;
        this.copyProvider = jVar5;
    }

    public static PastPurchasesViewModel_Factory create(j<OrdersRepository> jVar, j<OrderListViewDelegateFactory> jVar2, j<ScanAndGoAnalyticsHelper> jVar3, j<MobileCheckoutPastOrdersEventRecorder> jVar4, j<ScanAndGoCopyProvider> jVar5) {
        return new PastPurchasesViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static PastPurchasesViewModel newInstance(OrdersRepository ordersRepository, OrderListViewDelegateFactory orderListViewDelegateFactory, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new PastPurchasesViewModel(ordersRepository, orderListViewDelegateFactory, scanAndGoAnalyticsHelper, mobileCheckoutPastOrdersEventRecorder, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PastPurchasesViewModel m273get() {
        return newInstance((OrdersRepository) this.ordersRepositoryProvider.get(), (OrderListViewDelegateFactory) this.orderListViewDelegateFactoryProvider.get(), (ScanAndGoAnalyticsHelper) this.scanAndGoAnalyticsHelperProvider.get(), (MobileCheckoutPastOrdersEventRecorder) this.eventRecorderProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
