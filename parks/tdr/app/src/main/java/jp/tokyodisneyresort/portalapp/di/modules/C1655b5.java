package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingModule_ProvidePortalFirebaseMessagingActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1655b5 implements p015f7.d<x8.n3> {
    private final Z4 a;
    private final p042o7.b<U7.l> b;

    public C1655b5(Z4 z8, p042o7.b<U7.l> bVar) {
        this.a = z8;
        this.b = bVar;
    }

    public static C1655b5 a(Z4 z8, p042o7.b<U7.l> bVar) {
        return new C1655b5(z8, bVar);
    }

    public static x8.n3 c(Z4 z8, U7.l lVar) {
        return (x8.n3) p015f7.g.e(z8.b(lVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.n3 get() {
        return c(this.a, this.b.get());
    }
}
