package gx;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<MABannerFactory> {
    private final h module;

    private l(h hVar) {
        this.module = hVar;
    }

    public static l a(h hVar) {
        return new l(hVar);
    }

    public static MABannerFactory c(h hVar) {
        return (MABannerFactory) jm0.i.e(hVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
