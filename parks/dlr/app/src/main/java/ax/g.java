package ax;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements tk0.e<MABannerFactory> {
    private final f module;

    private g(f fVar) {
        this.module = fVar;
    }

    public static g a(f fVar) {
        return new g(fVar);
    }

    public static MABannerFactory c(f fVar) {
        return (MABannerFactory) tk0.i.e(fVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
