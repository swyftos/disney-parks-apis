package U3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideContextFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l implements p022b7.d<Context> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11691a;

    public l(C1870e c1870e) {
        this.f11691a = c1870e;
    }

    public static l a(C1870e c1870e) {
        return new l(c1870e);
    }

    public static Context c(C1870e c1870e) {
        return (Context) p022b7.g.e(c1870e.g());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.f11691a);
    }
}
