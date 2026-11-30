package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c3 implements dl0.e<c20.e> {
    private final dl0.j<bw.a> hkdlFlexModuleMapperProvider;
    private final c2 module;

    private c3(c2 c2Var, dl0.j<bw.a> jVar) {
        this.module = c2Var;
        this.hkdlFlexModuleMapperProvider = jVar;
    }

    public static c3 a(c2 c2Var, dl0.j<bw.a> jVar) {
        return new c3(c2Var, jVar);
    }

    public static c20.e c(c2 c2Var, bw.a aVar) {
        return (c20.e) dl0.i.e(c2Var.z(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c20.e get() {
        return c(this.module, (bw.a) this.hkdlFlexModuleMapperProvider.get());
    }
}
