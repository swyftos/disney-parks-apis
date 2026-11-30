package lv;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class d implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final a module;

    private d(a aVar, j<MADefaultImageLoader> jVar) {
        this.module = aVar;
        this.defaultLoaderProvider = jVar;
    }

    public static d a(a aVar, j<MADefaultImageLoader> jVar) {
        return new d(aVar, jVar);
    }

    public static MAImageLoader c(a aVar, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(aVar.c(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAImageLoader get() {
        return c(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
