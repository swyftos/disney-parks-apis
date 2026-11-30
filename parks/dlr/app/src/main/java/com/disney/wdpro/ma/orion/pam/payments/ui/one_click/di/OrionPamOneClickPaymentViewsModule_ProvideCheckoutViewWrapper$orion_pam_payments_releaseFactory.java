package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_pam_payments_releaseFactory implements e<OrionPamOneClickCheckoutViewWrapper> {
    private final j<OrionDestination> destinationProvider;
    private final j<MADimensionToPixelTransformer> dimensionTransformerProvider;
    private final OrionPamOneClickPaymentViewsModule module;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<SupportedCardListAdapter> supportedCardListAdapterProvider;

    private OrionPamOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar, j<MADimensionToPixelTransformer> jVar2, j<SupportedCardListAdapter> jVar3, j<OrionDestination> jVar4) {
        this.module = orionPamOneClickPaymentViewsModule;
        this.rendererFactoryProvider = jVar;
        this.dimensionTransformerProvider = jVar2;
        this.supportedCardListAdapterProvider = jVar3;
        this.destinationProvider = jVar4;
    }

    public static OrionPamOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<MAAssetTypeRendererFactory> jVar, j<MADimensionToPixelTransformer> jVar2, j<SupportedCardListAdapter> jVar3, j<OrionDestination> jVar4) {
        return new OrionPamOneClickPaymentViewsModule_ProvideCheckoutViewWrapper$orion_pam_payments_releaseFactory(orionPamOneClickPaymentViewsModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OrionPamOneClickCheckoutViewWrapper provideCheckoutViewWrapper$orion_pam_payments_release(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionToPixelTransformer mADimensionToPixelTransformer, SupportedCardListAdapter supportedCardListAdapter, OrionDestination orionDestination) {
        return (OrionPamOneClickCheckoutViewWrapper) i.e(orionPamOneClickPaymentViewsModule.provideCheckoutViewWrapper$orion_pam_payments_release(mAAssetTypeRendererFactory, mADimensionToPixelTransformer, supportedCardListAdapter, orionDestination));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickCheckoutViewWrapper m167get() {
        return provideCheckoutViewWrapper$orion_pam_payments_release(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (MADimensionToPixelTransformer) this.dimensionTransformerProvider.get(), (SupportedCardListAdapter) this.supportedCardListAdapterProvider.get(), (OrionDestination) this.destinationProvider.get());
    }
}
