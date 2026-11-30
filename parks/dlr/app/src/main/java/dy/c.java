package dy;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;

/* JADX INFO: loaded from: classes32.dex */
public final class c implements tk0.e<cs.a<HawkeyeMagicBandPlusDetails>> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static cs.a<HawkeyeMagicBandPlusDetails> c(a aVar) {
        return (cs.a) tk0.i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cs.a<HawkeyeMagicBandPlusDetails> get() {
        return c(this.module);
    }
}
