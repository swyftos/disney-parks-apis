package com.disney.wdpro.hawkeye.ui.link.assignGuest.item;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final j<hr.b<sr.a>> contentRepositoryProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private f(j<hr.b<sr.a>> jVar, j<MAAssetTypeRendererFactory> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.rendererFactoryProvider = jVar2;
    }

    public static f a(j<hr.b<sr.a>> jVar, j<MAAssetTypeRendererFactory> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(hr.b<sr.a> bVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new e(bVar, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
