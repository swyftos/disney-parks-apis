package at;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p1 implements dl0.e<o1> {
    private final dl0.j<qm.j> analyticsHelperProvider;

    private p1(dl0.j<qm.j> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static p1 a(dl0.j<qm.j> jVar) {
        return new p1(jVar);
    }

    public static o1 c() {
        return new o1();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o1 get() {
        o1 o1VarC = c();
        q1.a(o1VarC, (qm.j) this.analyticsHelperProvider.get());
        return o1VarC;
    }
}
