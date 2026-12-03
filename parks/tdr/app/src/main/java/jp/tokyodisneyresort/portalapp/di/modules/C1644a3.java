package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MessageListScreenModule_ProvideMessageListScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1644a3 implements p015f7.d<androidx.lifecycle.I> {
    private final Y2 a;
    private final p042o7.b<w8.d> b;

    public C1644a3(Y2 y2, p042o7.b<w8.d> bVar) {
        this.a = y2;
        this.b = bVar;
    }

    public static C1644a3 a(Y2 y2, p042o7.b<w8.d> bVar) {
        return new C1644a3(y2, bVar);
    }

    public static androidx.lifecycle.I c(Y2 y2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(y2.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
