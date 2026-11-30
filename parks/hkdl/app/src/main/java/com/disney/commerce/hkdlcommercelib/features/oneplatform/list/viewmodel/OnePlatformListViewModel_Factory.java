package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class OnePlatformListViewModel_Factory implements dl0.e<OnePlatformListViewModel> {
    private final j<AnalyticsTracker> analyticsTrackerProvider;
    private final j<Context> applicationContextProvider;
    private final j<HKDLCommerceResourceManager> commerceResourceManagerProvider;
    private final j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final j<n> crashHelperProvider;

    private OnePlatformListViewModel_Factory(j<Context> jVar, j<HKDLCommonResourceManager> jVar2, j<HKDLCommerceResourceManager> jVar3, j<AnalyticsTracker> jVar4, j<n> jVar5) {
        this.applicationContextProvider = jVar;
        this.commonResourceManagerProvider = jVar2;
        this.commerceResourceManagerProvider = jVar3;
        this.analyticsTrackerProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OnePlatformListViewModel_Factory create(j<Context> jVar, j<HKDLCommonResourceManager> jVar2, j<HKDLCommerceResourceManager> jVar3, j<AnalyticsTracker> jVar4, j<n> jVar5) {
        return new OnePlatformListViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OnePlatformListViewModel newInstance(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, AnalyticsTracker analyticsTracker, n nVar) {
        return new OnePlatformListViewModel(context, hKDLCommonResourceManager, hKDLCommerceResourceManager, analyticsTracker, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnePlatformListViewModel m198get() {
        return newInstance((Context) this.applicationContextProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get(), (HKDLCommerceResourceManager) this.commerceResourceManagerProvider.get(), (AnalyticsTracker) this.analyticsTrackerProvider.get(), (n) this.crashHelperProvider.get());
    }
}
