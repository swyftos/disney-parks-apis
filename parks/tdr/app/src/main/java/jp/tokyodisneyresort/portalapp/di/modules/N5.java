package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideTicketSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N5 implements p015f7.d<y8.b> {
    private final C5 a;
    private final p042o7.b<x8.q3> b;

    public N5(C5 c9, p042o7.b<x8.q3> bVar) {
        this.a = c9;
        this.b = bVar;
    }

    public static N5 a(C5 c9, p042o7.b<x8.q3> bVar) {
        return new N5(c9, bVar);
    }

    public static y8.b c(C5 c9, x8.q3 q3Var) {
        return (y8.b) p015f7.g.e(c9.f(q3Var));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y8.b get() {
        return c(this.a, this.b.get());
    }
}
