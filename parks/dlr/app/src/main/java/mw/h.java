package mw;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<cs.a<HawkeyeMagicBandPlusDetails>> {
    private final e module;

    private h(e eVar) {
        this.module = eVar;
    }

    public static h a(e eVar) {
        return new h(eVar);
    }

    public static cs.a<HawkeyeMagicBandPlusDetails> c(e eVar) {
        return (cs.a) tk0.i.e(eVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cs.a<HawkeyeMagicBandPlusDetails> get() {
        return c(this.module);
    }
}
