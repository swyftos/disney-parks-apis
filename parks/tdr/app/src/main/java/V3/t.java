package V3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideLocalStorageFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t implements f7.d<X3.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4687b;

    public t(C0718e c0718e, o7.b<Context> bVar) {
        this.f4686a = c0718e;
        this.f4687b = bVar;
    }

    public static t a(C0718e c0718e, o7.b<Context> bVar) {
        return new t(c0718e, bVar);
    }

    public static X3.d c(C0718e c0718e, Context context) {
        return (X3.d) f7.g.e(c0718e.o(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public X3.d get() {
        return c(this.f4686a, (Context) this.f4687b.get());
    }
}
