package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoModule_ProvideEntryRequestActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3711f1 implements p022b7.d<p296w8.M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3702e1 f38153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p205p8.C> f38154b;

    public C3711f1(C3702e1 c3702e1, p139k7.b<p205p8.C> bVar) {
        this.f38153a = c3702e1;
        this.f38154b = bVar;
    }

    public static C3711f1 a(C3702e1 c3702e1, p139k7.b<p205p8.C> bVar) {
        return new C3711f1(c3702e1, bVar);
    }

    public static p296w8.M c(C3702e1 c3702e1, p205p8.C c10) {
        return (p296w8.M) p022b7.g.e(c3702e1.a(c10));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.M get() {
        return c(this.f38153a, this.f38154b.get());
    }
}
