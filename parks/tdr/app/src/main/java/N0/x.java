package N0;

/* JADX INFO: compiled from: Size.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f3130c = new x(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f3131d = new x(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3133b;

    public x(int i5, int i6) {
        C0574a.a((i5 == -1 || i5 >= 0) && (i6 == -1 || i6 >= 0));
        this.f3132a = i5;
        this.f3133b = i6;
    }

    public int a() {
        return this.f3133b;
    }

    public int b() {
        return this.f3132a;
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
            if (this.f3132a == xVar.f3132a && this.f3133b == xVar.f3133b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = this.f3133b;
        int i6 = this.f3132a;
        return ((i6 >>> 16) | (i6 << 16)) ^ i5;
    }

    public String toString() {
        return this.f3132a + "x" + this.f3133b;
    }
}
