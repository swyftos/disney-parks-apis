package V3;

import com.disney.id.android.Z;

/* JADX INFO: compiled from: OneIDModule_ProvideSWIDFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class F implements f7.d<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4621a;

    public F(C0718e c0718e) {
        this.f4621a = c0718e;
    }

    public static F a(C0718e c0718e) {
        return new F(c0718e);
    }

    public static Z c(C0718e c0718e) {
        return (Z) f7.g.e(c0718e.A());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Z get() {
        return c(this.f4621a);
    }
}
