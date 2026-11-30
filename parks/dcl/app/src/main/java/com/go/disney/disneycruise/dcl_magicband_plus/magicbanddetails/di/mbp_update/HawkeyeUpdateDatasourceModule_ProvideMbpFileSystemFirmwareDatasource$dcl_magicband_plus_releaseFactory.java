package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import android.content.Context;
import com.disney.wdpro.analytics.CrashHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeMbpFirmwareFileSystemDatasource> {
    private final Provider<Context> contextProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final HawkeyeUpdateDatasourceModule module;

    private HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory(HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, Provider<Context> provider, Provider<CrashHelper> provider2) {
        this.module = hawkeyeUpdateDatasourceModule;
        this.contextProvider = provider;
        this.crashHelperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public HawkeyeMbpFirmwareFileSystemDatasource get() {
        return provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(this.module, this.contextProvider.get(), this.crashHelperProvider.get());
    }

    public static HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory create(HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, Provider<Context> provider, Provider<CrashHelper> provider2) {
        return new HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory(hawkeyeUpdateDatasourceModule, provider, provider2);
    }

    public static HawkeyeMbpFirmwareFileSystemDatasource provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, Context context, CrashHelper crashHelper) {
        return (HawkeyeMbpFirmwareFileSystemDatasource) Preconditions.checkNotNullFromProvides(hawkeyeUpdateDatasourceModule.provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(context, crashHelper));
    }
}
