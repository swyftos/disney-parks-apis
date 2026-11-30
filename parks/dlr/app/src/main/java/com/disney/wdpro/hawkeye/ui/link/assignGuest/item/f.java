package com.disney.wdpro.hawkeye.ui.link.assignGuest.item;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<e> {
    private final j<tq.b<er.a>> contentRepositoryProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private f(j<tq.b<er.a>> jVar, j<MAAssetTypeRendererFactory> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.rendererFactoryProvider = jVar2;
    }

    public static f a(j<tq.b<er.a>> jVar, j<MAAssetTypeRendererFactory> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(tq.b<er.a> bVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new e(bVar, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
