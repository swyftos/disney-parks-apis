package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NicknameChangeScreenModule_ProvideNicknameChangeScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y3 implements p015f7.d<androidx.lifecycle.I> {
    private final V3 a;
    private final p042o7.b<w8.d> b;

    public Y3(V3 v3, p042o7.b<w8.d> bVar) {
        this.a = v3;
        this.b = bVar;
    }

    public static Y3 a(V3 v3, p042o7.b<w8.d> bVar) {
        return new Y3(v3, bVar);
    }

    public static androidx.lifecycle.I c(V3 v3, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(v3.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
