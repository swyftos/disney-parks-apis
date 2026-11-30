package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final PamPurchasedPartyModalFragmentModule module;

    private PamPurchasedPartyModalFragmentModule_ProvideImageLoaderFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = pamPurchasedPartyModalFragmentModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvideImageLoaderFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, j<MADefaultImageLoader> jVar) {
        return new PamPurchasedPartyModalFragmentModule_ProvideImageLoaderFactory(pamPurchasedPartyModalFragmentModule, jVar);
    }

    public static MAImageLoader provideImageLoader(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(pamPurchasedPartyModalFragmentModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m593get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
