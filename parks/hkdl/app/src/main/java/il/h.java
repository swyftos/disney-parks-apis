package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class h implements dl0.e<g> {
    private final dl0.j<e> a;
    private final dl0.j<a0> b;

    private h(dl0.j<e> jVar, dl0.j<a0> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static h a(dl0.j<e> jVar, dl0.j<a0> jVar2) {
        return new h(jVar, jVar2);
    }

    public static g c(e eVar, a0 a0Var) {
        return new g(eVar, a0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((e) this.a.get(), (a0) this.b.get());
    }
}
