package J0;

import M0.C1466a;

/* JADX INFO: compiled from: PlaybackParameters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f3777d = new z(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3778e = M0.G.y0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3779f = M0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3782c;

    public z(float f10) {
        this(f10, 1.0f);
    }

    public long a(long j10) {
        return j10 * ((long) this.f3782c);
    }

    public z b(float f10) {
        return new z(f10, this.f3781b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            z zVar = (z) obj;
            if (this.f3780a == zVar.f3780a && this.f3781b == zVar.f3781b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f3780a)) * 31) + Float.floatToRawIntBits(this.f3781b);
    }

    public String toString() {
        return M0.G.F("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f3780a), Float.valueOf(this.f3781b));
    }

    public z(float f10, float f11) {
        C1466a.a(f10 > 0.0f);
        C1466a.a(f11 > 0.0f);
        this.f3780a = f10;
        this.f3781b = f11;
        this.f3782c = Math.round(f10 * 1000.0f);
    }
}
