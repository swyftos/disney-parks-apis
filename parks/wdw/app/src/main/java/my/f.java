package my;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<MABannerFactory> {
    private final d module;

    private f(d dVar) {
        this.module = dVar;
    }

    public static f a(d dVar) {
        return new f(dVar);
    }

    public static MABannerFactory c(d dVar) {
        return (MABannerFactory) i.e(dVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
