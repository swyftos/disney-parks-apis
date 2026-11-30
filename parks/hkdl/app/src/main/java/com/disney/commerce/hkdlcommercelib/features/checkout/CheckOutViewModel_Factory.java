package com.disney.commerce.hkdlcommercelib.features.checkout;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CheckOutViewModel_Factory implements dl0.e<CheckOutViewModel> {
    private final dl0.j<AnalyticsTracker> analyticsTrackerProvider;
    private final dl0.j<Context> applicationContextProvider;
    private final dl0.j<HKDLCommerceResourceManager> commerceResourceManagerProvider;
    private final dl0.j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<MaintenanceUseCase> maintenanceUseCaseProvider;
    private final dl0.j<StoreTypeUseCase> storeTypeUseCaseProvider;

    private CheckOutViewModel_Factory(dl0.j<Context> jVar, dl0.j<HKDLCommonResourceManager> jVar2, dl0.j<HKDLCommerceResourceManager> jVar3, dl0.j<MaintenanceUseCase> jVar4, dl0.j<StoreTypeUseCase> jVar5, dl0.j<AnalyticsTracker> jVar6, dl0.j<qm.n> jVar7) {
        this.applicationContextProvider = jVar;
        this.commonResourceManagerProvider = jVar2;
        this.commerceResourceManagerProvider = jVar3;
        this.maintenanceUseCaseProvider = jVar4;
        this.storeTypeUseCaseProvider = jVar5;
        this.analyticsTrackerProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static CheckOutViewModel_Factory create(dl0.j<Context> jVar, dl0.j<HKDLCommonResourceManager> jVar2, dl0.j<HKDLCommerceResourceManager> jVar3, dl0.j<MaintenanceUseCase> jVar4, dl0.j<StoreTypeUseCase> jVar5, dl0.j<AnalyticsTracker> jVar6, dl0.j<qm.n> jVar7) {
        return new CheckOutViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static CheckOutViewModel newInstance(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, MaintenanceUseCase maintenanceUseCase, StoreTypeUseCase storeTypeUseCase, AnalyticsTracker analyticsTracker, qm.n nVar) {
        return new CheckOutViewModel(context, hKDLCommonResourceManager, hKDLCommerceResourceManager, maintenanceUseCase, storeTypeUseCase, analyticsTracker, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckOutViewModel m142get() {
        return newInstance((Context) this.applicationContextProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get(), (HKDLCommerceResourceManager) this.commerceResourceManagerProvider.get(), (MaintenanceUseCase) this.maintenanceUseCaseProvider.get(), (StoreTypeUseCase) this.storeTypeUseCaseProvider.get(), (AnalyticsTracker) this.analyticsTrackerProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
