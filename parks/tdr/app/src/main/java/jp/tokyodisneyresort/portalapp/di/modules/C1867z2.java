package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoginModule_ProvideLoginScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1867z2 implements p015f7.d<x8.t1> {
    private final C1858y2 a;

    public C1867z2(C1858y2 c1858y2) {
        this.a = c1858y2;
    }

    public static C1867z2 a(C1858y2 c1858y2) {
        return new C1867z2(c1858y2);
    }

    public static x8.t1 c(C1858y2 c1858y2) {
        return (x8.t1) p015f7.g.e(c1858y2.a());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.t1 get() {
        return c(this.a);
    }
}
