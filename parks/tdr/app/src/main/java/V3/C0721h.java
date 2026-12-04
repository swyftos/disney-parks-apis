package V3;

import android.content.Context;

/* JADX INFO: renamed from: V3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBundlerOkHttpClientFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0721h implements f7.d<qb.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<X3.c> f4665c;

    public C0721h(C0718e c0718e, o7.b<Context> bVar, o7.b<X3.c> bVar2) {
        this.f4663a = c0718e;
        this.f4664b = bVar;
        this.f4665c = bVar2;
    }

    public static C0721h a(C0718e c0718e, o7.b<Context> bVar, o7.b<X3.c> bVar2) {
        return new C0721h(c0718e, bVar, bVar2);
    }

    public static qb.z c(C0718e c0718e, Context context, X3.c cVar) {
        return (qb.z) f7.g.e(c0718e.c(context, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qb.z get() {
        return c(this.f4663a, (Context) this.f4664b.get(), (X3.c) this.f4665c.get());
    }
}
