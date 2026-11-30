package iv;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<MABannerFactory> {
    private final b module;

    private c(b bVar) {
        this.module = bVar;
    }

    public static c a(b bVar) {
        return new c(bVar);
    }

    public static MABannerFactory c(b bVar) {
        return (MABannerFactory) i.e(bVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MABannerFactory get() {
        return c(this.module);
    }
}
