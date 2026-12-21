package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PrivacyDisclosureViewModel_Factory implements Factory<PrivacyDisclosureViewModel> {
    private final Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;

    private PrivacyDisclosureViewModel_Factory(Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        this.childPermissionAnalyticsProvider = childPermissionAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PrivacyDisclosureViewModel m1195get() {
        return newInstance((ChildPermissionAnalytics) this.childPermissionAnalyticsProvider.get());
    }

    public static PrivacyDisclosureViewModel_Factory create(Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider) {
        return new PrivacyDisclosureViewModel_Factory(childPermissionAnalyticsProvider);
    }

    public static PrivacyDisclosureViewModel newInstance(ChildPermissionAnalytics childPermissionAnalytics) {
        return new PrivacyDisclosureViewModel(childPermissionAnalytics);
    }
}
