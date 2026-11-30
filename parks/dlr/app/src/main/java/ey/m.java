package ey;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;

/* JADX INFO: loaded from: classes32.dex */
public final class m implements tk0.e<MAImageLoader> {
    private final tk0.j<MADefaultImageLoader> defaultLoaderProvider;
    private final e module;

    private m(e eVar, tk0.j<MADefaultImageLoader> jVar) {
        this.module = eVar;
        this.defaultLoaderProvider = jVar;
    }

    public static m a(e eVar, tk0.j<MADefaultImageLoader> jVar) {
        return new m(eVar, jVar);
    }

    public static MAImageLoader c(e eVar, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) tk0.i.e(eVar.h(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAImageLoader get() {
        return c(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
