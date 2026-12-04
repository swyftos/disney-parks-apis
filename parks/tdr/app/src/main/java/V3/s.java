package V3;

import com.disney.id.android.InterfaceC1133m;

/* JADX INFO: compiled from: OneIDModule_ProvideInitializationCallbackHolderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s implements f7.d<InterfaceC1133m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4685a;

    public s(C0718e c0718e) {
        this.f4685a = c0718e;
    }

    public static s a(C0718e c0718e) {
        return new s(c0718e);
    }

    public static InterfaceC1133m c(C0718e c0718e) {
        return (InterfaceC1133m) f7.g.e(c0718e.n());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1133m get() {
        return c(this.f4685a);
    }
}
