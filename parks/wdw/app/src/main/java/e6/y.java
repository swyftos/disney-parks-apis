package e6;

import h6.q0;

/* JADX INFO: loaded from: classes13.dex */
public final class y {
    public static final y d = new y(1.0f);
    private static final String e = q0.F0(0);
    private static final String f = q0.F0(1);
    public final float a;
    public final float b;
    private final int c;

    public y(float f2) {
        this(f2, 1.0f);
    }

    public long a(long j) {
        return j * ((long) this.c);
    }

    public y b(float f2) {
        return new y(f2, this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y.class == obj.getClass()) {
            y yVar = (y) obj;
            if (this.a == yVar.a && this.b == yVar.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.b);
    }

    public String toString() {
        return q0.G("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.a), Float.valueOf(this.b));
    }

    public y(float f2, float f3) {
        com.google.common.base.s.d(f2 > 0.0f);
        com.google.common.base.s.d(f3 > 0.0f);
        this.a = f2;
        this.b = f3;
        this.c = Math.round(f2 * 1000.0f);
    }
}
