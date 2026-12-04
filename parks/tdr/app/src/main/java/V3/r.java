package V3;

import com.disney.id.android.InterfaceC1127l;

/* JADX INFO: compiled from: OneIDModule_ProvideHeadlessListenerHolderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r implements f7.d<InterfaceC1127l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4684a;

    public r(C0718e c0718e) {
        this.f4684a = c0718e;
    }

    public static r a(C0718e c0718e) {
        return new r(c0718e);
    }

    public static InterfaceC1127l c(C0718e c0718e) {
        return (InterfaceC1127l) f7.g.e(c0718e.m());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1127l get() {
        return c(this.f4684a);
    }
}
