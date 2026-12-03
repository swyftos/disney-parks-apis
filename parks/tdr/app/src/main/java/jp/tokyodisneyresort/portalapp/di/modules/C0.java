package jp.tokyodisneyresort.portalapp.di.modules;

import android.app.Application;

/* JADX INFO: compiled from: ApplicationModule_ProvideApplicationFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0 implements p015f7.d<Application> {
    private final C1677e0 a;

    public C0(C1677e0 c1677e0) {
        this.a = c1677e0;
    }

    public static C0 a(C1677e0 c1677e0) {
        return new C0(c1677e0);
    }

    public static Application c(C1677e0 c1677e0) {
        return (Application) p015f7.g.e(c1677e0.getApplication());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return c(this.a);
    }
}
