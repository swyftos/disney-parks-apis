package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import com.google.common.collect.ImmutableList;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class BottomBarViewModel_Factory implements Factory<BottomBarViewModel> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<BadgeCounterViewModel> badgeCounterViewModelProvider;
    private final Provider<ImmutableList<BottomTabBarItem>> itmsProvider;

    public BottomBarViewModel_Factory(Provider<ImmutableList<BottomTabBarItem>> itmsProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<BadgeCounterViewModel> badgeCounterViewModelProvider) {
        this.itmsProvider = itmsProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.badgeCounterViewModelProvider = badgeCounterViewModelProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BottomBarViewModel m30get() {
        return provideInstance(this.itmsProvider, this.analyticsHelperProvider, this.badgeCounterViewModelProvider);
    }

    public static BottomBarViewModel provideInstance(Provider<ImmutableList<BottomTabBarItem>> itmsProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<BadgeCounterViewModel> badgeCounterViewModelProvider) {
        return new BottomBarViewModel((ImmutableList) itmsProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get(), (BadgeCounterViewModel) badgeCounterViewModelProvider.get());
    }

    public static BottomBarViewModel_Factory create(Provider<ImmutableList<BottomTabBarItem>> itmsProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<BadgeCounterViewModel> badgeCounterViewModelProvider) {
        return new BottomBarViewModel_Factory(itmsProvider, analyticsHelperProvider, badgeCounterViewModelProvider);
    }

    public static BottomBarViewModel newBottomBarViewModel(ImmutableList<BottomTabBarItem> itms, AnalyticsHelper analyticsHelper, BadgeCounterViewModel badgeCounterViewModel) {
        return new BottomBarViewModel(itms, analyticsHelper, badgeCounterViewModel);
    }
}
