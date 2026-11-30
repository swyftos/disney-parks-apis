package lv;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final a module;

    private b(a aVar, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = aVar;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static b a(a aVar, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new b(aVar, jVar);
    }

    public static MAAssetTypeRendererFactory c(a aVar, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(aVar.a(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory get() {
        return c(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
