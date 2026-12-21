package U3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideLogGoOkHttpClientFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u implements p022b7.d<p221qb.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f11710b;

    public u(C1870e c1870e, p139k7.b<Context> bVar) {
        this.f11709a = c1870e;
        this.f11710b = bVar;
    }

    public static u a(C1870e c1870e, p139k7.b<Context> bVar) {
        return new u(c1870e, bVar);
    }

    public static p221qb.z c(C1870e c1870e, Context context) {
        return (p221qb.z) p022b7.g.e(c1870e.p(context));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p221qb.z get() {
        return c(this.f11709a, this.f11710b.get());
    }
}
