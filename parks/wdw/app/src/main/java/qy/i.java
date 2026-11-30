package qy;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<MABannerFactory> {
    private final g module;

    private i(g gVar) {
        this.module = gVar;
    }

    public static i a(g gVar) {
        return new i(gVar);
    }

    public static MABannerFactory c(g gVar) {
        return (MABannerFactory) jm0.i.e(gVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
