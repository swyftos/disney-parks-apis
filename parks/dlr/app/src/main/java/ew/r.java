package ew;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class r implements tk0.e<MABannerFactory> {
    private final q module;

    private r(q qVar) {
        this.module = qVar;
    }

    public static r a(q qVar) {
        return new r(qVar);
    }

    public static MABannerFactory c(q qVar) {
        return (MABannerFactory) tk0.i.e(qVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
