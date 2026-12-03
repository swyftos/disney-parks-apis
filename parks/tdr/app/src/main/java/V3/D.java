package V3;

import com.disney.id.android.X;

/* JADX INFO: compiled from: OneIDModule_ProvideSCALPConfigHandlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class D implements f7.d<X> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4619a;

    public D(C0718e c0718e) {
        this.f4619a = c0718e;
    }

    public static D a(C0718e c0718e) {
        return new D(c0718e);
    }

    public static X c(C0718e c0718e) {
        return (X) f7.g.e(c0718e.y());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public X get() {
        return c(this.f4619a);
    }
}
