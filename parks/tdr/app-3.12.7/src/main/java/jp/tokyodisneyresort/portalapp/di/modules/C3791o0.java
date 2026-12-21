package jp.tokyodisneyresort.portalapp.di.modules;

import android.app.Application;
import android.content.Context;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideContextFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3791o0 implements p022b7.d<Context> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Application> f38220a;

    public C3791o0(p139k7.b<Application> bVar) {
        this.f38220a = bVar;
    }

    public static C3791o0 a(p139k7.b<Application> bVar) {
        return new C3791o0(bVar);
    }

    public static Context c(Application application) {
        return (Context) p022b7.g.e(C3701e0.INSTANCE.j(application));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.f38220a.get());
    }
}
