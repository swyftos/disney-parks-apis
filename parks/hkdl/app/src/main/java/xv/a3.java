package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a3 implements dl0.e<qt.l> {
    private final dl0.j<qt.h> facetCategoryConfigProvider;
    private final c2 module;

    private a3(c2 c2Var, dl0.j<qt.h> jVar) {
        this.module = c2Var;
        this.facetCategoryConfigProvider = jVar;
    }

    public static a3 a(c2 c2Var, dl0.j<qt.h> jVar) {
        return new a3(c2Var, jVar);
    }

    public static qt.l c(c2 c2Var, qt.h hVar) {
        return (qt.l) dl0.i.e(c2Var.x(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt.l get() {
        return c(this.module, (qt.h) this.facetCategoryConfigProvider.get());
    }
}
