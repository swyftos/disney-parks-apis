package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_payments_releaseFactory implements e<SupportedCardListAdapter> {
    private final OrionOneClickPaymentViewsModule module;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_payments_releaseFactory(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar) {
        this.module = orionOneClickPaymentViewsModule;
        this.rendererFactoryProvider = jVar;
    }

    public static OrionOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_payments_releaseFactory create(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar) {
        return new OrionOneClickPaymentViewsModule_ProvideSupportedCardListAdapter$orion_payments_releaseFactory(orionOneClickPaymentViewsModule, jVar);
    }

    public static SupportedCardListAdapter provideSupportedCardListAdapter$orion_payments_release(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return (SupportedCardListAdapter) i.e(orionOneClickPaymentViewsModule.provideSupportedCardListAdapter$orion_payments_release(mAAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SupportedCardListAdapter m48get() {
        return provideSupportedCardListAdapter$orion_payments_release(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
