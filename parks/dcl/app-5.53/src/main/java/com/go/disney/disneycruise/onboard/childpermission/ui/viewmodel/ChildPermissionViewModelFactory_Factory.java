package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import android.app.Application;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChildPermissionViewModelFactory_Factory implements Factory<ChildPermissionViewModelFactory> {
    private final Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;

    private ChildPermissionViewModelFactory_Factory(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.applicationProvider = applicationProvider;
        this.guestDataProvider = guestDataProvider;
        this.acceptanceServiceManagerProvider = acceptanceServiceManagerProvider;
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChildPermissionViewModelFactory m1192get() {
        return newInstance((Application) this.applicationProvider.get(), (GuestData) this.guestDataProvider.get(), (AcceptanceServiceManager) this.acceptanceServiceManagerProvider.get(), (ChildPermissionAnalytics) this.childPermissionAnalyticsProvider.get());
    }

    public static ChildPermissionViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new ChildPermissionViewModelFactory_Factory(applicationProvider, guestDataProvider, acceptanceServiceManagerProvider, childPermissionAnalyticsProvider);
    }

    public static ChildPermissionViewModelFactory newInstance(Application application, GuestData guestData, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionAnalytics childPermissionAnalytics) {
        return new ChildPermissionViewModelFactory(application, guestData, acceptanceServiceManager, childPermissionAnalytics);
    }
}
