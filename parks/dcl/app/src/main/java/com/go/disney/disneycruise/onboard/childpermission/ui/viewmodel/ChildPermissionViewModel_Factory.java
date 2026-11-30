package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import android.app.Application;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChildPermissionViewModel_Factory implements Factory<ChildPermissionViewModel> {
    private final Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;

    private ChildPermissionViewModel_Factory(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.applicationProvider = applicationProvider;
        this.guestDataProvider = guestDataProvider;
        this.acceptanceServiceManagerProvider = acceptanceServiceManagerProvider;
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ChildPermissionViewModel get() {
        return newInstance(this.applicationProvider.get(), this.guestDataProvider.get(), this.acceptanceServiceManagerProvider.get(), this.childPermissionAnalyticsProvider.get());
    }

    public static ChildPermissionViewModel_Factory create(Provider<Application> applicationProvider, Provider<GuestData> guestDataProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new ChildPermissionViewModel_Factory(applicationProvider, guestDataProvider, acceptanceServiceManagerProvider, childPermissionAnalyticsProvider);
    }

    public static ChildPermissionViewModel newInstance(Application application, GuestData guestData, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionAnalytics childPermissionAnalytics) {
        return new ChildPermissionViewModel(application, guestData, acceptanceServiceManager, childPermissionAnalytics);
    }
}
