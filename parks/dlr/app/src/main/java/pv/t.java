package pv;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class t implements tk0.e<MAImageLoader> {
    private final tk0.j<MADefaultImageLoader> defaultLoaderProvider;
    private final o module;

    private t(o oVar, tk0.j<MADefaultImageLoader> jVar) {
        this.module = oVar;
        this.defaultLoaderProvider = jVar;
    }

    public static t a(o oVar, tk0.j<MADefaultImageLoader> jVar) {
        return new t(oVar, jVar);
    }

    public static MAImageLoader c(o oVar, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) tk0.i.e(oVar.e(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAImageLoader get() {
        return c(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
