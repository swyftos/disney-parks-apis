package V3;

import com.disney.id.android.InterfaceC1121f;

/* JADX INFO: compiled from: OneIDModule_ProvideConfigHandlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j implements f7.d<InterfaceC1121f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4668a;

    public j(C0718e c0718e) {
        this.f4668a = c0718e;
    }

    public static j a(C0718e c0718e) {
        return new j(c0718e);
    }

    public static InterfaceC1121f c(C0718e c0718e) {
        return (InterfaceC1121f) f7.g.e(c0718e.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1121f get() {
        return c(this.f4668a);
    }
}
