package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_payments_releaseFactory implements e<OrionGeniePlusV2BookingRepository> {
    private final j<OrionGeniePlusV2BookingRepositoryImpl> geniePlusBookingRepositoryImplProvider;
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionGeniePlusV2BookingRepositoryImpl> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.geniePlusBookingRepositoryImplProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionGeniePlusV2BookingRepositoryImpl> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideGeniePlusV2CreateBookingRepository$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static OrionGeniePlusV2BookingRepository provideGeniePlusV2CreateBookingRepository$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, OrionGeniePlusV2BookingRepositoryImpl orionGeniePlusV2BookingRepositoryImpl) {
        return (OrionGeniePlusV2BookingRepository) i.e(orionOneClickPaymentDomainModule.provideGeniePlusV2CreateBookingRepository$orion_payments_release(orionGeniePlusV2BookingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2BookingRepository m29get() {
        return provideGeniePlusV2CreateBookingRepository$orion_payments_release(this.module, (OrionGeniePlusV2BookingRepositoryImpl) this.geniePlusBookingRepositoryImplProvider.get());
    }
}
