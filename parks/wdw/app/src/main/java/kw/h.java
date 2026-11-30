package kw;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<MABannerFactory> {
    private final d module;

    private h(d dVar) {
        this.module = dVar;
    }

    public static h a(d dVar) {
        return new h(dVar);
    }

    public static MABannerFactory c(d dVar) {
        return (MABannerFactory) jm0.i.e(dVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
