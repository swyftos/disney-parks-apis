package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChildPermissionToggleViewModelFactory_Factory implements Factory<ChildPermissionToggleViewModelFactory> {
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;
    private final Provider<ChildPermissionManager> childPermissionManagerProvider;

    private ChildPermissionToggleViewModelFactory_Factory(Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.childPermissionManagerProvider = childPermissionManagerProvider;
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ChildPermissionToggleViewModelFactory get() {
        return newInstance(this.childPermissionManagerProvider.get(), this.childPermissionAnalyticsProvider.get());
    }

    public static ChildPermissionToggleViewModelFactory_Factory create(Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new ChildPermissionToggleViewModelFactory_Factory(childPermissionManagerProvider, childPermissionAnalyticsProvider);
    }

    public static ChildPermissionToggleViewModelFactory newInstance(ChildPermissionManager childPermissionManager, ChildPermissionAnalytics childPermissionAnalytics) {
        return new ChildPermissionToggleViewModelFactory(childPermissionManager, childPermissionAnalytics);
    }
}
