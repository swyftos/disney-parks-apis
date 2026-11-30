package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickInlineLoaderViewWrapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_pam_payments_releaseFactory implements e<OrionPamOneClickInlineLoaderViewWrapper> {
    private final OrionPamOneClickPaymentViewsModule module;

    private OrionPamOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule) {
        this.module = orionPamOneClickPaymentViewsModule;
    }

    public static OrionPamOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule) {
        return new OrionPamOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_pam_payments_releaseFactory(orionPamOneClickPaymentViewsModule);
    }

    public static OrionPamOneClickInlineLoaderViewWrapper provideInlineLoaderViewWrapper$orion_pam_payments_release(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule) {
        return (OrionPamOneClickInlineLoaderViewWrapper) i.e(orionPamOneClickPaymentViewsModule.provideInlineLoaderViewWrapper$orion_pam_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickInlineLoaderViewWrapper m168get() {
        return provideInlineLoaderViewWrapper$orion_pam_payments_release(this.module);
    }
}
