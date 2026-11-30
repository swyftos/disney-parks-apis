package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_payments_releaseFactory implements e<OrionOneClickPaymentScreenContent> {
    private final j<OrionOneClickCheckoutContentRepository> contentRepositoryProvider;
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionOneClickCheckoutContentRepository> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.contentRepositoryProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionOneClickCheckoutContentRepository> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickPaymentScreenContent m36get() {
        return this.module.provideOneClickScreenContent$orion_payments_release((OrionOneClickCheckoutContentRepository) this.contentRepositoryProvider.get());
    }
}
