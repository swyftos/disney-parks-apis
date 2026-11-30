package x5;

import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m0 f23163e = new m0(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f23164f = t0.F0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f23165g = t0.F0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f23166h = t0.F0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final int f23169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23170d;

    public m0(int i6, int i7) {
        this(i6, i7, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (this.f23167a == m0Var.f23167a && this.f23168b == m0Var.f23168b && this.f23170d == m0Var.f23170d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((217 + this.f23167a) * 31) + this.f23168b) * 31) + Float.floatToRawIntBits(this.f23170d);
    }

    public m0(int i6, int i7, float f6) {
        this.f23167a = i6;
        this.f23168b = i7;
        this.f23169c = 0;
        this.f23170d = f6;
    }
}
