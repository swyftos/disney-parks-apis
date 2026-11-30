package com.disney.wdpro.hawkeye.ui.hub.party.adapter;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<f> {
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private h(j<MAAssetTypeRendererFactory> jVar) {
        this.rendererFactoryProvider = jVar;
    }

    public static h a(j<MAAssetTypeRendererFactory> jVar) {
        return new h(jVar);
    }

    public static f c(MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new f(mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
