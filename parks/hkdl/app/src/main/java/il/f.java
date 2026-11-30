package il;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class f implements dl0.e<e> {
    private final dl0.j<fl.a> a;
    private final dl0.j<a0> b;
    private final dl0.j<m> c;

    private f(dl0.j<fl.a> jVar, dl0.j<a0> jVar2, dl0.j<m> jVar3) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
    }

    public static f a(dl0.j<fl.a> jVar, dl0.j<a0> jVar2, dl0.j<m> jVar3) {
        return new f(jVar, jVar2, jVar3);
    }

    public static e c(fl.a aVar, a0 a0Var, m mVar) {
        return new e(aVar, a0Var, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((fl.a) this.a.get(), (a0) this.b.get(), (m) this.c.get());
    }
}
