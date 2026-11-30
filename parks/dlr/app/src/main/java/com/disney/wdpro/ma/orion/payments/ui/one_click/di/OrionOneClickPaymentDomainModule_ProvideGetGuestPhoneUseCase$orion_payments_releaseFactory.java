package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_payments_releaseFactory implements e<OrionGetGuestPhoneNumberUseCase> {
    private final j<List<com.disney.wdpro.support.international_phone_numbers.e>> countryListProvider;
    private final OrionOneClickPaymentDomainModule module;
    private final j<ProfileManager> profileManagerProvider;

    private OrionOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<ProfileManager> jVar, j<List<com.disney.wdpro.support.international_phone_numbers.e>> jVar2) {
        this.module = orionOneClickPaymentDomainModule;
        this.profileManagerProvider = jVar;
        this.countryListProvider = jVar2;
    }

    public static OrionOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<ProfileManager> jVar, j<List<com.disney.wdpro.support.international_phone_numbers.e>> jVar2) {
        return new OrionOneClickPaymentDomainModule_ProvideGetGuestPhoneUseCase$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar, jVar2);
    }

    public static OrionGetGuestPhoneNumberUseCase provideGetGuestPhoneUseCase$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, ProfileManager profileManager, List<com.disney.wdpro.support.international_phone_numbers.e> list) {
        return (OrionGetGuestPhoneNumberUseCase) i.e(orionOneClickPaymentDomainModule.provideGetGuestPhoneUseCase$orion_payments_release(profileManager, list));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestPhoneNumberUseCase m32get() {
        return provideGetGuestPhoneUseCase$orion_payments_release(this.module, (ProfileManager) this.profileManagerProvider.get(), (List) this.countryListProvider.get());
    }
}
