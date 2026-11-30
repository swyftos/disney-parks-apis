package rx;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<MABannerFactory> {
    private final d module;

    private e(d dVar) {
        this.module = dVar;
    }

    public static e a(d dVar) {
        return new e(dVar);
    }

    public static MABannerFactory c(d dVar) {
        return (MABannerFactory) i.e(dVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
