package V3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideTrackerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class I implements f7.d<b4.n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<Context> f4624b;

    public I(C0718e c0718e, o7.b<Context> bVar) {
        this.f4623a = c0718e;
        this.f4624b = bVar;
    }

    public static I a(C0718e c0718e, o7.b<Context> bVar) {
        return new I(c0718e, bVar);
    }

    public static b4.n c(C0718e c0718e, Context context) {
        return (b4.n) f7.g.e(c0718e.D(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b4.n get() {
        return c(this.f4623a, (Context) this.f4624b.get());
    }
}
