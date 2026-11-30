package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l3 implements dl0.e<bt.c2> {
    private final c2 module;

    private l3(c2 c2Var) {
        this.module = c2Var;
    }

    public static l3 a(c2 c2Var) {
        return new l3(c2Var);
    }

    public static bt.c2 c(c2 c2Var) {
        return (bt.c2) dl0.i.e(c2Var.I());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.c2 get() {
        return c(this.module);
    }
}
