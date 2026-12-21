package com.go.disney.disneycruise.onboard.childpermission.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChildPermissionAnalytics_Factory implements Factory<ChildPermissionAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider;

    private ChildPermissionAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChildPermissionAnalytics m1170get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.analyticsHelperProvider.get());
    }

    public static ChildPermissionAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> analyticsHelperProvider) {
        return new ChildPermissionAnalytics_Factory(analyticsHelperProvider);
    }

    public static ChildPermissionAnalytics newInstance(DclOnBoardAnalyticsHelper analyticsHelper) {
        return new ChildPermissionAnalytics(analyticsHelper);
    }
}
