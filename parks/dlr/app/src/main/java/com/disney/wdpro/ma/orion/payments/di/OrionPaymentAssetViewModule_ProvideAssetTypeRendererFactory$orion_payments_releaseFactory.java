package com.disney.wdpro.ma.orion.payments.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_payments_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final OrionPaymentAssetViewModule module;

    private OrionPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_payments_releaseFactory(OrionPaymentAssetViewModule orionPaymentAssetViewModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = orionPaymentAssetViewModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static OrionPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_payments_releaseFactory create(OrionPaymentAssetViewModule orionPaymentAssetViewModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new OrionPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_payments_releaseFactory(orionPaymentAssetViewModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$orion_payments_release(OrionPaymentAssetViewModule orionPaymentAssetViewModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(orionPaymentAssetViewModule.provideAssetTypeRendererFactory$orion_payments_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m7get() {
        return provideAssetTypeRendererFactory$orion_payments_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
