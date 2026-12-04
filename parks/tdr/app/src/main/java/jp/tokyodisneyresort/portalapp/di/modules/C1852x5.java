package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvideTicketSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1852x5 implements p015f7.d<y8.b> {
    private final C1673d5 a;
    private final p042o7.b<x8.o3> b;

    public C1852x5(C1673d5 c1673d5, p042o7.b<x8.o3> bVar) {
        this.a = c1673d5;
        this.b = bVar;
    }

    public static C1852x5 a(C1673d5 c1673d5, p042o7.b<x8.o3> bVar) {
        return new C1852x5(c1673d5, bVar);
    }

    public static y8.b c(C1673d5 c1673d5, x8.o3 o3Var) {
        return (y8.b) p015f7.g.e(c1673d5.h(o3Var));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y8.b get() {
        return c(this.a, this.b.get());
    }
}
