package com.disney.wdpro.hawkeye.ui.hub.party.adapter;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<a> {
    private final j<MAAssetTypeRendererFactory> renderersFactoryProvider;

    private e(j<MAAssetTypeRendererFactory> jVar) {
        this.renderersFactoryProvider = jVar;
    }

    public static e a(j<MAAssetTypeRendererFactory> jVar) {
        return new e(jVar);
    }

    public static a c(MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new a(mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((MAAssetTypeRendererFactory) this.renderersFactoryProvider.get());
    }
}
