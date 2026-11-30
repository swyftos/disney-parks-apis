package ry;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<MAAssetTypeRendererFactory> {
    private final jm0.j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final e module;

    private f(e eVar, jm0.j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = eVar;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static f a(e eVar, jm0.j<MADefaultAssetTypeRendererFactory> jVar) {
        return new f(eVar, jVar);
    }

    public static MAAssetTypeRendererFactory c(e eVar, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) jm0.i.e(eVar.a(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory get() {
        return c(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
