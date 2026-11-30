package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_pam_payments_releaseFactory implements e<OrionGetGuestPhoneNumberUseCase> {
    private final j<List<com.disney.wdpro.support.international_phone_numbers.e>> countryListProvider;
    private final OrionPamOneClickPaymentDomainModule module;
    private final j<ProfileManager> profileManagerProvider;

    private OrionPamOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<ProfileManager> jVar, j<List<com.disney.wdpro.support.international_phone_numbers.e>> jVar2) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.profileManagerProvider = jVar;
        this.countryListProvider = jVar2;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<ProfileManager> jVar, j<List<com.disney.wdpro.support.international_phone_numbers.e>> jVar2) {
        return new OrionPamOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar, jVar2);
    }

    public static OrionGetGuestPhoneNumberUseCase provideGetGuestPhoneUseCase$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, ProfileManager profileManager, List<com.disney.wdpro.support.international_phone_numbers.e> list) {
        return (OrionGetGuestPhoneNumberUseCase) i.e(orionPamOneClickPaymentDomainModule.provideGetGuestPhoneUseCase$orion_pam_payments_release(profileManager, list));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestPhoneNumberUseCase m154get() {
        return provideGetGuestPhoneUseCase$orion_pam_payments_release(this.module, (ProfileManager) this.profileManagerProvider.get(), (List) this.countryListProvider.get());
    }
}
