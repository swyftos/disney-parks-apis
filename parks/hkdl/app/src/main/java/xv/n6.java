package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n6 implements dl0.e<z10.c> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private n6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static n6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new n6(a6Var, jVar);
    }

    public static z10.c c(a6 a6Var, jw.f fVar) {
        return (z10.c) dl0.i.e(a6Var.m(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z10.c get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
