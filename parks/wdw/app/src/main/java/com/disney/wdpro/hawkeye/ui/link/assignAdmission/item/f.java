package com.disney.wdpro.hawkeye.ui.link.assignAdmission.item;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<hr.b<rr.a>> contentRepositoryProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private f(jm0.j<hr.b<rr.a>> jVar, jm0.j<MAAssetTypeRendererFactory> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.rendererFactoryProvider = jVar2;
    }

    public static f a(jm0.j<hr.b<rr.a>> jVar, jm0.j<MAAssetTypeRendererFactory> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(hr.b<rr.a> bVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new e(bVar, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
