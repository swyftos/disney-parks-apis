package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NicknameChangeScreenModule_ProvideChangeNicknameScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W3 implements p015f7.d<x8.U2> {
    private final V3 a;
    private final p042o7.b<p8.q> b;

    public W3(V3 v3, p042o7.b<p8.q> bVar) {
        this.a = v3;
        this.b = bVar;
    }

    public static W3 a(V3 v3, p042o7.b<p8.q> bVar) {
        return new W3(v3, bVar);
    }

    public static x8.U2 c(V3 v3, p8.q qVar) {
        return (x8.U2) p015f7.g.e(v3.a(qVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.U2 get() {
        return c(this.a, this.b.get());
    }
}
