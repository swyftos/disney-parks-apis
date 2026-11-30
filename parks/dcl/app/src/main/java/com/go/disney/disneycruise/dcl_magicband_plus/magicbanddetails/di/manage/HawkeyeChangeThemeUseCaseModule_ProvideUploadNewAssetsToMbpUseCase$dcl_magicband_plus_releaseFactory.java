package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.manage;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeUploadNewMbpThemeToBandUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeChangeThemeUseCaseModule_ProvideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeUploadNewMbpThemeToBandUseCase> {
    private final Provider<MADispatchers> dispatchersProvider;
    private final Provider<HawkeyeHeadless> headlessApiProvider;
    private final HawkeyeChangeThemeUseCaseModule module;

    private HawkeyeChangeThemeUseCaseModule_ProvideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseFactory(HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, Provider<HawkeyeHeadless> provider, Provider<MADispatchers> provider2) {
        this.module = hawkeyeChangeThemeUseCaseModule;
        this.headlessApiProvider = provider;
        this.dispatchersProvider = provider2;
    }

    @Override // javax.inject.Provider
    public HawkeyeUploadNewMbpThemeToBandUseCase get() {
        return provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_release(this.module, this.headlessApiProvider.get(), this.dispatchersProvider.get());
    }

    public static HawkeyeChangeThemeUseCaseModule_ProvideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseFactory create(HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, Provider<HawkeyeHeadless> provider, Provider<MADispatchers> provider2) {
        return new HawkeyeChangeThemeUseCaseModule_ProvideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_releaseFactory(hawkeyeChangeThemeUseCaseModule, provider, provider2);
    }

    public static HawkeyeUploadNewMbpThemeToBandUseCase provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_release(HawkeyeChangeThemeUseCaseModule hawkeyeChangeThemeUseCaseModule, HawkeyeHeadless hawkeyeHeadless, MADispatchers mADispatchers) {
        return (HawkeyeUploadNewMbpThemeToBandUseCase) Preconditions.checkNotNullFromProvides(hawkeyeChangeThemeUseCaseModule.provideUploadNewAssetsToMbpUseCase$dcl_magicband_plus_release(hawkeyeHeadless, mADispatchers));
    }
}
