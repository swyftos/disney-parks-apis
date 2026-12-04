package V3;

import com.disney.id.android.InterfaceC1123h;

/* JADX INFO: compiled from: OneIDModule_ProvideConnectivityFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k implements f7.d<InterfaceC1123h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4669a;

    public k(C0718e c0718e) {
        this.f4669a = c0718e;
    }

    public static k a(C0718e c0718e) {
        return new k(c0718e);
    }

    public static InterfaceC1123h c(C0718e c0718e) {
        return (InterfaceC1123h) f7.g.e(c0718e.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1123h get() {
        return c(this.f4669a);
    }
}
