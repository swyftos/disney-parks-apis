package j70;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class z implements dl0.e<wo.o> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final q module;

    private z(q qVar, dl0.j<qm.j> jVar) {
        this.module = qVar;
        this.analyticsHelperProvider = jVar;
    }

    public static z a(q qVar, dl0.j<qm.j> jVar) {
        return new z(qVar, jVar);
    }

    public static wo.o c(q qVar, qm.j jVar) {
        return (wo.o) dl0.i.e(qVar.i(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wo.o get() {
        return c(this.module, (qm.j) this.analyticsHelperProvider.get());
    }
}
