package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory implements Factory<TabConfigurationStrategy> {
    private final ManageSelectorPagerModule module;

    private ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory(ManageSelectorPagerModule manageSelectorPagerModule) {
        this.module = manageSelectorPagerModule;
    }

    @Override // javax.inject.Provider
    public TabConfigurationStrategy get() {
        return provideHawkeyeGuestTabConfigurationStrategy(this.module);
    }

    public static ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory create(ManageSelectorPagerModule manageSelectorPagerModule) {
        return new ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory(manageSelectorPagerModule);
    }

    public static TabConfigurationStrategy provideHawkeyeGuestTabConfigurationStrategy(ManageSelectorPagerModule manageSelectorPagerModule) {
        return (TabConfigurationStrategy) Preconditions.checkNotNullFromProvides(manageSelectorPagerModule.provideHawkeyeGuestTabConfigurationStrategy());
    }
}
