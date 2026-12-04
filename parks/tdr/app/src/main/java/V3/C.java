package V3;

import com.disney.id.android.W;

/* JADX INFO: compiled from: OneIDModule_ProvideSCALPBundleFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C implements f7.d<W> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4618a;

    public C(C0718e c0718e) {
        this.f4618a = c0718e;
    }

    public static C a(C0718e c0718e) {
        return new C(c0718e);
    }

    public static W c(C0718e c0718e) {
        return (W) f7.g.e(c0718e.x());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public W get() {
        return c(this.f4618a);
    }
}
