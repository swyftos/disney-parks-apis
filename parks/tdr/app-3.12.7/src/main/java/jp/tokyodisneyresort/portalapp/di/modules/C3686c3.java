package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MessageListScreenModule_ProvideMessageListScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3686c3 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3668a3 f38124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38125b;

    public C3686c3(C3668a3 c3668a3, p139k7.b<p283v8.d> bVar) {
        this.f38124a = c3668a3;
        this.f38125b = bVar;
    }

    public static C3686c3 a(C3668a3 c3668a3, p139k7.b<p283v8.d> bVar) {
        return new C3686c3(c3668a3, bVar);
    }

    public static androidx.p013lifecycle.I c(C3668a3 c3668a3, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(c3668a3.b(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38124a, this.f38125b.get());
    }
}
