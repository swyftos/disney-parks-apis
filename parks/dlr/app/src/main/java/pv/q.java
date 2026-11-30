package pv;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<MABannerFactory> {
    private final o module;

    private q(o oVar) {
        this.module = oVar;
    }

    public static q a(o oVar) {
        return new q(oVar);
    }

    public static MABannerFactory c(o oVar) {
        return (MABannerFactory) tk0.i.e(oVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
