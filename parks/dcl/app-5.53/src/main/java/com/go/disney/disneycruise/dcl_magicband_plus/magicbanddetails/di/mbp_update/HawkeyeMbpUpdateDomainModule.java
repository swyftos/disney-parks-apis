package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.dispatchers.HawkeyeDispatchersModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeCachedMbpFirmwareRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpUpdateDomainModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ'\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/mbp_update/HawkeyeMbpUpdateDomainModule;", "", "<init>", "()V", "provideGetFirmwareImage", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;", "firmwareRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareRepository;", "provideGetFirmwareImage$dcl_magicband_plus_release", "provideHawkeyeFirmwareRepository", "dispatchers", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "fileSystemDatasource", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasource;", "hawkeyeMbpUpdateContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository;", "provideHawkeyeFirmwareRepository$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {HawkeyeUpdateDatasourceModule.class, HawkeyeDispatchersModule.class})
public final class HawkeyeMbpUpdateDomainModule {
    @Provides
    public final GetFirmwareImageUseCase provideGetFirmwareImage$dcl_magicband_plus_release(HawkeyeMbpFirmwareRepository firmwareRepository) {
        Intrinsics.checkNotNullParameter(firmwareRepository, "firmwareRepository");
        return new GetFirmwareImageUseCase(firmwareRepository);
    }

    @Provides
    public final HawkeyeMbpFirmwareRepository provideHawkeyeFirmwareRepository$dcl_magicband_plus_release(MADispatchers dispatchers, HawkeyeMbpFirmwareFileSystemDatasource fileSystemDatasource, HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(fileSystemDatasource, "fileSystemDatasource");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateContentRepository, "hawkeyeMbpUpdateContentRepository");
        return new HawkeyeCachedMbpFirmwareRepository(dispatchers, fileSystemDatasource, hawkeyeMbpUpdateContentRepository);
    }
}
