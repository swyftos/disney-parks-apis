package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<e> a;
    private final dl0.j<a0> b;

    private j(dl0.j<e> jVar, dl0.j<a0> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static j a(dl0.j<e> jVar, dl0.j<a0> jVar2) {
        return new j(jVar, jVar2);
    }

    public static i c(e eVar, a0 a0Var) {
        return new i(eVar, a0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((e) this.a.get(), (a0) this.b.get());
    }
}
