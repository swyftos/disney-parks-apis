package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment;

import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentMethodRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionAddPaymentViewModel_Factory implements e<OrionAddPaymentViewModel> {
    private final j<OrionPamPaymentMethodRepository> orionPaymentRepoProvider;
    private final j<OrionPamAddPaymentContentRepository> paymentContentRepoProvider;

    private OrionAddPaymentViewModel_Factory(j<OrionPamPaymentMethodRepository> jVar, j<OrionPamAddPaymentContentRepository> jVar2) {
        this.orionPaymentRepoProvider = jVar;
        this.paymentContentRepoProvider = jVar2;
    }

    public static OrionAddPaymentViewModel_Factory create(j<OrionPamPaymentMethodRepository> jVar, j<OrionPamAddPaymentContentRepository> jVar2) {
        return new OrionAddPaymentViewModel_Factory(jVar, jVar2);
    }

    public static OrionAddPaymentViewModel newInstance(OrionPamPaymentMethodRepository orionPamPaymentMethodRepository, OrionPamAddPaymentContentRepository orionPamAddPaymentContentRepository) {
        return new OrionAddPaymentViewModel(orionPamPaymentMethodRepository, orionPamAddPaymentContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionAddPaymentViewModel m147get() {
        return newInstance((OrionPamPaymentMethodRepository) this.orionPaymentRepoProvider.get(), (OrionPamAddPaymentContentRepository) this.paymentContentRepoProvider.get());
    }
}
