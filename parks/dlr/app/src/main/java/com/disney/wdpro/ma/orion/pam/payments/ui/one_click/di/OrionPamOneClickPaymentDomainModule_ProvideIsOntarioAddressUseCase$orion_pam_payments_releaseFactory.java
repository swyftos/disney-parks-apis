package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentIsOntarioAddressUseCase;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_pam_payments_releaseFactory implements e<OrionPamPaymentIsOntarioAddressUseCase> {
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule) {
        this.module = orionPamOneClickPaymentDomainModule;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule) {
        return new OrionPamOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule);
    }

    public static OrionPamPaymentIsOntarioAddressUseCase provideIsOntarioAddressUseCase$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule) {
        return (OrionPamPaymentIsOntarioAddressUseCase) i.e(orionPamOneClickPaymentDomainModule.provideIsOntarioAddressUseCase$orion_pam_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentIsOntarioAddressUseCase m157get() {
        return provideIsOntarioAddressUseCase$orion_pam_payments_release(this.module);
    }
}
