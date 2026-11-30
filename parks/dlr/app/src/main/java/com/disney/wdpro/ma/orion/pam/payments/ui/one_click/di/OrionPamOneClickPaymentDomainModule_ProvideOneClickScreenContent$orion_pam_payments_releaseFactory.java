package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_pam_payments_releaseFactory implements e<OrionPamOneClickPaymentScreenContent> {
    private final j<OrionPamOneClickCheckoutContentRepository> contentRepositoryProvider;
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionPamOneClickCheckoutContentRepository> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.contentRepositoryProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionPamOneClickCheckoutContentRepository> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideOneClickScreenContent$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickPaymentScreenContent m158get() {
        return this.module.provideOneClickScreenContent$orion_pam_payments_release((OrionPamOneClickCheckoutContentRepository) this.contentRepositoryProvider.get());
    }
}
