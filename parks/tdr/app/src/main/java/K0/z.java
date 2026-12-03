package K0;

import N0.C0574a;

/* JADX INFO: compiled from: PlaybackParameters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f2222d = new z(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2223e = N0.G.y0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2224f = N0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2227c;

    public z(float f5) {
        this(f5, 1.0f);
    }

    public long a(long j5) {
        return j5 * ((long) this.f2227c);
    }

    public z b(float f5) {
        return new z(f5, this.f2226b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            z zVar = (z) obj;
            if (this.f2225a == zVar.f2225a && this.f2226b == zVar.f2226b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f2225a)) * 31) + Float.floatToRawIntBits(this.f2226b);
    }

    public String toString() {
        return N0.G.F("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f2225a), Float.valueOf(this.f2226b));
    }

    public z(float f5, float f6) {
        C0574a.a(f5 > 0.0f);
        C0574a.a(f6 > 0.0f);
        this.f2225a = f5;
        this.f2226b = f6;
        this.f2227c = Math.round(f5 * 1000.0f);
    }
}
