package com.disney.wdpro.ma.orion.ui.intro.adapters;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIntroLandingImageDelegateAdapter_Factory implements e<OrionIntroLandingImageDelegateAdapter> {
    private final j<MAImageLoader> imageLoaderProvider;
    private final j<MAImageAssetType.MAPeptasiaIcon> placeholderAssetProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionIntroLandingImageDelegateAdapter_Factory(j<MAImageLoader> jVar, j<MAImageAssetType.MAPeptasiaIcon> jVar2, j<MAAssetTypeRendererFactory> jVar3) {
        this.imageLoaderProvider = jVar;
        this.placeholderAssetProvider = jVar2;
        this.rendererFactoryProvider = jVar3;
    }

    public static OrionIntroLandingImageDelegateAdapter_Factory create(j<MAImageLoader> jVar, j<MAImageAssetType.MAPeptasiaIcon> jVar2, j<MAAssetTypeRendererFactory> jVar3) {
        return new OrionIntroLandingImageDelegateAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static OrionIntroLandingImageDelegateAdapter newInstance(MAImageLoader mAImageLoader, MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new OrionIntroLandingImageDelegateAdapter(mAImageLoader, mAPeptasiaIcon, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIntroLandingImageDelegateAdapter m442get() {
        return newInstance((MAImageLoader) this.imageLoaderProvider.get(), (MAImageAssetType.MAPeptasiaIcon) this.placeholderAssetProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
