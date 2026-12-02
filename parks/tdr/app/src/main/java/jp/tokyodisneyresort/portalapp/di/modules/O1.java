package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: FastPassCancelScreenModule_ProvideFastPassCancelScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O1 implements p015f7.d<x8.e0> {
    private final M1 a;
    private final p042o7.b<U7.l> b;
    private final p042o7.b<i8.h> c;

    public O1(M1 m1, p042o7.b<U7.l> bVar, p042o7.b<i8.h> bVar2) {
        this.a = m1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static O1 a(M1 m1, p042o7.b<U7.l> bVar, p042o7.b<i8.h> bVar2) {
        return new O1(m1, bVar, bVar2);
    }

    public static x8.e0 c(M1 m1, U7.l lVar, i8.h hVar) {
        return (x8.e0) p015f7.g.e(m1.b(lVar, hVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.e0 get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
