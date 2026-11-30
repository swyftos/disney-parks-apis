package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.OrionOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.adapter.OrionOneClickTermsAndConditionsAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_payments_releaseFactory implements e<OrionOneClickLegalTermsViewWrapper> {
    private final OrionOneClickPaymentViewsModule module;
    private final j<OrionOneClickTermsAndConditionsAdapter> termsAndConditionsAdapterProvider;

    private OrionOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_payments_releaseFactory(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<OrionOneClickTermsAndConditionsAdapter> jVar) {
        this.module = orionOneClickPaymentViewsModule;
        this.termsAndConditionsAdapterProvider = jVar;
    }

    public static OrionOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_payments_releaseFactory create(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<OrionOneClickTermsAndConditionsAdapter> jVar) {
        return new OrionOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_payments_releaseFactory(orionOneClickPaymentViewsModule, jVar);
    }

    public static OrionOneClickLegalTermsViewWrapper provideLegalTermsViewWrapper$orion_payments_release(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, OrionOneClickTermsAndConditionsAdapter orionOneClickTermsAndConditionsAdapter) {
        return (OrionOneClickLegalTermsViewWrapper) i.e(orionOneClickPaymentViewsModule.provideLegalTermsViewWrapper$orion_payments_release(orionOneClickTermsAndConditionsAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickLegalTermsViewWrapper m47get() {
        return provideLegalTermsViewWrapper$orion_payments_release(this.module, (OrionOneClickTermsAndConditionsAdapter) this.termsAndConditionsAdapterProvider.get());
    }
}
