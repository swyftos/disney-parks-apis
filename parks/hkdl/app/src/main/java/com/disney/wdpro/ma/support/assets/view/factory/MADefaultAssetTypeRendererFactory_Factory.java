package com.disney.wdpro.ma.support.assets.view.factory;

import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MADefaultAssetTypeRendererFactory_Factory implements e<MADefaultAssetTypeRendererFactory> {
    private final j<n> crashHelperProvider;
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;
    private final j<MAImageLoader> imageLoaderProvider;

    private MADefaultAssetTypeRendererFactory_Factory(j<MAImageLoader> jVar, j<n> jVar2, j<MACrossFadeAnimator> jVar3) {
        this.imageLoaderProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.crossFadeAnimatorProvider = jVar3;
    }

    public static MADefaultAssetTypeRendererFactory_Factory create(j<MAImageLoader> jVar, j<n> jVar2, j<MACrossFadeAnimator> jVar3) {
        return new MADefaultAssetTypeRendererFactory_Factory(jVar, jVar2, jVar3);
    }

    public static MADefaultAssetTypeRendererFactory newInstance(MAImageLoader mAImageLoader, n nVar, MACrossFadeAnimator mACrossFadeAnimator) {
        return new MADefaultAssetTypeRendererFactory(mAImageLoader, nVar, mACrossFadeAnimator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetTypeRendererFactory m90get() {
        return newInstance((MAImageLoader) this.imageLoaderProvider.get(), (n) this.crashHelperProvider.get(), (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
