package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhotoScreenModule_ProvidePhotoScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3670a5 implements p022b7.d<androidx.p013lifecycle.I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K4 f38102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p283v8.d> f38103b;

    public C3670a5(K4 k10, p139k7.b<p283v8.d> bVar) {
        this.f38102a = k10;
        this.f38103b = bVar;
    }

    public static C3670a5 a(K4 k10, p139k7.b<p283v8.d> bVar) {
        return new C3670a5(k10, bVar);
    }

    public static androidx.p013lifecycle.I c(K4 k10, p283v8.d dVar) {
        return (androidx.p013lifecycle.I) p022b7.g.e(k10.c(dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.p013lifecycle.I get() {
        return c(this.f38102a, this.f38103b.get());
    }
}
