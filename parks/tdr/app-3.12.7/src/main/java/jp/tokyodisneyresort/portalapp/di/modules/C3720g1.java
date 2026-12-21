package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoModule_ProvideEntryRequestInfoScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3720g1 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3702e1 f38162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38163b;

    public C3720g1(C3702e1 c3702e1, p139k7.b<p283v8.d> bVar) {
        this.f38162a = c3702e1;
        this.f38163b = bVar;
    }

    public static C3720g1 a(C3702e1 c3702e1, p139k7.b<p283v8.d> bVar) {
        return new C3720g1(c3702e1, bVar);
    }

    public static androidx.p013lifecycle.I c(C3702e1 c3702e1, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3702e1.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38162a, this.f38163b.get());
    }
}
