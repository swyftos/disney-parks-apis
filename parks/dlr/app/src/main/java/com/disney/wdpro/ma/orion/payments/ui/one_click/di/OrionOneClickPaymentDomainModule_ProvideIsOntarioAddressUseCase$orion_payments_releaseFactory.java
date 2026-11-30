package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentIsOntarioAddressUseCase;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_payments_releaseFactory implements e<OrionPaymentIsOntarioAddressUseCase> {
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule) {
        this.module = orionOneClickPaymentDomainModule;
    }

    public static OrionOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule) {
        return new OrionOneClickPaymentDomainModule_ProvideIsOntarioAddressUseCase$orion_payments_releaseFactory(orionOneClickPaymentDomainModule);
    }

    public static OrionPaymentIsOntarioAddressUseCase provideIsOntarioAddressUseCase$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule) {
        return (OrionPaymentIsOntarioAddressUseCase) i.e(orionOneClickPaymentDomainModule.provideIsOntarioAddressUseCase$orion_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentIsOntarioAddressUseCase m35get() {
        return provideIsOntarioAddressUseCase$orion_payments_release(this.module);
    }
}
