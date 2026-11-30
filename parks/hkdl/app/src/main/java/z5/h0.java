package z5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h0 f24784c = new h0(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h0 f24785d = new h0(0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24786e = t0.F0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24787f = t0.F0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24789b;

    public h0(int i6, int i7) {
        com.google.common.base.p.d((i6 == -1 || i6 >= 0) && (i7 == -1 || i7 >= 0));
        this.f24788a = i6;
        this.f24789b = i7;
    }

    public int a() {
        return this.f24789b;
    }

    public int b() {
        return this.f24788a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (this.f24788a == h0Var.f24788a && this.f24789b == h0Var.f24789b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6 = this.f24789b;
        int i7 = this.f24788a;
        return ((i7 >>> 16) | (i7 << 16)) ^ i6;
    }

    public String toString() {
        return this.f24788a + "x" + this.f24789b;
    }
}
