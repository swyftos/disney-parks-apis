package N3;

/* JADX INFO: compiled from: RequestOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends a<i> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static i f3218A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static i f3219B;

    public static i C0(Class<?> cls) {
        return new i().g(cls);
    }

    public static i D0(p126z3.a aVar) {
        return new i().j(aVar);
    }

    public static i E0(p116x3.e eVar) {
        return new i().r0(eVar);
    }

    public static i F0(boolean z4) {
        if (z4) {
            if (f3218A == null) {
                f3218A = new i().t0(true).d();
            }
            return f3218A;
        }
        if (f3219B == null) {
            f3219B = new i().t0(false).d();
        }
        return f3219B;
    }

    @Override // N3.a
    public boolean equals(Object obj) {
        return (obj instanceof i) && super.equals(obj);
    }

    @Override // N3.a
    public int hashCode() {
        return super.hashCode();
    }
}
