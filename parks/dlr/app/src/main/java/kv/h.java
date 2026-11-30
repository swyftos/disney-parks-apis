package kv;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<MABannerFactory> {
    private final g module;

    private h(g gVar) {
        this.module = gVar;
    }

    public static h a(g gVar) {
        return new h(gVar);
    }

    public static MABannerFactory c(g gVar) {
        return (MABannerFactory) tk0.i.e(gVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
