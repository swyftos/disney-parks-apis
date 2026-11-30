package com.disney.wdpro.support;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SupportModule_ProvideBottomBarViewModelFactory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<BadgeCounterViewModel> badgeCounterViewModelProvider;
    private final SupportModule module;

    public SupportModule_ProvideBottomBarViewModelFactory(SupportModule supportModule, Provider<AnalyticsHelper> provider, Provider<ACPUtils> provider2, Provider<BadgeCounterViewModel> provider3) {
        this.module = supportModule;
        this.analyticsHelperProvider = provider;
        this.acpUtilsProvider = provider2;
        this.badgeCounterViewModelProvider = provider3;
    }

    public static SupportModule_ProvideBottomBarViewModelFactory create(SupportModule supportModule, Provider<AnalyticsHelper> provider, Provider<ACPUtils> provider2, Provider<BadgeCounterViewModel> provider3) {
        return new SupportModule_ProvideBottomBarViewModelFactory(supportModule, provider, provider2, provider3);
    }

    public static ViewModel provideInstance(SupportModule supportModule, Provider<AnalyticsHelper> provider, Provider<ACPUtils> provider2, Provider<BadgeCounterViewModel> provider3) {
        return proxyProvideBottomBarViewModel(supportModule, provider.get(), provider2.get(), provider3.get());
    }

    public static ViewModel proxyProvideBottomBarViewModel(SupportModule supportModule, AnalyticsHelper analyticsHelper, ACPUtils aCPUtils, BadgeCounterViewModel badgeCounterViewModel) {
        return (ViewModel) Preconditions.checkNotNull(supportModule.provideBottomBarViewModel(analyticsHelper, aCPUtils, badgeCounterViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.analyticsHelperProvider, this.acpUtilsProvider, this.badgeCounterViewModelProvider);
    }
}
