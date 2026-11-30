package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepository;
import com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideBasketRepository$orion_payments_releaseFactory implements e<OrionBasketRepository> {
    private final OrionOneClickPaymentDomainModule module;
    private final j<OrionBasketRepositoryImpl> orionBasketRepositoryImplProvider;

    private OrionOneClickPaymentDomainModule_ProvideBasketRepository$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionBasketRepositoryImpl> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.orionBasketRepositoryImplProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideBasketRepository$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionBasketRepositoryImpl> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideBasketRepository$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static OrionBasketRepository provideBasketRepository$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, OrionBasketRepositoryImpl orionBasketRepositoryImpl) {
        return (OrionBasketRepository) i.e(orionOneClickPaymentDomainModule.provideBasketRepository$orion_payments_release(orionBasketRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBasketRepository m27get() {
        return provideBasketRepository$orion_payments_release(this.module, (OrionBasketRepositoryImpl) this.orionBasketRepositoryImplProvider.get());
    }
}
