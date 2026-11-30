package com.go.disney.disneycruise.onboard.childpermission.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChildPermissionAnalytics_Factory implements Factory<ChildPermissionAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider;

    private ChildPermissionAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public ChildPermissionAnalytics get() {
        return newInstance(this.analyticsHelperProvider.get());
    }

    public static ChildPermissionAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        return new ChildPermissionAnalytics_Factory(analyticsHelperProvider);
    }

    public static ChildPermissionAnalytics newInstance(DclOnBoardAnalyticsHelper analyticsHelper) {
        return new ChildPermissionAnalytics(analyticsHelper);
    }
}
