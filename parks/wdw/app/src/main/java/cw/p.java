package cw;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<MAAssetTypeRendererFactory> {
    private final jm0.j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final o module;

    private p(o oVar, jm0.j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = oVar;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static p a(o oVar, jm0.j<MADefaultAssetTypeRendererFactory> jVar) {
        return new p(oVar, jVar);
    }

    public static MAAssetTypeRendererFactory c(o oVar, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) jm0.i.e(oVar.a(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory get() {
        return c(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
