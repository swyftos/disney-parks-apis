package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m4 implements dl0.e<wt.a> {
    private final dl0.j<xt.g> fakeMapProvider;
    private final dl0.j<xt.b> mapProvider;
    private final c2 module;
    private final dl0.j<y20.u> secretConfigProvider;

    private m4(c2 c2Var, dl0.j<y20.u> jVar, dl0.j<xt.b> jVar2, dl0.j<xt.g> jVar3) {
        this.module = c2Var;
        this.secretConfigProvider = jVar;
        this.mapProvider = jVar2;
        this.fakeMapProvider = jVar3;
    }

    public static m4 a(c2 c2Var, dl0.j<y20.u> jVar, dl0.j<xt.b> jVar2, dl0.j<xt.g> jVar3) {
        return new m4(c2Var, jVar, jVar2, jVar3);
    }

    public static wt.a c(c2 c2Var, y20.u uVar, xt.b bVar, xt.g gVar) {
        return (wt.a) dl0.i.e(c2Var.j0(uVar, bVar, gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wt.a get() {
        return c(this.module, (y20.u) this.secretConfigProvider.get(), (xt.b) this.mapProvider.get(), (xt.g) this.fakeMapProvider.get());
    }
}
