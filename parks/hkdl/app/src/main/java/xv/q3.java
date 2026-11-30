package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q3 implements dl0.e<w00.f6> {
    private final c2 module;
    private final dl0.j<hw.e> profileParksImplProvider;

    private q3(c2 c2Var, dl0.j<hw.e> jVar) {
        this.module = c2Var;
        this.profileParksImplProvider = jVar;
    }

    public static q3 a(c2 c2Var, dl0.j<hw.e> jVar) {
        return new q3(c2Var, jVar);
    }

    public static w00.f6 c(c2 c2Var, hw.e eVar) {
        return (w00.f6) dl0.i.e(c2Var.N(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w00.f6 get() {
        return c(this.module, (hw.e) this.profileParksImplProvider.get());
    }
}
