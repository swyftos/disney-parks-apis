package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: DebugSettingsScreenModule_ProvideDebugSettingsScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T0 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q0 f38001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38002b;

    public T0(Q0 q10, p139k7.b<p283v8.d> bVar) {
        this.f38001a = q10;
        this.f38002b = bVar;
    }

    public static T0 a(Q0 q10, p139k7.b<p283v8.d> bVar) {
        return new T0(q10, bVar);
    }

    public static androidx.p013lifecycle.I c(Q0 q10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(q10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38001a, this.f38002b.get());
    }
}
