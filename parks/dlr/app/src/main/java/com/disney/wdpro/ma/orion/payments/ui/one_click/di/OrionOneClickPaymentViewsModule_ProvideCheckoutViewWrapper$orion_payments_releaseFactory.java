package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_payments_releaseFactory implements e<OrionOneClickCheckoutViewWrapper> {
    private final j<OrionDestination> destinationProvider;
    private final j<MADimensionToPixelTransformer> dimensionTransformerProvider;
    private final OrionOneClickPaymentViewsModule module;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<SupportedCardListAdapter> supportedCardListAdapterProvider;

    private OrionOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_payments_releaseFactory(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar, j<MADimensionToPixelTransformer> jVar2, j<SupportedCardListAdapter> jVar3, j<OrionDestination> jVar4) {
        this.module = orionOneClickPaymentViewsModule;
        this.rendererFactoryProvider = jVar;
        this.dimensionTransformerProvider = jVar2;
        this.supportedCardListAdapterProvider = jVar3;
        this.destinationProvider = jVar4;
    }

    public static OrionOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_payments_releaseFactory create(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar, j<MADimensionToPixelTransformer> jVar2, j<SupportedCardListAdapter> jVar3, j<OrionDestination> jVar4) {
        return new OrionOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_payments_releaseFactory(orionOneClickPaymentViewsModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OrionOneClickCheckoutViewWrapper provideCheckoutViewWrapper$orion_payments_release(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionToPixelTransformer mADimensionToPixelTransformer, SupportedCardListAdapter supportedCardListAdapter, OrionDestination orionDestination) {
        return (OrionOneClickCheckoutViewWrapper) i.e(orionOneClickPaymentViewsModule.provideCheckoutViewWrapper$orion_payments_release(mAAssetTypeRendererFactory, mADimensionToPixelTransformer, supportedCardListAdapter, orionDestination));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickCheckoutViewWrapper m45get() {
        return provideCheckoutViewWrapper$orion_payments_release(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (MADimensionToPixelTransformer) this.dimensionTransformerProvider.get(), (SupportedCardListAdapter) this.supportedCardListAdapterProvider.get(), (OrionDestination) this.destinationProvider.get());
    }
}
