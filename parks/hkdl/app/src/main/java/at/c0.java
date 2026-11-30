package at;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c0 implements dl0.e<b0> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private c0(dl0.j<qm.j> jVar, dl0.j<bp.l> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static c0 a(dl0.j<qm.j> jVar, dl0.j<bp.l> jVar2) {
        return new c0(jVar, jVar2);
    }

    public static b0 c(qm.j jVar) {
        return new b0(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        b0 b0VarC = c((qm.j) this.analyticsHelperProvider.get());
        d0.a(b0VarC, (bp.l) this.glueTextUtilProvider.get());
        return b0VarC;
    }
}
