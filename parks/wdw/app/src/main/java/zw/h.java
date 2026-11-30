package zw;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<qs.a<HawkeyeMagicBandPlusDetails>> {
    private final e module;

    private h(e eVar) {
        this.module = eVar;
    }

    public static h a(e eVar) {
        return new h(eVar);
    }

    public static qs.a<HawkeyeMagicBandPlusDetails> c(e eVar) {
        return (qs.a) jm0.i.e(eVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs.a<HawkeyeMagicBandPlusDetails> get() {
        return c(this.module);
    }
}
