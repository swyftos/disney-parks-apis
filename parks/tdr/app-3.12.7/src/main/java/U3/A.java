package U3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideOneIDWebViewFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class A implements p022b7.d<com.disney.id.android.lightbox.r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f11637b;

    public A(C1870e c1870e, p139k7.b<Context> bVar) {
        this.f11636a = c1870e;
        this.f11637b = bVar;
    }

    public static A a(C1870e c1870e, p139k7.b<Context> bVar) {
        return new A(c1870e, bVar);
    }

    public static com.disney.id.android.lightbox.r c(C1870e c1870e, Context context) {
        return (com.disney.id.android.lightbox.r) p022b7.g.e(c1870e.v(context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.id.android.lightbox.r get() {
        return c(this.f11636a, this.f11637b.get());
    }
}
