package com.disney.wdpro.ma.orion.ui.common.adapter;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLandingImageDelegateAdapter_Factory implements e<OrionLandingImageDelegateAdapter> {
    private final j<MAImageLoader> imageLoaderProvider;
    private final j<MAImageAssetType.MAPeptasiaIcon> placeholderAssetProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionLandingImageDelegateAdapter_Factory(j<MAImageLoader> jVar, j<MAImageAssetType.MAPeptasiaIcon> jVar2, j<MAAssetTypeRendererFactory> jVar3) {
        this.imageLoaderProvider = jVar;
        this.placeholderAssetProvider = jVar2;
        this.rendererFactoryProvider = jVar3;
    }

    public static OrionLandingImageDelegateAdapter_Factory create(j<MAImageLoader> jVar, j<MAImageAssetType.MAPeptasiaIcon> jVar2, j<MAAssetTypeRendererFactory> jVar3) {
        return new OrionLandingImageDelegateAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static OrionLandingImageDelegateAdapter newInstance(MAImageLoader mAImageLoader, MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new OrionLandingImageDelegateAdapter(mAImageLoader, mAPeptasiaIcon, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLandingImageDelegateAdapter m44get() {
        return newInstance((MAImageLoader) this.imageLoaderProvider.get(), (MAImageAssetType.MAPeptasiaIcon) this.placeholderAssetProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
