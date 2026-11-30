package com.disney.wdpro.sag.stores;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.stores.factory.StoreListViewFactory;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoStoreListViewModel_Factory implements tk0.e<ScanAndGoStoreListViewModel> {
    private final tk0.j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<ScanAndGoCopyProvider> copyProvider;
    private final tk0.j<MobileCheckoutStoreListEventRecorder> eventRecorderProvider;
    private final tk0.j<l> facilityRepositoryProvider;
    private final tk0.j<MobileCheckoutPastOrdersEventRecorder> pastOrdersEventRecorderProvider;
    private final tk0.j<ScanAndGoStoresRepository> scanAndGoStoresRepositoryProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<StoreListViewFactory> storeListViewFactoryProvider;

    private ScanAndGoStoreListViewModel_Factory(tk0.j<ScanAndGoSession> jVar, tk0.j<ScanAndGoStoresRepository> jVar2, tk0.j<StoreListViewFactory> jVar3, tk0.j<ScanAndGoAnalyticsHelper> jVar4, tk0.j<l> jVar5, tk0.j<MobileCheckoutStoreListEventRecorder> jVar6, tk0.j<MobileCheckoutPastOrdersEventRecorder> jVar7, tk0.j<ScanAndGoCopyProvider> jVar8) {
        this.sessionProvider = jVar;
        this.scanAndGoStoresRepositoryProvider = jVar2;
        this.storeListViewFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.eventRecorderProvider = jVar6;
        this.pastOrdersEventRecorderProvider = jVar7;
        this.copyProvider = jVar8;
    }

    public static ScanAndGoStoreListViewModel_Factory create(tk0.j<ScanAndGoSession> jVar, tk0.j<ScanAndGoStoresRepository> jVar2, tk0.j<StoreListViewFactory> jVar3, tk0.j<ScanAndGoAnalyticsHelper> jVar4, tk0.j<l> jVar5, tk0.j<MobileCheckoutStoreListEventRecorder> jVar6, tk0.j<MobileCheckoutPastOrdersEventRecorder> jVar7, tk0.j<ScanAndGoCopyProvider> jVar8) {
        return new ScanAndGoStoreListViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static ScanAndGoStoreListViewModel newInstance(ScanAndGoSession scanAndGoSession, ScanAndGoStoresRepository scanAndGoStoresRepository, StoreListViewFactory storeListViewFactory, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, l lVar, MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder, MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new ScanAndGoStoreListViewModel(scanAndGoSession, scanAndGoStoresRepository, storeListViewFactory, scanAndGoAnalyticsHelper, lVar, mobileCheckoutStoreListEventRecorder, mobileCheckoutPastOrdersEventRecorder, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoreListViewModel m313get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (ScanAndGoStoresRepository) this.scanAndGoStoresRepositoryProvider.get(), (StoreListViewFactory) this.storeListViewFactoryProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (l) this.facilityRepositoryProvider.get(), (MobileCheckoutStoreListEventRecorder) this.eventRecorderProvider.get(), (MobileCheckoutPastOrdersEventRecorder) this.pastOrdersEventRecorderProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
