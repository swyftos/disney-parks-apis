package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MessageDetailScreenModule_ProvideMessageDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X2 implements p015f7.d<androidx.lifecycle.I> {
    private final V2 a;
    private final p042o7.b<w8.d> b;

    public X2(V2 v2, p042o7.b<w8.d> bVar) {
        this.a = v2;
        this.b = bVar;
    }

    public static X2 a(V2 v2, p042o7.b<w8.d> bVar) {
        return new X2(v2, bVar);
    }

    public static androidx.lifecycle.I c(V2 v2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(v2.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
