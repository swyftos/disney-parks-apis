package com.go.disney.disneycruise.app.navigation.viewmodels;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclFoundationBaseViewModel_Factory implements Factory<DclFoundationBaseViewModel> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BadgeHelper> badgeHelperProvider;

    private DclFoundationBaseViewModel_Factory(Provider<BadgeHelper> provider, Provider<AppMetricsHelper> provider2) {
        this.badgeHelperProvider = provider;
        this.appMetricsHelperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public DclFoundationBaseViewModel get() {
        return newInstance(this.badgeHelperProvider.get(), this.appMetricsHelperProvider.get());
    }

    public static DclFoundationBaseViewModel_Factory create(Provider<BadgeHelper> provider, Provider<AppMetricsHelper> provider2) {
        return new DclFoundationBaseViewModel_Factory(provider, provider2);
    }

    public static DclFoundationBaseViewModel newInstance(BadgeHelper badgeHelper, AppMetricsHelper appMetricsHelper) {
        return new DclFoundationBaseViewModel(badgeHelper, appMetricsHelper);
    }
}
