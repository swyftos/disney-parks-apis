package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import android.app.Application;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public ChildPermissionViewModelFactory get() {
        return newInstance(this.applicationProvider.get(), this.guestDataProvider.get(), this.acceptanceServiceManagerProvider.get(), this.childPermissionAnalyticsProvider.get());
    }

    public static ChildPermissionViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new ChildPermissionViewModelFactory_Factory(applicationProvider, guestDataProvider, acceptanceServiceManagerProvider, childPermissionAnalyticsProvider);
    }

    public static ChildPermissionViewModelFactory newInstance(Application application, GuestData guestData, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionAnalytics childPermissionAnalytics) {
        return new ChildPermissionViewModelFactory(application, guestData, acceptanceServiceManager, childPermissionAnalytics);
    }
}
