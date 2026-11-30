package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.OrionPamOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.adapter.OrionPamOneClickTermsAndConditionsAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_pam_payments_releaseFactory implements e<OrionPamOneClickLegalTermsViewWrapper> {
    private final OrionPamOneClickPaymentViewsModule module;
    private final j<OrionPamOneClickTermsAndConditionsAdapter> termsAndConditionsAdapterProvider;

    private OrionPamOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<OrionPamOneClickTermsAndConditionsAdapter> jVar) {
        this.module = orionPamOneClickPaymentViewsModule;
        this.termsAndConditionsAdapterProvider = jVar;
    }

    public static OrionPamOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<OrionPamOneClickTermsAndConditionsAdapter> jVar) {
        return new OrionPamOneClickPaymentViewsModule_ProvideLegalTermsViewWrapper$orion_pam_payments_releaseFactory(orionPamOneClickPaymentViewsModule, jVar);
    }

    public static OrionPamOneClickLegalTermsViewWrapper provideLegalTermsViewWrapper$orion_pam_payments_release(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, OrionPamOneClickTermsAndConditionsAdapter orionPamOneClickTermsAndConditionsAdapter) {
        return (OrionPamOneClickLegalTermsViewWrapper) i.e(orionPamOneClickPaymentViewsModule.provideLegalTermsViewWrapper$orion_pam_payments_release(orionPamOneClickTermsAndConditionsAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickLegalTermsViewWrapper m169get() {
        return provideLegalTermsViewWrapper$orion_pam_payments_release(this.module, (OrionPamOneClickTermsAndConditionsAdapter) this.termsAndConditionsAdapterProvider.get());
    }
}
