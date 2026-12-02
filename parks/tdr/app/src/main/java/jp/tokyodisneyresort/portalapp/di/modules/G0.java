package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: AvatarSelectModule_ProvideAvatarSelectScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G0 implements p015f7.d<androidx.lifecycle.I> {
    private final D0 a;
    private final p042o7.b<w8.d> b;

    public G0(D0 d0, p042o7.b<w8.d> bVar) {
        this.a = d0;
        this.b = bVar;
    }

    public static G0 a(D0 d0, p042o7.b<w8.d> bVar) {
        return new G0(d0, bVar);
    }

    public static androidx.lifecycle.I c(D0 d0, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(d0.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
