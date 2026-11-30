package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeManageMagicBandPlusUseCaseModule_ProvideThrottledExecutor$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeThrottledExecutor> {
    private final HawkeyeManageMagicBandPlusUseCaseModule module;

    private HawkeyeManageMagicBandPlusUseCaseModule_ProvideThrottledExecutor$dcl_magicband_plus_releaseFactory(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        this.module = hawkeyeManageMagicBandPlusUseCaseModule;
    }

    @Override // javax.inject.Provider
    public HawkeyeThrottledExecutor get() {
        return provideThrottledExecutor$dcl_magicband_plus_release(this.module);
    }

    public static HawkeyeManageMagicBandPlusUseCaseModule_ProvideThrottledExecutor$dcl_magicband_plus_releaseFactory create(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        return new HawkeyeManageMagicBandPlusUseCaseModule_ProvideThrottledExecutor$dcl_magicband_plus_releaseFactory(hawkeyeManageMagicBandPlusUseCaseModule);
    }

    public static HawkeyeThrottledExecutor provideThrottledExecutor$dcl_magicband_plus_release(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        return (HawkeyeThrottledExecutor) Preconditions.checkNotNullFromProvides(hawkeyeManageMagicBandPlusUseCaseModule.provideThrottledExecutor$dcl_magicband_plus_release());
    }
}
