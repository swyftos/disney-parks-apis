package jp.tokyodisneyresort.portalapp.di.modules;

import android.app.Application;
import android.content.Context;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideContextFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1758n0 implements p015f7.d<Context> {
    private final p042o7.b<Application> a;

    public C1758n0(p042o7.b<Application> bVar) {
        this.a = bVar;
    }

    public static C1758n0 a(p042o7.b<Application> bVar) {
        return new C1758n0(bVar);
    }

    public static Context c(Application application) {
        return (Context) p015f7.g.e(C1677e0.INSTANCE.i(application));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.a.get());
    }
}
