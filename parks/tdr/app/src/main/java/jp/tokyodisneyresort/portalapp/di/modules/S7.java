package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: UserSettingsScreenModule_ProvideUserSettingsScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S7 implements p015f7.d<x8.p4> {
    private final R7 a;
    private final p042o7.b<d8.i> b;

    public S7(R7 r9, p042o7.b<d8.i> bVar) {
        this.a = r9;
        this.b = bVar;
    }

    public static S7 a(R7 r9, p042o7.b<d8.i> bVar) {
        return new S7(r9, bVar);
    }

    public static x8.p4 c(R7 r9, d8.i iVar) {
        return (x8.p4) p015f7.g.e(r9.a(iVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.p4 get() {
        return c(this.a, this.b.get());
    }
}
