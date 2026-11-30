package x5;

import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f23417d = new y(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f23418e = t0.F0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f23419f = t0.F0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23422c;

    public y(float f6) {
        this(f6, 1.0f);
    }

    public long a(long j6) {
        return j6 * ((long) this.f23422c);
    }

    public y b(float f6) {
        return new y(f6, this.f23421b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y.class == obj.getClass()) {
            y yVar = (y) obj;
            if (this.f23420a == yVar.f23420a && this.f23421b == yVar.f23421b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f23420a)) * 31) + Float.floatToRawIntBits(this.f23421b);
    }

    public String toString() {
        return t0.G("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f23420a), Float.valueOf(this.f23421b));
    }

    public y(float f6, float f7) {
        com.google.common.base.p.d(f6 > 0.0f);
        com.google.common.base.p.d(f7 > 0.0f);
        this.f23420a = f6;
        this.f23421b = f7;
        this.f23422c = Math.round(f6 * 1000.0f);
    }
}
