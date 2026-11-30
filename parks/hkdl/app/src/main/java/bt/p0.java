package bt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p0 implements dl0.e<g> {
    private final dl0.j<a2> hotelDetailConfigProvider;
    private final m module;

    private p0(m mVar, dl0.j<a2> jVar) {
        this.module = mVar;
        this.hotelDetailConfigProvider = jVar;
    }

    public static p0 a(m mVar, dl0.j<a2> jVar) {
        return new p0(mVar, jVar);
    }

    public static g c(m mVar, a2 a2Var) {
        return (g) dl0.i.e(mVar.C(a2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (a2) this.hotelDetailConfigProvider.get());
    }
}
