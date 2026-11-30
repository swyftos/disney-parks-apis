package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_payments_releaseFactory implements e<OrionIndividualBookingRepository> {
    private final j<OrionIndividualBookingRepositoryImpl> individualBookingRepositoryProvider;
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionIndividualBookingRepositoryImpl> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.individualBookingRepositoryProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionIndividualBookingRepositoryImpl> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideIndividualBookingRepository$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static OrionIndividualBookingRepository provideIndividualBookingRepository$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, OrionIndividualBookingRepositoryImpl orionIndividualBookingRepositoryImpl) {
        return (OrionIndividualBookingRepository) i.e(orionOneClickPaymentDomainModule.provideIndividualBookingRepository$orion_payments_release(orionIndividualBookingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualBookingRepository m34get() {
        return provideIndividualBookingRepository$orion_payments_release(this.module, (OrionIndividualBookingRepositoryImpl) this.individualBookingRepositoryProvider.get());
    }
}
