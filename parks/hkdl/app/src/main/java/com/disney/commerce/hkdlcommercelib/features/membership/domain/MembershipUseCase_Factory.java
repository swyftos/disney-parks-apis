package com.disney.commerce.hkdlcommercelib.features.membership.domain;

import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.commerce.hkdlcommercelib.features.membership.data.ProfileRoleBenefitsRepository;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class MembershipUseCase_Factory implements e<MembershipUseCase> {
    private final j<DiscountUseCase> discountUseCaseProvider;
    private final j<ProfileRoleBenefitsRepository> profileRoleBenefitsRepositoryProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private MembershipUseCase_Factory(j<ProfileRoleBenefitsRepository> jVar, j<UiConfigUseCase> jVar2, j<TranslationUseCase> jVar3, j<DiscountUseCase> jVar4) {
        this.profileRoleBenefitsRepositoryProvider = jVar;
        this.uiConfigUseCaseProvider = jVar2;
        this.translationUseCaseProvider = jVar3;
        this.discountUseCaseProvider = jVar4;
    }

    public static MembershipUseCase_Factory create(j<ProfileRoleBenefitsRepository> jVar, j<UiConfigUseCase> jVar2, j<TranslationUseCase> jVar3, j<DiscountUseCase> jVar4) {
        return new MembershipUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MembershipUseCase newInstance(ProfileRoleBenefitsRepository profileRoleBenefitsRepository, UiConfigUseCase uiConfigUseCase, TranslationUseCase translationUseCase, DiscountUseCase discountUseCase) {
        return new MembershipUseCase(profileRoleBenefitsRepository, uiConfigUseCase, translationUseCase, discountUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MembershipUseCase m174get() {
        return newInstance((ProfileRoleBenefitsRepository) this.profileRoleBenefitsRepositoryProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get(), (DiscountUseCase) this.discountUseCaseProvider.get());
    }
}
