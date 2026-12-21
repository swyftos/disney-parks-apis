package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.manage;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeChangeThemeUseCaseModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/manage/HawkeyeChangeThemeUseCaseModule;", "", "<init>", "()V", "provideUploadNewAssetsToMbpUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeUploadNewMbpThemeToBandUseCase;", "headlessApi", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "dispatchers", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {HawkeyeAssetsModule.class})
public final class HawkeyeChangeThemeUseCaseModule {
    @Provides
    public final HawkeyeUploadNewMbpThemeToBandUseCase provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_release(HawkeyeHeadless headlessApi, MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new HawkeyeUploadNewMbpThemeToBandUseCase(dispatchers, headlessApi);
    }
}
