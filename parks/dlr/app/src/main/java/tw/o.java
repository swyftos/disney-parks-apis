package tw;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<HawkeyeGuestProduct.b> {
    private final h module;

    private o(h hVar) {
        this.module = hVar;
    }

    public static o a(h hVar) {
        return new o(hVar);
    }

    public static HawkeyeGuestProduct.b c(h hVar) {
        return (HawkeyeGuestProduct.b) tk0.i.e(hVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeGuestProduct.b get() {
        return c(this.module);
    }
}
