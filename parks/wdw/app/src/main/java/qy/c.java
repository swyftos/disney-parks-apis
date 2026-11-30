package qy;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<qs.a<HawkeyeMagicBandPlusDetails>> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static qs.a<HawkeyeMagicBandPlusDetails> c(a aVar) {
        return (qs.a) jm0.i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs.a<HawkeyeMagicBandPlusDetails> get() {
        return c(this.module);
    }
}
