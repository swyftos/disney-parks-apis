package jy;

import com.disney.wdpro.ma.support.banner.MABannerFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<MABannerFactory> {
    private final k module;

    private m(k kVar) {
        this.module = kVar;
    }

    public static m a(k kVar) {
        return new m(kVar);
    }

    public static MABannerFactory c(k kVar) {
        return (MABannerFactory) jm0.i.e(kVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
