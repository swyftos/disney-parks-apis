package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TpsWebViewScreenModule_ProvideTpsWebViewActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G7 implements p015f7.d<x8.N3> {
    private final F7 a;
    private final p042o7.b<s8.a> b;

    public G7(F7 f9, p042o7.b<s8.a> bVar) {
        this.a = f9;
        this.b = bVar;
    }

    public static G7 a(F7 f9, p042o7.b<s8.a> bVar) {
        return new G7(f9, bVar);
    }

    public static x8.N3 c(F7 f9, s8.a aVar) {
        return (x8.N3) p015f7.g.e(f9.a(aVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.N3 get() {
        return c(this.a, this.b.get());
    }
}
