package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h implements dl0.e<m10.h> {
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c module;

    private h(c cVar, dl0.j<ln0.m> jVar, dl0.j<qm.n> jVar2) {
        this.module = cVar;
        this.dbManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static h a(c cVar, dl0.j<ln0.m> jVar, dl0.j<qm.n> jVar2) {
        return new h(cVar, jVar, jVar2);
    }

    public static m10.h c(c cVar, ln0.m mVar, qm.n nVar) {
        return (m10.h) dl0.i.e(cVar.e(mVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m10.h get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get(), (qm.n) this.crashHelperProvider.get());
    }
}
