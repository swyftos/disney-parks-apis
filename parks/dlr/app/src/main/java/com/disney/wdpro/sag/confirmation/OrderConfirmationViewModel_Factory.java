package com.disney.wdpro.sag.confirmation;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapper;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class OrderConfirmationViewModel_Factory implements tk0.e<OrderConfirmationViewModel> {
    private final j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<MobileCheckoutConfirmationEventRecorder> eventRecorderProvider;
    private final j<OrderItemMapper> orderItemMapperProvider;
    private final j<OrdersRepository> ordersRepositoryProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<x> timeProvider;

    private OrderConfirmationViewModel_Factory(j<ScanAndGoSession> jVar, j<OrdersRepository> jVar2, j<OrderItemMapper> jVar3, j<ScanAndGoAnalyticsHelper> jVar4, j<x> jVar5, j<ScanAndGoCopyProvider> jVar6, j<MobileCheckoutConfirmationEventRecorder> jVar7) {
        this.sessionProvider = jVar;
        this.ordersRepositoryProvider = jVar2;
        this.orderItemMapperProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.timeProvider = jVar5;
        this.copyProvider = jVar6;
        this.eventRecorderProvider = jVar7;
    }

    public static OrderConfirmationViewModel_Factory create(j<ScanAndGoSession> jVar, j<OrdersRepository> jVar2, j<OrderItemMapper> jVar3, j<ScanAndGoAnalyticsHelper> jVar4, j<x> jVar5, j<ScanAndGoCopyProvider> jVar6, j<MobileCheckoutConfirmationEventRecorder> jVar7) {
        return new OrderConfirmationViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OrderConfirmationViewModel newInstance(ScanAndGoSession scanAndGoSession, OrdersRepository ordersRepository, OrderItemMapper orderItemMapper, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, x xVar, ScanAndGoCopyProvider scanAndGoCopyProvider, MobileCheckoutConfirmationEventRecorder mobileCheckoutConfirmationEventRecorder) {
        return new OrderConfirmationViewModel(scanAndGoSession, ordersRepository, orderItemMapper, scanAndGoAnalyticsHelper, xVar, scanAndGoCopyProvider, mobileCheckoutConfirmationEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderConfirmationViewModel m158get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (OrdersRepository) this.ordersRepositoryProvider.get(), (OrderItemMapper) this.orderItemMapperProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get(), (MobileCheckoutConfirmationEventRecorder) this.eventRecorderProvider.get());
    }
}
