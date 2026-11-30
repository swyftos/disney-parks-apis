package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k3 implements dl0.e<b30.p> {
    private final c2 module;

    private k3(c2 c2Var) {
        this.module = c2Var;
    }

    public static k3 a(c2 c2Var) {
        return new k3(c2Var);
    }

    public static b30.p c(c2 c2Var) {
        return (b30.p) dl0.i.e(c2Var.H());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b30.p get() {
        return c(this.module);
    }
}
