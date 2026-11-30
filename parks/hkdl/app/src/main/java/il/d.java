package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<a0> a;
    private final dl0.j<e> b;

    private d(dl0.j<a0> jVar, dl0.j<e> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static d a(dl0.j<a0> jVar, dl0.j<e> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(a0 a0Var, e eVar) {
        return new c(a0Var, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((a0) this.a.get(), (e) this.b.get());
    }
}
