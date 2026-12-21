package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChildPermissionToggleViewModelFactory_Factory implements Factory<ChildPermissionToggleViewModelFactory> {
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;
    private final Provider<ChildPermissionManager> childPermissionManagerProvider;

    private ChildPermissionToggleViewModelFactory_Factory(Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.childPermissionManagerProvider = childPermissionManagerProvider;
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChildPermissionToggleViewModelFactory m1190get() {
        return newInstance((ChildPermissionManager) this.childPermissionManagerProvider.get(), (ChildPermissionAnalytics) this.childPermissionAnalyticsProvider.get());
    }

    public static ChildPermissionToggleViewModelFactory_Factory create(Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new ChildPermissionToggleViewModelFactory_Factory(childPermissionManagerProvider, childPermissionAnalyticsProvider);
    }

    public static ChildPermissionToggleViewModelFactory newInstance(ChildPermissionManager childPermissionManager, ChildPermissionAnalytics childPermissionAnalytics) {
        return new ChildPermissionToggleViewModelFactory(childPermissionManager, childPermissionAnalytics);
    }
}
