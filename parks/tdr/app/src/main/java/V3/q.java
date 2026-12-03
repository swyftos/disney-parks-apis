package V3;

import com.disney.id.android.InterfaceC1126k;

/* JADX INFO: compiled from: OneIDModule_ProvideGuestFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q implements f7.d<InterfaceC1126k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4683a;

    public q(C0718e c0718e) {
        this.f4683a = c0718e;
    }

    public static q a(C0718e c0718e) {
        return new q(c0718e);
    }

    public static InterfaceC1126k c(C0718e c0718e) {
        return (InterfaceC1126k) f7.g.e(c0718e.l());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1126k get() {
        return c(this.f4683a);
    }
}
