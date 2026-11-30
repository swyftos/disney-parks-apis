package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t6 implements dl0.e<z10.b> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private t6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static t6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new t6(a6Var, jVar);
    }

    public static z10.b c(a6 a6Var, jw.f fVar) {
        return (z10.b) dl0.i.e(a6Var.s(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z10.b get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
