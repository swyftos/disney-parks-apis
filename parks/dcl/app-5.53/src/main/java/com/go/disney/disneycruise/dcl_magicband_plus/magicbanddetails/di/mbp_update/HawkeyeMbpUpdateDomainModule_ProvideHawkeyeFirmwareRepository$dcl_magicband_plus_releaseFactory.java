package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeMbpFirmwareRepository> {
    private final Provider<MADispatchers> dispatchersProvider;
    private final Provider<HawkeyeMbpFirmwareFileSystemDatasource> fileSystemDatasourceProvider;
    private final Provider<HawkeyeMbpUpdateContentRepository> hawkeyeMbpUpdateContentRepositoryProvider;
    private final HawkeyeMbpUpdateDomainModule module;

    private HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, Provider<MADispatchers> provider, Provider<HawkeyeMbpFirmwareFileSystemDatasource> provider2, Provider<HawkeyeMbpUpdateContentRepository> provider3) {
        this.module = hawkeyeMbpUpdateDomainModule;
        this.dispatchersProvider = provider;
        this.fileSystemDatasourceProvider = provider2;
        this.hawkeyeMbpUpdateContentRepositoryProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeMbpFirmwareRepository m1001get() {
        return provideHawkeyeFirmwareRepository$dcl_magicband_plus_release(this.module, (MADispatchers) this.dispatchersProvider.get(), (HawkeyeMbpFirmwareFileSystemDatasource) this.fileSystemDatasourceProvider.get(), (HawkeyeMbpUpdateContentRepository) this.hawkeyeMbpUpdateContentRepositoryProvider.get());
    }

    public static HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory create(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, Provider<MADispatchers> provider, Provider<HawkeyeMbpFirmwareFileSystemDatasource> provider2, Provider<HawkeyeMbpUpdateContentRepository> provider3) {
        return new HawkeyeMbpUpdateDomainModule_ProvideHawkeyeFirmwareRepository$dcl_magicband_plus_releaseFactory(hawkeyeMbpUpdateDomainModule, provider, provider2, provider3);
    }

    public static HawkeyeMbpFirmwareRepository provideHawkeyeFirmwareRepository$dcl_magicband_plus_release(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, MADispatchers mADispatchers, HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource, HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository) {
        return (HawkeyeMbpFirmwareRepository) Preconditions.checkNotNullFromProvides(hawkeyeMbpUpdateDomainModule.provideHawkeyeFirmwareRepository$dcl_magicband_plus_release(mADispatchers, hawkeyeMbpFirmwareFileSystemDatasource, hawkeyeMbpUpdateContentRepository));
    }
}
