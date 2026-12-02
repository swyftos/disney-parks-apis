package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TpsTicketSelectModule_ProvideTicketSelectScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E7 implements p015f7.d<androidx.lifecycle.I> {
    private final B7 a;
    private final p042o7.b<w8.d> b;

    public E7(B7 b9, p042o7.b<w8.d> bVar) {
        this.a = b9;
        this.b = bVar;
    }

    public static E7 a(B7 b9, p042o7.b<w8.d> bVar) {
        return new E7(b9, bVar);
    }

    public static androidx.lifecycle.I c(B7 b9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(b9.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
