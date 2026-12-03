package V3;

import com.disney.id.android.InterfaceC1134n;

/* JADX INFO: compiled from: OneIDModule_ProvideMigrationHandlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y implements f7.d<InterfaceC1134n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4696a;

    public y(C0718e c0718e) {
        this.f4696a = c0718e;
    }

    public static y a(C0718e c0718e) {
        return new y(c0718e);
    }

    public static InterfaceC1134n c(C0718e c0718e) {
        return (InterfaceC1134n) f7.g.e(c0718e.t());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1134n get() {
        return c(this.f4696a);
    }
}
