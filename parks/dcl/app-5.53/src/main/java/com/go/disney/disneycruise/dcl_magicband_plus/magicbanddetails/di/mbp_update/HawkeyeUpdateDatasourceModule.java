package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import android.content.Context;
import com.disney.wdpro.analytics.CrashHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasourceImpl;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeUpdateDatasourceModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/mbp_update/HawkeyeUpdateDatasourceModule;", "", "<init>", "()V", "provideMbpFileSystemFirmwareDatasource", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasource;", "context", "Landroid/content/Context;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class HawkeyeUpdateDatasourceModule {
    @Provides
    public final HawkeyeMbpFirmwareFileSystemDatasource provideMbpFileSystemFirmwareDatasource$dcl_magicband_plus_release(Context context, CrashHelper crashHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new HawkeyeMbpFirmwareFileSystemDatasourceImpl(context, crashHelper);
    }
}
