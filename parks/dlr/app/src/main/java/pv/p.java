package pv;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<MAAssetTypeRendererFactory> {
    private final tk0.j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final o module;

    private p(o oVar, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = oVar;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static p a(o oVar, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        return new p(oVar, jVar);
    }

    public static MAAssetTypeRendererFactory c(o oVar, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) tk0.i.e(oVar.a(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory get() {
        return c(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
