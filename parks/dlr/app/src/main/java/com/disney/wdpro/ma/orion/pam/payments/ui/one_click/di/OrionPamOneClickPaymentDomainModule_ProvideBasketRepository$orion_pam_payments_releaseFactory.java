package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepository;
import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideBasketRepository$orion_pam_payments_releaseFactory implements e<OrionBasketRepository> {
    private final OrionPamOneClickPaymentDomainModule module;
    private final j<OrionBasketRepositoryImpl> orionBasketRepositoryImplProvider;

    private OrionPamOneClickPaymentDomainModule_ProvideBasketRepository$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionBasketRepositoryImpl> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.orionBasketRepositoryImplProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideBasketRepository$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionBasketRepositoryImpl> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideBasketRepository$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static OrionBasketRepository provideBasketRepository$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, OrionBasketRepositoryImpl orionBasketRepositoryImpl) {
        return (OrionBasketRepository) i.e(orionPamOneClickPaymentDomainModule.provideBasketRepository$orion_pam_payments_release(orionBasketRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBasketRepository m149get() {
        return provideBasketRepository$orion_pam_payments_release(this.module, (OrionBasketRepositoryImpl) this.orionBasketRepositoryImplProvider.get());
    }
}
