package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w3 implements dl0.e<com.disney.wdpro.commons.x> {
    private final c2 module;

    private w3(c2 c2Var) {
        this.module = c2Var;
    }

    public static w3 a(c2 c2Var) {
        return new w3(c2Var);
    }

    public static com.disney.wdpro.commons.x c(c2 c2Var) {
        return (com.disney.wdpro.commons.x) dl0.i.e(c2Var.T());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.x get() {
        return c(this.module);
    }
}
