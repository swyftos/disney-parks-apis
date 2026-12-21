package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListModeModule_ProvideListModeActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3882y2 implements p022b7.d<p296w8.V0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3864w2 f38372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f38373b;

    public C3882y2(C3864w2 c3864w2, p139k7.b<Q7.f> bVar) {
        this.f38372a = c3864w2;
        this.f38373b = bVar;
    }

    public static C3882y2 a(C3864w2 c3864w2, p139k7.b<Q7.f> bVar) {
        return new C3882y2(c3864w2, bVar);
    }

    public static p296w8.V0 c(C3864w2 c3864w2, Q7.f fVar) {
        return (p296w8.V0) p022b7.g.e(c3864w2.b(fVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.V0 get() {
        return c(this.f38372a, this.f38373b.get());
    }
}
