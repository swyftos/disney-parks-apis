package com.disney.wdpro.ma.orion.pam.payments.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_pam_payments_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final OrionPamPaymentAssetViewModule module;

    private OrionPamPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_pam_payments_releaseFactory(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = orionPamPaymentAssetViewModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static OrionPamPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_pam_payments_releaseFactory create(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new OrionPamPaymentAssetViewModule_ProvideAssetTypeRendererFactory$orion_pam_payments_releaseFactory(orionPamPaymentAssetViewModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$orion_pam_payments_release(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(orionPamPaymentAssetViewModule.provideAssetTypeRendererFactory$orion_pam_payments_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m129get() {
        return provideAssetTypeRendererFactory$orion_pam_payments_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
