package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m7 implements dl0.e<com.disney.wdpro.commons.v.a> {
    private final l7 module;

    private m7(l7 l7Var) {
        this.module = l7Var;
    }

    public static m7 a(l7 l7Var) {
        return new m7(l7Var);
    }

    public static com.disney.wdpro.commons.v.a c(l7 l7Var) {
        return (com.disney.wdpro.commons.v.a) dl0.i.e(l7Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.v.a get() {
        return c(this.module);
    }
}
