package V3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideLogGoOkHttpClientFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u implements f7.d<qb.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4689b;

    public u(C0718e c0718e, o7.b<Context> bVar) {
        this.f4688a = c0718e;
        this.f4689b = bVar;
    }

    public static u a(C0718e c0718e, o7.b<Context> bVar) {
        return new u(c0718e, bVar);
    }

    public static qb.z c(C0718e c0718e, Context context) {
        return (qb.z) f7.g.e(c0718e.p(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qb.z get() {
        return c(this.f4688a, (Context) this.f4689b.get());
    }
}
