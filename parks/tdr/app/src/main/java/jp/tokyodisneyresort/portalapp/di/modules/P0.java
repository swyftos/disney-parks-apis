package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: DebugSettingsScreenModule_ProvideDebugSettingsActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P0 implements p015f7.d<x8.x> {
    private final O0 a;

    public P0(O0 o0) {
        this.a = o0;
    }

    public static P0 a(O0 o0) {
        return new P0(o0);
    }

    public static x8.x c(O0 o0) {
        return (x8.x) p015f7.g.e(o0.a());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.x get() {
        return c(this.a);
    }
}
