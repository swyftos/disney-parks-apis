package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final PamPurchasedEntitlementModalFragmentModule module;

    private PamPurchasedEntitlementModalFragmentModule_ProvideImageLoaderFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvideImageLoaderFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, j<MADefaultImageLoader> jVar) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvideImageLoaderFactory(pamPurchasedEntitlementModalFragmentModule, jVar);
    }

    public static MAImageLoader provideImageLoader(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(pamPurchasedEntitlementModalFragmentModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m802get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
