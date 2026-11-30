package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class l implements dl0.e<k> {
    private final dl0.j<e> a;
    private final dl0.j<a0> b;

    private l(dl0.j<e> jVar, dl0.j<a0> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static l a(dl0.j<e> jVar, dl0.j<a0> jVar2) {
        return new l(jVar, jVar2);
    }

    public static k c(e eVar, a0 a0Var) {
        return new k(eVar, a0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((e) this.a.get(), (a0) this.b.get());
    }
}
