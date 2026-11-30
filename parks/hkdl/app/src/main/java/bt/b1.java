package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b1 implements dl0.e<g> {
    private final dl0.j<y1> guestServiceDetailConfigProvider;
    private final m module;

    private b1(m mVar, dl0.j<y1> jVar) {
        this.module = mVar;
        this.guestServiceDetailConfigProvider = jVar;
    }

    public static b1 a(m mVar, dl0.j<y1> jVar) {
        return new b1(mVar, jVar);
    }

    public static g c(m mVar, y1 y1Var) {
        return (g) dl0.i.e(mVar.O(y1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (y1) this.guestServiceDetailConfigProvider.get());
    }
}
