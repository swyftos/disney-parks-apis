package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_pam_payments_releaseFactory implements e<OrionGeniePlusV2BookingRepository> {
    private final j<OrionGeniePlusV2BookingRepositoryImpl> geniePlusBookingRepositoryImplProvider;
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionGeniePlusV2BookingRepositoryImpl> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.geniePlusBookingRepositoryImplProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionGeniePlusV2BookingRepositoryImpl> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static OrionGeniePlusV2BookingRepository provideGeniePlusV2CreateBookingRepository$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, OrionGeniePlusV2BookingRepositoryImpl orionGeniePlusV2BookingRepositoryImpl) {
        return (OrionGeniePlusV2BookingRepository) i.e(orionPamOneClickPaymentDomainModule.provideGeniePlusV2CreateBookingRepository$orion_pam_payments_release(orionGeniePlusV2BookingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2BookingRepository m151get() {
        return provideGeniePlusV2CreateBookingRepository$orion_pam_payments_release(this.module, (OrionGeniePlusV2BookingRepositoryImpl) this.geniePlusBookingRepositoryImplProvider.get());
    }
}
