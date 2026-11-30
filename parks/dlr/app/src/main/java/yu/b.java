package yu;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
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
