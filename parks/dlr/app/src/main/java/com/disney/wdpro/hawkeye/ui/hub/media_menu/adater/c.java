package com.disney.wdpro.hawkeye.ui.hub.media_menu.adater;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements e<b> {
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private c(j<MAAssetTypeRendererFactory> jVar) {
        this.rendererFactoryProvider = jVar;
    }

    public static c a(j<MAAssetTypeRendererFactory> jVar) {
        return new c(jVar);
    }

    public static b c(MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new b(mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
