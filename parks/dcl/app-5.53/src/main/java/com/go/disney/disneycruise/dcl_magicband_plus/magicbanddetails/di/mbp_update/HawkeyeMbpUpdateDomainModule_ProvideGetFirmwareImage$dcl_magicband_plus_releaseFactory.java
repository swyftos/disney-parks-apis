package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory implements Factory<GetFirmwareImageUseCase> {
    private final Provider<HawkeyeMbpFirmwareRepository> firmwareRepositoryProvider;
    private final HawkeyeMbpUpdateDomainModule module;

    private HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, Provider<HawkeyeMbpFirmwareRepository> provider) {
        this.module = hawkeyeMbpUpdateDomainModule;
        this.firmwareRepositoryProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetFirmwareImageUseCase m1000get() {
        return provideGetFirmwareImage$dcl_magicband_plus_release(this.module, (HawkeyeMbpFirmwareRepository) this.firmwareRepositoryProvider.get());
    }

    public static HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory create(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, Provider<HawkeyeMbpFirmwareRepository> provider) {
        return new HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory(hawkeyeMbpUpdateDomainModule, provider);
    }

    public static GetFirmwareImageUseCase provideGetFirmwareImage$dcl_magicband_plus_release(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeMbpFirmwareRepository hawkeyeMbpFirmwareRepository) {
        return (GetFirmwareImageUseCase) Preconditions.checkNotNullFromProvides(hawkeyeMbpUpdateDomainModule.provideGetFirmwareImage$dcl_magicband_plus_release(hawkeyeMbpFirmwareRepository));
    }
}
