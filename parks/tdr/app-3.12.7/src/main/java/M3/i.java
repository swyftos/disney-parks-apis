package M3;

/* JADX INFO: compiled from: RequestOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i extends a<i> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static i f7565A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static i f7566B;

    public static i C0(Class<?> cls) {
        return new i().g(cls);
    }

    public static i D0(p317y3.a aVar) {
        return new i().j(aVar);
    }

    public static i E0(p291w3.e eVar) {
        return new i().r0(eVar);
    }

    public static i F0(boolean z10) {
        if (z10) {
            if (f7565A == null) {
                f7565A = new i().t0(true).d();
            }
            return f7565A;
        }
        if (f7566B == null) {
            f7566B = new i().t0(false).d();
        }
        return f7566B;
    }

    @Override // M3.a
    public boolean equals(Object obj) {
        return (obj instanceof i) && super.equals(obj);
    }

    @Override // M3.a
    public int hashCode() {
        return super.hashCode();
    }
}
