package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivacyDisclosureViewModelFactory_Factory implements Factory<PrivacyDisclosureViewModelFactory> {
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;

    private PrivacyDisclosureViewModelFactory_Factory(Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public PrivacyDisclosureViewModelFactory get() {
        return newInstance(this.childPermissionAnalyticsProvider.get());
    }

    public static PrivacyDisclosureViewModelFactory_Factory create(Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new PrivacyDisclosureViewModelFactory_Factory(childPermissionAnalyticsProvider);
    }

    public static PrivacyDisclosureViewModelFactory newInstance(ChildPermissionAnalytics childPermissionAnalytics) {
        return new PrivacyDisclosureViewModelFactory(childPermissionAnalytics);
    }
}
