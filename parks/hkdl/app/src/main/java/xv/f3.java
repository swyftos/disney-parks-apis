package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f3 implements dl0.e<b30.m> {
    private final c2 module;

    private f3(c2 c2Var) {
        this.module = c2Var;
    }

    public static f3 a(c2 c2Var) {
        return new f3(c2Var);
    }

    public static b30.m c(c2 c2Var) {
        return (b30.m) dl0.i.e(c2Var.C());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b30.m get() {
        return c(this.module);
    }
}
