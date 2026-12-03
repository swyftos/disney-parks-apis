package V3;

import com.disney.id.android.Y;

/* JADX INFO: compiled from: OneIDModule_ProvideSCALPControllerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class E implements f7.d<Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4620a;

    public E(C0718e c0718e) {
        this.f4620a = c0718e;
    }

    public static E a(C0718e c0718e) {
        return new E(c0718e);
    }

    public static Y c(C0718e c0718e) {
        return (Y) f7.g.e(c0718e.z());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Y get() {
        return c(this.f4620a);
    }
}
