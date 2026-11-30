package at;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e1 implements dl0.e<d1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private e1(dl0.j<qm.j> jVar, dl0.j<bp.l> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static e1 a(dl0.j<qm.j> jVar, dl0.j<bp.l> jVar2) {
        return new e1(jVar, jVar2);
    }

    public static d1 c(qm.j jVar, bp.l lVar) {
        return new d1(jVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d1 get() {
        return c((qm.j) this.analyticsHelperProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
