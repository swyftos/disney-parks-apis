package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.GetFirmwareImageUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory implements Factory<GetFirmwareImageUseCase> {
    private final Provider<HawkeyeMbpFirmwareRepository> firmwareRepositoryProvider;
    private final HawkeyeMbpUpdateDomainModule module;

    private HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, Provider<HawkeyeMbpFirmwareRepository> provider) {
        this.module = hawkeyeMbpUpdateDomainModule;
        this.firmwareRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public GetFirmwareImageUseCase get() {
        return provideGetFirmwareImage$dcl_magicband_plus_release(this.module, this.firmwareRepositoryProvider.get());
    }

    public static HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory create(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, Provider<HawkeyeMbpFirmwareRepository> provider) {
        return new HawkeyeMbpUpdateDomainModule_ProvideGetFirmwareImage$dcl_magicband_plus_releaseFactory(hawkeyeMbpUpdateDomainModule, provider);
    }

    public static GetFirmwareImageUseCase provideGetFirmwareImage$dcl_magicband_plus_release(HawkeyeMbpUpdateDomainModule hawkeyeMbpUpdateDomainModule, HawkeyeMbpFirmwareRepository hawkeyeMbpFirmwareRepository) {
        return (GetFirmwareImageUseCase) Preconditions.checkNotNullFromProvides(hawkeyeMbpUpdateDomainModule.provideGetFirmwareImage$dcl_magicband_plus_release(hawkeyeMbpFirmwareRepository));
    }
}
