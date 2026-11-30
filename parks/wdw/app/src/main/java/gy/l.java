package gy;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<MABannerFactory> {
    private final j module;

    private l(j jVar) {
        this.module = jVar;
    }

    public static l a(j jVar) {
        return new l(jVar);
    }

    public static MABannerFactory c(j jVar) {
        return (MABannerFactory) jm0.i.e(jVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
