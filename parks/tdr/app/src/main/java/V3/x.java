package V3;

/* JADX INFO: compiled from: OneIDModule_ProvideLoggerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x implements f7.d<Y3.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4695a;

    public x(C0718e c0718e) {
        this.f4695a = c0718e;
    }

    public static x a(C0718e c0718e) {
        return new x(c0718e);
    }

    public static Y3.a c(C0718e c0718e) {
        return (Y3.a) f7.g.e(c0718e.s());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Y3.a get() {
        return c(this.f4695a);
    }
}
