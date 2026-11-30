package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_pam_payments_releaseFactory implements e<OrionIndividualBookingRepository> {
    private final j<OrionIndividualBookingRepositoryImpl> individualBookingRepositoryProvider;
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionIndividualBookingRepositoryImpl> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.individualBookingRepositoryProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionIndividualBookingRepositoryImpl> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static OrionIndividualBookingRepository provideIndividualBookingRepository$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, OrionIndividualBookingRepositoryImpl orionIndividualBookingRepositoryImpl) {
        return (OrionIndividualBookingRepository) i.e(orionPamOneClickPaymentDomainModule.provideIndividualBookingRepository$orion_pam_payments_release(orionIndividualBookingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualBookingRepository m156get() {
        return provideIndividualBookingRepository$orion_pam_payments_release(this.module, (OrionIndividualBookingRepositoryImpl) this.individualBookingRepositoryProvider.get());
    }
}
