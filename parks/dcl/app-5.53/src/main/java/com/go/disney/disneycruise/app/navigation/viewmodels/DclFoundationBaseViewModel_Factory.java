package com.go.disney.disneycruise.app.navigation.viewmodels;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclFoundationBaseViewModel_Factory implements Factory<DclFoundationBaseViewModel> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BadgeHelper> badgeHelperProvider;

    private DclFoundationBaseViewModel_Factory(Provider<BadgeHelper> provider, Provider<AppMetricsHelper> provider2) {
        this.badgeHelperProvider = provider;
        this.appMetricsHelperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclFoundationBaseViewModel m42get() {
        return newInstance((BadgeHelper) this.badgeHelperProvider.get(), (AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static DclFoundationBaseViewModel_Factory create(Provider<BadgeHelper> provider, Provider<AppMetricsHelper> provider2) {
        return new DclFoundationBaseViewModel_Factory(provider, provider2);
    }

    public static DclFoundationBaseViewModel newInstance(BadgeHelper badgeHelper, AppMetricsHelper appMetricsHelper) {
        return new DclFoundationBaseViewModel(badgeHelper, appMetricsHelper);
    }
}
