package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_pam_payments_releaseFactory implements e<SupportedCardListAdapter> {
    private final OrionPamOneClickPaymentViewsModule module;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionPamOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar) {
        this.module = orionPamOneClickPaymentViewsModule;
        this.rendererFactoryProvider = jVar;
    }

    public static OrionPamOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar) {
        return new OrionPamOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_pam_payments_releaseFactory(orionPamOneClickPaymentViewsModule, jVar);
    }

    public static SupportedCardListAdapter provideSupportedCardListAdapter$orion_pam_payments_release(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return (SupportedCardListAdapter) i.e(orionPamOneClickPaymentViewsModule.provideSupportedCardListAdapter$orion_pam_payments_release(mAAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SupportedCardListAdapter m170get() {
        return provideSupportedCardListAdapter$orion_pam_payments_release(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
