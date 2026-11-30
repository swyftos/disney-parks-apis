package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n0 implements dl0.e<g> {
    private final dl0.j<y1> guestServiceDetailConfigProvider;
    private final m module;

    private n0(m mVar, dl0.j<y1> jVar) {
        this.module = mVar;
        this.guestServiceDetailConfigProvider = jVar;
    }

    public static n0 a(m mVar, dl0.j<y1> jVar) {
        return new n0(mVar, jVar);
    }

    public static g c(m mVar, y1 y1Var) {
        return (g) dl0.i.e(mVar.A(y1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (y1) this.guestServiceDetailConfigProvider.get());
    }
}
