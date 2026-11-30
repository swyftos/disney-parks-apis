package com.disney.wdpro.ma.orion.ui.intro.adapters;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLandingBulletPointDelegateAdapter_Factory implements e<OrionLandingBulletPointDelegateAdapter> {
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionLandingBulletPointDelegateAdapter_Factory(j<MAAssetTypeRendererFactory> jVar) {
        this.rendererFactoryProvider = jVar;
    }

    public static OrionLandingBulletPointDelegateAdapter_Factory create(j<MAAssetTypeRendererFactory> jVar) {
        return new OrionLandingBulletPointDelegateAdapter_Factory(jVar);
    }

    public static OrionLandingBulletPointDelegateAdapter newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new OrionLandingBulletPointDelegateAdapter(mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLandingBulletPointDelegateAdapter m445get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
