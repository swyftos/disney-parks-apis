package com.disney.wdpro.ma.support.assets.view.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MADefaultAssetTypeRendererFactory_Factory implements e<MADefaultAssetTypeRendererFactory> {
    private final j<o> crashHelperProvider;
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;
    private final j<MAImageLoader> imageLoaderProvider;

    private MADefaultAssetTypeRendererFactory_Factory(j<MAImageLoader> jVar, j<o> jVar2, j<MACrossFadeAnimator> jVar3) {
        this.imageLoaderProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.crossFadeAnimatorProvider = jVar3;
    }

    public static MADefaultAssetTypeRendererFactory_Factory create(j<MAImageLoader> jVar, j<o> jVar2, j<MACrossFadeAnimator> jVar3) {
        return new MADefaultAssetTypeRendererFactory_Factory(jVar, jVar2, jVar3);
    }

    public static MADefaultAssetTypeRendererFactory newInstance(MAImageLoader mAImageLoader, o oVar, MACrossFadeAnimator mACrossFadeAnimator) {
        return new MADefaultAssetTypeRendererFactory(mAImageLoader, oVar, mACrossFadeAnimator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetTypeRendererFactory m0get() {
        return newInstance((MAImageLoader) this.imageLoaderProvider.get(), (o) this.crashHelperProvider.get(), (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
