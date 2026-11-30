package ex;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class e implements tk0.e<MABannerFactory> {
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
