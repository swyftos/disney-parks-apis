package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule_ProvideFutureMultiAssignScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3739i2 implements p022b7.d<p296w8.K0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3730h2 f38180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<T7.b> f38181b;

    public C3739i2(C3730h2 c3730h2, p139k7.b<T7.b> bVar) {
        this.f38180a = c3730h2;
        this.f38181b = bVar;
    }

    public static C3739i2 a(C3730h2 c3730h2, p139k7.b<T7.b> bVar) {
        return new C3739i2(c3730h2, bVar);
    }

    public static p296w8.K0 c(C3730h2 c3730h2, T7.b bVar) {
        return (p296w8.K0) p022b7.g.e(c3730h2.a(bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.K0 get() {
        return c(this.f38180a, this.f38181b.get());
    }
}
