package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b3 implements dl0.e<b20.b> {
    private final c2 module;

    private b3(c2 c2Var) {
        this.module = c2Var;
    }

    public static b3 a(c2 c2Var) {
        return new b3(c2Var);
    }

    public static b20.b c(c2 c2Var) {
        return (b20.b) dl0.i.e(c2Var.y());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b20.b get() {
        return c(this.module);
    }
}
