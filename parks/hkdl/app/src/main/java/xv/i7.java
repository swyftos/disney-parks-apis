package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i7 implements dl0.e<p20.e> {
    private final e7 module;
    private final dl0.j<p20.f> photoPassManagerNoOpProvider;

    private i7(e7 e7Var, dl0.j<p20.f> jVar) {
        this.module = e7Var;
        this.photoPassManagerNoOpProvider = jVar;
    }

    public static i7 a(e7 e7Var, dl0.j<p20.f> jVar) {
        return new i7(e7Var, jVar);
    }

    public static p20.e c(e7 e7Var, p20.f fVar) {
        return (p20.e) dl0.i.e(e7Var.d(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p20.e get() {
        return c(this.module, (p20.f) this.photoPassManagerNoOpProvider.get());
    }
}
