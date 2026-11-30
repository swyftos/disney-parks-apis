package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.features.membership.data.ProfileRoleBenefitsRepository;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProfileRoleBenefitsUseCase_Factory implements dl0.e<ProfileRoleBenefitsUseCase> {
    private final j<ProfileRoleBenefitsRepository> profileRoleBenefitsRepositoryProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private ProfileRoleBenefitsUseCase_Factory(j<ProfileRoleBenefitsRepository> jVar, j<UiConfigUseCase> jVar2) {
        this.profileRoleBenefitsRepositoryProvider = jVar;
        this.uiConfigUseCaseProvider = jVar2;
    }

    public static ProfileRoleBenefitsUseCase_Factory create(j<ProfileRoleBenefitsRepository> jVar, j<UiConfigUseCase> jVar2) {
        return new ProfileRoleBenefitsUseCase_Factory(jVar, jVar2);
    }

    public static ProfileRoleBenefitsUseCase newInstance(ProfileRoleBenefitsRepository profileRoleBenefitsRepository, UiConfigUseCase uiConfigUseCase) {
        return new ProfileRoleBenefitsUseCase(profileRoleBenefitsRepository, uiConfigUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileRoleBenefitsUseCase m118get() {
        return newInstance((ProfileRoleBenefitsRepository) this.profileRoleBenefitsRepositoryProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get());
    }
}
