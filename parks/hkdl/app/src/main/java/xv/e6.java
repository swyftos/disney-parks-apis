package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e6 implements dl0.e<ln0.j> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private e6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static e6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new e6(a6Var, jVar);
    }

    public static ln0.j c(a6 a6Var, jw.f fVar) {
        return (ln0.j) dl0.i.e(a6Var.d(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln0.j get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
