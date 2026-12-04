package V3;

import com.disney.id.android.InterfaceC1117b;

/* JADX INFO: renamed from: V3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBiometricSupportFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0719f implements f7.d<InterfaceC1117b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4661a;

    public C0719f(C0718e c0718e) {
        this.f4661a = c0718e;
    }

    public static C0719f a(C0718e c0718e) {
        return new C0719f(c0718e);
    }

    public static InterfaceC1117b c(C0718e c0718e) {
        return (InterfaceC1117b) f7.g.e(c0718e.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1117b get() {
        return c(this.f4661a);
    }
}
