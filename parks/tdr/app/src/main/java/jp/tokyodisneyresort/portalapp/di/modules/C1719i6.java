package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideContentTimeSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1719i6 implements p015f7.d<z8.b> {
    private final C1647a6 a;
    private final p042o7.b<x8.v3> b;

    public C1719i6(C1647a6 c1647a6, p042o7.b<x8.v3> bVar) {
        this.a = c1647a6;
        this.b = bVar;
    }

    public static C1719i6 a(C1647a6 c1647a6, p042o7.b<x8.v3> bVar) {
        return new C1719i6(c1647a6, bVar);
    }

    public static z8.b c(C1647a6 c1647a6, x8.v3 v3Var) {
        return (z8.b) p015f7.g.e(c1647a6.a(v3Var));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z8.b get() {
        return c(this.a, this.b.get());
    }
}
