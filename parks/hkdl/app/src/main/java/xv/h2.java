package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h2 implements dl0.e<qm.j> {
    private final dl0.j<qm.i> analyticsEnvironmentProvider;
    private final dl0.j<qm.k> analyticsListenerProvider;
    private final dl0.j<qm.m> analyticsSecretConfigProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<b30.k> geofencePolygonVerticesProvider;
    private final c2 module;
    private final dl0.j<rm.d> productsCustomFormattingUtilProvider;

    private h2(c2 c2Var, dl0.j<qm.i> jVar, dl0.j<qm.n> jVar2, dl0.j<rm.d> jVar3, dl0.j<qm.k> jVar4, dl0.j<qm.m> jVar5, dl0.j<b30.k> jVar6) {
        this.module = c2Var;
        this.analyticsEnvironmentProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.productsCustomFormattingUtilProvider = jVar3;
        this.analyticsListenerProvider = jVar4;
        this.analyticsSecretConfigProvider = jVar5;
        this.geofencePolygonVerticesProvider = jVar6;
    }

    public static h2 a(c2 c2Var, dl0.j<qm.i> jVar, dl0.j<qm.n> jVar2, dl0.j<rm.d> jVar3, dl0.j<qm.k> jVar4, dl0.j<qm.m> jVar5, dl0.j<b30.k> jVar6) {
        return new h2(c2Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static qm.j c(c2 c2Var, qm.i iVar, qm.n nVar, rm.d dVar, qm.k kVar, qm.m mVar, b30.k kVar2) {
        return (qm.j) dl0.i.e(c2Var.e(iVar, nVar, dVar, kVar, mVar, kVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.j get() {
        return c(this.module, (qm.i) this.analyticsEnvironmentProvider.get(), (qm.n) this.crashHelperProvider.get(), (rm.d) this.productsCustomFormattingUtilProvider.get(), (qm.k) this.analyticsListenerProvider.get(), (qm.m) this.analyticsSecretConfigProvider.get(), (b30.k) this.geofencePolygonVerticesProvider.get());
    }
}
