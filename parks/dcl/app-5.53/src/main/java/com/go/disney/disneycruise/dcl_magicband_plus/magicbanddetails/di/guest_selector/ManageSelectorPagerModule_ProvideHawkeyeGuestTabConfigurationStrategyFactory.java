package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory implements Factory<TabConfigurationStrategy> {
    private final ManageSelectorPagerModule module;

    private ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory(ManageSelectorPagerModule manageSelectorPagerModule) {
        this.module = manageSelectorPagerModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TabConfigurationStrategy m972get() {
        return provideHawkeyeGuestTabConfigurationStrategy(this.module);
    }

    public static ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory create(ManageSelectorPagerModule manageSelectorPagerModule) {
        return new ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory(manageSelectorPagerModule);
    }

    public static TabConfigurationStrategy provideHawkeyeGuestTabConfigurationStrategy(ManageSelectorPagerModule manageSelectorPagerModule) {
        return (TabConfigurationStrategy) Preconditions.checkNotNullFromProvides(manageSelectorPagerModule.provideHawkeyeGuestTabConfigurationStrategy());
    }
}
