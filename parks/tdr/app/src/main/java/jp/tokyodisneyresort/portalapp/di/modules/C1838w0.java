package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideNewsActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1838w0 implements p015f7.d<x8.R2> {
    private final p042o7.b<d8.i> a;

    public C1838w0(p042o7.b<d8.i> bVar) {
        this.a = bVar;
    }

    public static C1838w0 a(p042o7.b<d8.i> bVar) {
        return new C1838w0(bVar);
    }

    public static x8.R2 c(d8.i iVar) {
        return (x8.R2) p015f7.g.e(C1677e0.INSTANCE.r(iVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.R2 get() {
        return c(this.a.get());
    }
}
