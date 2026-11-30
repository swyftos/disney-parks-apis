package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickInlineLoaderViewWrapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_payments_releaseFactory implements e<OrionOneClickInlineLoaderViewWrapper> {
    private final OrionOneClickPaymentViewsModule module;

    private OrionOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_payments_releaseFactory(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule) {
        this.module = orionOneClickPaymentViewsModule;
    }

    public static OrionOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_payments_releaseFactory create(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule) {
        return new OrionOneClickPaymentViewsModule_ProvideInlineLoaderViewWrapper$orion_payments_releaseFactory(orionOneClickPaymentViewsModule);
    }

    public static OrionOneClickInlineLoaderViewWrapper provideInlineLoaderViewWrapper$orion_payments_release(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule) {
        return (OrionOneClickInlineLoaderViewWrapper) i.e(orionOneClickPaymentViewsModule.provideInlineLoaderViewWrapper$orion_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickInlineLoaderViewWrapper m46get() {
        return provideInlineLoaderViewWrapper$orion_payments_release(this.module);
    }
}
