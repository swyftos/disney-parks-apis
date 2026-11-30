package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeMBPlusUpdateModule_ProvideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus>> {
    private final HawkeyeMBPlusUpdateModule module;

    private HawkeyeMBPlusUpdateModule_ProvideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseFactory(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule) {
        this.module = hawkeyeMBPlusUpdateModule;
    }

    @Override // javax.inject.Provider
    public HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> get() {
        return provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_release(this.module);
    }

    public static HawkeyeMBPlusUpdateModule_ProvideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseFactory create(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule) {
        return new HawkeyeMBPlusUpdateModule_ProvideMagicBandPlusConfigurationRepository$dcl_magicband_plus_releaseFactory(hawkeyeMBPlusUpdateModule);
    }

    public static HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_release(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule) {
        return (HawkeyeContentRepository) Preconditions.checkNotNullFromProvides(hawkeyeMBPlusUpdateModule.provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_release());
    }
}
