package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class h3 implements dl0.e<com.disney.wdpro.commons.deeplink.t> {
    private final k1 module;

    private h3(k1 k1Var) {
        this.module = k1Var;
    }

    public static h3 a(k1 k1Var) {
        return new h3(k1Var);
    }

    public static com.disney.wdpro.commons.deeplink.t c(k1 k1Var) {
        return (com.disney.wdpro.commons.deeplink.t) dl0.i.e(k1Var.v0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.t get() {
        return c(this.module);
    }
}
