package ey;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class f implements tk0.e<MAAssetTypeRendererFactory> {
    private final tk0.j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final e module;

    private f(e eVar, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = eVar;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static f a(e eVar, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        return new f(eVar, jVar);
    }

    public static MAAssetTypeRendererFactory c(e eVar, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) tk0.i.e(eVar.a(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory get() {
        return c(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
