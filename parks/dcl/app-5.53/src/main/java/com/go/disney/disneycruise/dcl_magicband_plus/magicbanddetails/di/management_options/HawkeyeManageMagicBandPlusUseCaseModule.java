package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMagicBandPlusDetailsUseCaseImpl;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeManageMagicBandPlusUseCaseModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bJ\r\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/management_options/HawkeyeManageMagicBandPlusUseCaseModule;", "", "<init>", "()V", "provideMagicBandPlusDetailsUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCase;", "provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release", "provideGetMbpWithBondedDevicesUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMbpWithBondedDevicesUseCase;", "headlessApi", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release", "provideThrottledExecutor", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/commons/HawkeyeThrottledExecutor;", "provideThrottledExecutor$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {MADrawableSpecModule.class})
public final class HawkeyeManageMagicBandPlusUseCaseModule {
    @Provides
    public final HawkeyeGetMagicBandPlusDetailsUseCase provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release() {
        return new HawkeyeGetMagicBandPlusDetailsUseCaseImpl();
    }

    @Provides
    public final HawkeyeGetMbpWithBondedDevicesUseCase provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(HawkeyeHeadless headlessApi) {
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        return new HawkeyeGetMbpWithBondedDevicesUseCaseImpl(headlessApi);
    }

    @Provides
    public final HawkeyeThrottledExecutor provideThrottledExecutor$dcl_magicband_plus_release() {
        return new HawkeyeThrottledExecutor(2000L);
    }
}
