package com.disney.wdpro.mmdp.manage.adapter;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class ManagePassesLearnMoreDelegateAdapter_Factory implements e<ManagePassesLearnMoreDelegateAdapter> {
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private ManagePassesLearnMoreDelegateAdapter_Factory(j<MAAssetTypeRendererFactory> jVar) {
        this.rendererFactoryProvider = jVar;
    }

    public static ManagePassesLearnMoreDelegateAdapter_Factory create(j<MAAssetTypeRendererFactory> jVar) {
        return new ManagePassesLearnMoreDelegateAdapter_Factory(jVar);
    }

    public static ManagePassesLearnMoreDelegateAdapter newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new ManagePassesLearnMoreDelegateAdapter(mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ManagePassesLearnMoreDelegateAdapter m225get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
