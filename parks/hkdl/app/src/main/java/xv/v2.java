package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v2 implements dl0.e<zs.k.c> {
    private final c2 module;

    private v2(c2 c2Var) {
        this.module = c2Var;
    }

    public static v2 a(c2 c2Var) {
        return new v2(c2Var);
    }

    public static zs.k.c c(c2 c2Var) {
        return (zs.k.c) dl0.i.e(c2Var.s());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs.k.c get() {
        return c(this.module);
    }
}
