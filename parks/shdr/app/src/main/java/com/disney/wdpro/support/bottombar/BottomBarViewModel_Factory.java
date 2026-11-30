package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BottomBarViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<BadgeCounterViewModel> badgeCounterViewModelProvider;

    public BottomBarViewModel_Factory(Provider<AnalyticsHelper> provider, Provider<ACPUtils> provider2, Provider<BadgeCounterViewModel> provider3) {
        this.analyticsHelperProvider = provider;
        this.acpUtilsProvider = provider2;
        this.badgeCounterViewModelProvider = provider3;
    }

    public static BottomBarViewModel_Factory create(Provider<AnalyticsHelper> provider, Provider<ACPUtils> provider2, Provider<BadgeCounterViewModel> provider3) {
        return new BottomBarViewModel_Factory(provider, provider2, provider3);
    }

    public static BottomBarViewModel newBottomBarViewModel(AnalyticsHelper analyticsHelper, ACPUtils aCPUtils, BadgeCounterViewModel badgeCounterViewModel) {
        return new BottomBarViewModel(analyticsHelper, aCPUtils, badgeCounterViewModel);
    }

    public static BottomBarViewModel provideInstance(Provider<AnalyticsHelper> provider, Provider<ACPUtils> provider2, Provider<BadgeCounterViewModel> provider3) {
        return new BottomBarViewModel(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public BottomBarViewModel get() {
        return provideInstance(this.analyticsHelperProvider, this.acpUtilsProvider, this.badgeCounterViewModelProvider);
    }
}
