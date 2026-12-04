package V3;

/* JADX INFO: renamed from: V3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBundlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0720g implements f7.d<Xa.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4662a;

    public C0720g(C0718e c0718e) {
        this.f4662a = c0718e;
    }

    public static C0720g a(C0718e c0718e) {
        return new C0720g(c0718e);
    }

    public static Xa.a c(C0718e c0718e) {
        return (Xa.a) f7.g.e(c0718e.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Xa.a get() {
        return c(this.f4662a);
    }
}
