package j70;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class v implements dl0.e<wo.m> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final q module;
    private final dl0.j<wo.a0> permissionsUtilProvider;

    private v(q qVar, dl0.j<wo.a0> jVar, dl0.j<qm.j> jVar2) {
        this.module = qVar;
        this.permissionsUtilProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static v a(q qVar, dl0.j<wo.a0> jVar, dl0.j<qm.j> jVar2) {
        return new v(qVar, jVar, jVar2);
    }

    public static wo.m c(q qVar, wo.a0 a0Var, qm.j jVar) {
        return (wo.m) dl0.i.e(qVar.e(a0Var, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wo.m get() {
        return c(this.module, (wo.a0) this.permissionsUtilProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
