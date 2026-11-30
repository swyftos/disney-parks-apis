package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivacyDisclosureViewModel_Factory implements Factory<PrivacyDisclosureViewModel> {
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;

    private PrivacyDisclosureViewModel_Factory(Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public PrivacyDisclosureViewModel get() {
        return newInstance(this.childPermissionAnalyticsProvider.get());
    }

    public static PrivacyDisclosureViewModel_Factory create(Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new PrivacyDisclosureViewModel_Factory(childPermissionAnalyticsProvider);
    }

    public static PrivacyDisclosureViewModel newInstance(ChildPermissionAnalytics childPermissionAnalytics) {
        return new PrivacyDisclosureViewModel(childPermissionAnalytics);
    }
}
