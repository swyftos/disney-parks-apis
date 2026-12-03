package V3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideOneIDSharedPreferencesFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z implements f7.d<X3.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4698b;

    public z(C0718e c0718e, o7.b<Context> bVar) {
        this.f4697a = c0718e;
        this.f4698b = bVar;
    }

    public static z a(C0718e c0718e, o7.b<Context> bVar) {
        return new z(c0718e, bVar);
    }

    public static X3.c c(C0718e c0718e, Context context) {
        return (X3.c) f7.g.e(c0718e.u(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public X3.c get() {
        return c(this.f4697a, (Context) this.f4698b.get());
    }
}
