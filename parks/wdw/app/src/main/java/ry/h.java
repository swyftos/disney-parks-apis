package ry;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<MABannerFactory> {
    private final e module;

    private h(e eVar) {
        this.module = eVar;
    }

    public static h a(e eVar) {
        return new h(eVar);
    }

    public static MABannerFactory c(e eVar) {
        return (MABannerFactory) jm0.i.e(eVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
