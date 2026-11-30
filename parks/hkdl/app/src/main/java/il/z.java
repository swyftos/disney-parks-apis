package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class z implements dl0.e<y> {
    private final dl0.j<a0> a;
    private final dl0.j<e> b;

    private z(dl0.j<a0> jVar, dl0.j<e> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static z a(dl0.j<a0> jVar, dl0.j<e> jVar2) {
        return new z(jVar, jVar2);
    }

    public static y c(a0 a0Var, e eVar) {
        return new y(a0Var, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((a0) this.a.get(), (e) this.b.get());
    }
}
