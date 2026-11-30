package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x2 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<c30.c> modelProvider;
    private final c2 module;

    private x2(c2 c2Var, dl0.j<c30.c> jVar) {
        this.module = c2Var;
        this.modelProvider = jVar;
    }

    public static x2 a(c2 c2Var, dl0.j<c30.c> jVar) {
        return new x2(c2Var, jVar);
    }

    public static androidx.lifecycle.r1 c(c2 c2Var, c30.c cVar) {
        return (androidx.lifecycle.r1) dl0.i.e(c2Var.u(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (c30.c) this.modelProvider.get());
    }
}
