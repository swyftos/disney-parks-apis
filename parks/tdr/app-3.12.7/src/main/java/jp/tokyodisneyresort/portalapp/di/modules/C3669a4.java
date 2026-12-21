package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NicknameChangeScreenModule_ProvideNicknameChangeScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3669a4 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X3 f38100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38101b;

    public C3669a4(X3 x10, p139k7.b<p283v8.d> bVar) {
        this.f38100a = x10;
        this.f38101b = bVar;
    }

    public static C3669a4 a(X3 x10, p139k7.b<p283v8.d> bVar) {
        return new C3669a4(x10, bVar);
    }

    public static androidx.p013lifecycle.I c(X3 x10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(x10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38100a, this.f38101b.get());
    }
}
