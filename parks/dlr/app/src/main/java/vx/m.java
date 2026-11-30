package vx;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<MABannerFactory> {
    private final k module;

    private m(k kVar) {
        this.module = kVar;
    }

    public static m a(k kVar) {
        return new m(kVar);
    }

    public static MABannerFactory c(k kVar) {
        return (MABannerFactory) tk0.i.e(kVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
