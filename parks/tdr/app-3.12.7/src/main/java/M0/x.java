package M0;

/* JADX INFO: compiled from: Size.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f7477c = new x(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f7478d = new x(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7480b;

    public x(int i10, int i11) {
        C1466a.a((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f7479a = i10;
        this.f7480b = i11;
    }

    public int a() {
        return this.f7480b;
    }

    public int b() {
        return this.f7479a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f7479a == xVar.f7479a && this.f7480b == xVar.f7480b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f7480b;
        int i11 = this.f7479a;
        return ((i11 >>> 16) | (i11 << 16)) ^ i10;
    }

    public String toString() {
        return this.f7479a + "x" + this.f7480b;
    }
}
