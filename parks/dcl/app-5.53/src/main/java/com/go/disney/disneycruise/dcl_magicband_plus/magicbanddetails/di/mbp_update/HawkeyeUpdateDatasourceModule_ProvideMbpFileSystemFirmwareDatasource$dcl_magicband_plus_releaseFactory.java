package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import android.content.Context;
import com.disney.wdpro.analytics.CrashHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeMbpFirmwareFileSystemDatasource> {
    private final Provider<Context> contextProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final HawkeyeUpdateDatasourceModule module;

    private HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory(HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, Provider<Context> provider, Provider<CrashHelper> provider2) {
        this.module = hawkeyeUpdateDatasourceModule;
        this.contextProvider = provider;
        this.crashHelperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeMbpFirmwareFileSystemDatasource m1002get() {
        return provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(this.module, (Context) this.contextProvider.get(), (CrashHelper) this.crashHelperProvider.get());
    }

    public static HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory create(HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, Provider<Context> provider, Provider<CrashHelper> provider2) {
        return new HawkeyeUpdateDatasourceModule_ProvideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_releaseFactory(hawkeyeUpdateDatasourceModule, provider, provider2);
    }

    public static HawkeyeMbpFirmwareFileSystemDatasource provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(HawkeyeUpdateDatasourceModule hawkeyeUpdateDatasourceModule, Context context, CrashHelper crashHelper) {
        return (HawkeyeMbpFirmwareFileSystemDatasource) Preconditions.checkNotNullFromProvides(hawkeyeUpdateDatasourceModule.provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(context, crashHelper));
    }
}
