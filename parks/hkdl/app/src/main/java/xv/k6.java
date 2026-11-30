package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k6 implements dl0.e<x20.c> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private k6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static k6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new k6(a6Var, jVar);
    }

    public static x20.c c(a6 a6Var, jw.f fVar) {
        return (x20.c) dl0.i.e(a6Var.j(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x20.c get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
