package com.disney.wdpro.opp.dine.common.order;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrdersDataProcessingManagerImpl_Factory implements e<OrdersDataProcessingManagerImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final j<VnManager> vnManagerProvider;

    private OrdersDataProcessingManagerImpl_Factory(j<StickyEventBus> jVar, j<VnManager> jVar2, j<OppDataStorageManager> jVar3, j<f> jVar4, j<MobileOrderLiveConfigurations> jVar5) {
        this.eventBusProvider = jVar;
        this.vnManagerProvider = jVar2;
        this.oppDataStorageManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.mobileOrderLiveConfigurationsProvider = jVar5;
    }

    public static OrdersDataProcessingManagerImpl_Factory create(j<StickyEventBus> jVar, j<VnManager> jVar2, j<OppDataStorageManager> jVar3, j<f> jVar4, j<MobileOrderLiveConfigurations> jVar5) {
        return new OrdersDataProcessingManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrdersDataProcessingManagerImpl newInstance(StickyEventBus stickyEventBus, VnManager vnManager, OppDataStorageManager oppDataStorageManager, f fVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new OrdersDataProcessingManagerImpl(stickyEventBus, vnManager, oppDataStorageManager, fVar, mobileOrderLiveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrdersDataProcessingManagerImpl m1003get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (VnManager) this.vnManagerProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get());
    }
}
