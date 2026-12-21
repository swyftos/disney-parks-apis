package U3;

/* JADX INFO: compiled from: OneIDModule_ProvideLoggerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x implements p022b7.d<X3.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11716a;

    public x(C1870e c1870e) {
        this.f11716a = c1870e;
    }

    public static x a(C1870e c1870e) {
        return new x(c1870e);
    }

    public static X3.a c(C1870e c1870e) {
        return (X3.a) p022b7.g.e(c1870e.s());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public X3.a get() {
        return c(this.f11716a);
    }
}
