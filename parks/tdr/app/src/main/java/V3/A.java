package V3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideOneIDWebViewFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class A implements f7.d<com.disney.id.android.lightbox.r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4616b;

    public A(C0718e c0718e, o7.b<Context> bVar) {
        this.f4615a = c0718e;
        this.f4616b = bVar;
    }

    public static A a(C0718e c0718e, o7.b<Context> bVar) {
        return new A(c0718e, bVar);
    }

    public static com.disney.id.android.lightbox.r c(C0718e c0718e, Context context) {
        return (com.disney.id.android.lightbox.r) f7.g.e(c0718e.v(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.id.android.lightbox.r get() {
        return c(this.f4615a, (Context) this.f4616b.get());
    }
}
