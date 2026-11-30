package mw;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<MABannerFactory> {
    private final j module;

    private k(j jVar) {
        this.module = jVar;
    }

    public static k a(j jVar) {
        return new k(jVar);
    }

    public static MABannerFactory c(j jVar) {
        return (MABannerFactory) tk0.i.e(jVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
