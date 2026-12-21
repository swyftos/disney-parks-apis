package jp.tokyodisneyresort.portalapp.di.modules;

import android.app.Application;

/* JADX INFO: compiled from: ApplicationModule_ProvideApplicationFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E0 implements p022b7.d<Application> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3701e0 f37824a;

    public E0(C3701e0 c3701e0) {
        this.f37824a = c3701e0;
    }

    public static E0 a(C3701e0 c3701e0) {
        return new E0(c3701e0);
    }

    public static Application c(C3701e0 c3701e0) {
        return (Application) p022b7.g.e(c3701e0.getApplication());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return c(this.f37824a);
    }
}
