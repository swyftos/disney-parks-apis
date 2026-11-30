package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.settings_modal;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCaseImpl;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhysicalDeviceUseCaseModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/settings_modal/PhysicalDeviceUseCaseModule;", "", "<init>", "()V", "provideHawkeyeGetMbpPhysicalDeviceUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCase;", "headlessApi", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module(includes = {HawkeyeHeadlessModule.class})
public final class PhysicalDeviceUseCaseModule {
    @Provides
    public final HawkeyeGetMbpPhysicalDeviceUseCase provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(HawkeyeHeadless headlessApi) {
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        return new HawkeyeGetMbpPhysicalDeviceUseCaseImpl(headlessApi);
    }
}
