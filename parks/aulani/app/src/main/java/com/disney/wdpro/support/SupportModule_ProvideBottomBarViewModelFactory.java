package com.disney.wdpro.support;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideBottomBarViewModelFactory implements Factory<ViewModel> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<BadgeCounterViewModel> badgeCounterViewModelProvider;
    private final Provider<List<BottomTabBarItem>> itemsProvider;
    private final SupportModule module;

    public SupportModule_ProvideBottomBarViewModelFactory(SupportModule module, Provider<List<BottomTabBarItem>> itemsProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<BadgeCounterViewModel> badgeCounterViewModelProvider) {
        this.module = module;
        this.itemsProvider = itemsProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.badgeCounterViewModelProvider = badgeCounterViewModelProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModel m15get() {
        return provideInstance(this.module, this.itemsProvider, this.analyticsHelperProvider, this.badgeCounterViewModelProvider);
    }

    public static ViewModel provideInstance(SupportModule module, Provider<List<BottomTabBarItem>> itemsProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<BadgeCounterViewModel> badgeCounterViewModelProvider) {
        return proxyProvideBottomBarViewModel(module, (List) itemsProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get(), (BadgeCounterViewModel) badgeCounterViewModelProvider.get());
    }

    public static SupportModule_ProvideBottomBarViewModelFactory create(SupportModule module, Provider<List<BottomTabBarItem>> itemsProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<BadgeCounterViewModel> badgeCounterViewModelProvider) {
        return new SupportModule_ProvideBottomBarViewModelFactory(module, itemsProvider, analyticsHelperProvider, badgeCounterViewModelProvider);
    }

    public static ViewModel proxyProvideBottomBarViewModel(SupportModule instance, List<BottomTabBarItem> items, AnalyticsHelper analyticsHelper, BadgeCounterViewModel badgeCounterViewModel) {
        return (ViewModel) Preconditions.checkNotNull(instance.provideBottomBarViewModel(items, analyticsHelper, badgeCounterViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
