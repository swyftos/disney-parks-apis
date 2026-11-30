package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i4 implements dl0.e<w00.r> {
    private final dl0.j<w00.s> finderNavigationEntriesProvider;
    private final c2 module;

    private i4(c2 c2Var, dl0.j<w00.s> jVar) {
        this.module = c2Var;
        this.finderNavigationEntriesProvider = jVar;
    }

    public static i4 a(c2 c2Var, dl0.j<w00.s> jVar) {
        return new i4(c2Var, jVar);
    }

    public static w00.r c(c2 c2Var, w00.s sVar) {
        return (w00.r) dl0.i.e(c2Var.f0(sVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w00.r get() {
        return c(this.module, (w00.s) this.finderNavigationEntriesProvider.get());
    }
}
