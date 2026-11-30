package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c2 implements dl0.e<com.disney.wdpro.httpclient.h> {
    private final k1 module;

    private c2(k1 k1Var) {
        this.module = k1Var;
    }

    public static c2 a(k1 k1Var) {
        return new c2(k1Var);
    }

    public static com.disney.wdpro.httpclient.h c(k1 k1Var) {
        return (com.disney.wdpro.httpclient.h) dl0.i.e(k1Var.Q());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.h get() {
        return c(this.module);
    }
}
