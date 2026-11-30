package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductDetailViewModel_Factory implements dl0.e<ProductDetailViewModel> {
    private final dl0.j<AnalyticsTracker> analyticsTrackerProvider;
    private final dl0.j<Context> applicationContextProvider;
    private final dl0.j<HKDLCommerceResourceManager> commerceResourceManagerProvider;
    private final dl0.j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final dl0.j<qm.n> crashHelperProvider;

    private ProductDetailViewModel_Factory(dl0.j<Context> jVar, dl0.j<HKDLCommonResourceManager> jVar2, dl0.j<HKDLCommerceResourceManager> jVar3, dl0.j<AnalyticsTracker> jVar4, dl0.j<qm.n> jVar5) {
        this.applicationContextProvider = jVar;
        this.commonResourceManagerProvider = jVar2;
        this.commerceResourceManagerProvider = jVar3;
        this.analyticsTrackerProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static ProductDetailViewModel_Factory create(dl0.j<Context> jVar, dl0.j<HKDLCommonResourceManager> jVar2, dl0.j<HKDLCommerceResourceManager> jVar3, dl0.j<AnalyticsTracker> jVar4, dl0.j<qm.n> jVar5) {
        return new ProductDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ProductDetailViewModel newInstance(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, AnalyticsTracker analyticsTracker, qm.n nVar) {
        return new ProductDetailViewModel(context, hKDLCommonResourceManager, hKDLCommerceResourceManager, analyticsTracker, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductDetailViewModel m205get() {
        return newInstance((Context) this.applicationContextProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get(), (HKDLCommerceResourceManager) this.commerceResourceManagerProvider.get(), (AnalyticsTracker) this.analyticsTrackerProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
