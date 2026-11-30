package com.disney.wdpro.sag.stores;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.stores.factory.StoreListViewFactory;
import oo.m;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoStoreListViewModel_Factory implements jm0.e<ScanAndGoStoreListViewModel> {
    private final jm0.j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<ScanAndGoCopyProvider> copyProvider;
    private final jm0.j<MobileCheckoutStoreListEventRecorder> eventRecorderProvider;
    private final jm0.j<m> facilityRepositoryProvider;
    private final jm0.j<MobileCheckoutPastOrdersEventRecorder> pastOrdersEventRecorderProvider;
    private final jm0.j<ScanAndGoStoresRepository> scanAndGoStoresRepositoryProvider;
    private final jm0.j<ScanAndGoSession> sessionProvider;
    private final jm0.j<StoreListViewFactory> storeListViewFactoryProvider;

    private ScanAndGoStoreListViewModel_Factory(jm0.j<ScanAndGoSession> jVar, jm0.j<ScanAndGoStoresRepository> jVar2, jm0.j<StoreListViewFactory> jVar3, jm0.j<ScanAndGoAnalyticsHelper> jVar4, jm0.j<m> jVar5, jm0.j<MobileCheckoutStoreListEventRecorder> jVar6, jm0.j<MobileCheckoutPastOrdersEventRecorder> jVar7, jm0.j<ScanAndGoCopyProvider> jVar8) {
        this.sessionProvider = jVar;
        this.scanAndGoStoresRepositoryProvider = jVar2;
        this.storeListViewFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.eventRecorderProvider = jVar6;
        this.pastOrdersEventRecorderProvider = jVar7;
        this.copyProvider = jVar8;
    }

    public static ScanAndGoStoreListViewModel_Factory create(jm0.j<ScanAndGoSession> jVar, jm0.j<ScanAndGoStoresRepository> jVar2, jm0.j<StoreListViewFactory> jVar3, jm0.j<ScanAndGoAnalyticsHelper> jVar4, jm0.j<m> jVar5, jm0.j<MobileCheckoutStoreListEventRecorder> jVar6, jm0.j<MobileCheckoutPastOrdersEventRecorder> jVar7, jm0.j<ScanAndGoCopyProvider> jVar8) {
        return new ScanAndGoStoreListViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static ScanAndGoStoreListViewModel newInstance(ScanAndGoSession scanAndGoSession, ScanAndGoStoresRepository scanAndGoStoresRepository, StoreListViewFactory storeListViewFactory, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, m mVar, MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder, MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new ScanAndGoStoreListViewModel(scanAndGoSession, scanAndGoStoresRepository, storeListViewFactory, scanAndGoAnalyticsHelper, mVar, mobileCheckoutStoreListEventRecorder, mobileCheckoutPastOrdersEventRecorder, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoreListViewModel m214get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (ScanAndGoStoresRepository) this.scanAndGoStoresRepositoryProvider.get(), (StoreListViewFactory) this.storeListViewFactoryProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (m) this.facilityRepositoryProvider.get(), (MobileCheckoutStoreListEventRecorder) this.eventRecorderProvider.get(), (MobileCheckoutPastOrdersEventRecorder) this.pastOrdersEventRecorderProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
