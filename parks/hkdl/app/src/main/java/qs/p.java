package qs;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p implements dl0.e<o> {
    private final dl0.j<qt.h> facetCategoryConfigProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private p(dl0.j<qt.h> jVar, dl0.j<bp.l> jVar2) {
        this.facetCategoryConfigProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static p a(dl0.j<qt.h> jVar, dl0.j<bp.l> jVar2) {
        return new p(jVar, jVar2);
    }

    public static o c(qt.h hVar) {
        return new o(hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        o oVarC = c((qt.h) this.facetCategoryConfigProvider.get());
        q.a(oVarC, (bp.l) this.glueTextUtilProvider.get());
        return oVarC;
    }
}
