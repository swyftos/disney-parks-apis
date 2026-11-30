package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n2 implements dl0.e<bt.a> {
    private final dl0.j<dt.b> ctaProvider;
    private final dl0.j<dt.b> ctaProviderSecondRowProvider;
    private final c2 module;
    private final dl0.j<ct.a.C0057a> providerProvider;

    private n2(c2 c2Var, dl0.j<ct.a.C0057a> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        this.module = c2Var;
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static n2 a(c2 c2Var, dl0.j<ct.a.C0057a> jVar, dl0.j<dt.b> jVar2, dl0.j<dt.b> jVar3) {
        return new n2(c2Var, jVar, jVar2, jVar3);
    }

    public static bt.a c(c2 c2Var, ct.a.C0057a c0057a, dt.b bVar, dt.b bVar2) {
        return (bt.a) dl0.i.e(c2Var.k(c0057a, bVar, bVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.a get() {
        return c(this.module, (ct.a.C0057a) this.providerProvider.get(), (dt.b) this.ctaProvider.get(), (dt.b) this.ctaProviderSecondRowProvider.get());
    }
}
