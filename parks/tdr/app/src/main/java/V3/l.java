package V3;

import android.content.Context;

/* JADX INFO: compiled from: OneIDModule_ProvideContextFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l implements f7.d<Context> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4670a;

    public l(C0718e c0718e) {
        this.f4670a = c0718e;
    }

    public static l a(C0718e c0718e) {
        return new l(c0718e);
    }

    public static Context c(C0718e c0718e) {
        return (Context) f7.g.e(c0718e.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.f4670a);
    }
}
