package com.disney.wdpro.hawkeye.ui.link.assignAdmission.item;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<tq.b<dr.a>> contentRepositoryProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private f(tk0.j<tq.b<dr.a>> jVar, tk0.j<MAAssetTypeRendererFactory> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.rendererFactoryProvider = jVar2;
    }

    public static f a(tk0.j<tq.b<dr.a>> jVar, tk0.j<MAAssetTypeRendererFactory> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(tq.b<dr.a> bVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new e(bVar, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
