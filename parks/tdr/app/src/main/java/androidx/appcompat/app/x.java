package androidx.appcompat.app;

/* JADX INFO: compiled from: TwilightCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static x f6140d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6143c;

    x() {
    }

    static x b() {
        if (f6140d == null) {
            f6140d = new x();
        }
        return f6140d;
    }

    public void a(long j5, double d5, double d6) {
        float f5 = (j5 - 946728000000L) / 8.64E7f;
        float f6 = (0.01720197f * f5) + 6.24006f;
        double d7 = f6;
        double dSin = (Math.sin(d7) * 0.03341960161924362d) + d7 + (Math.sin(2.0f * f6) * 3.4906598739326E-4d) + (Math.sin(f6 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d8 = (-d6) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f5 - 9.0E-4f)) - d8) + 9.0E-4f)) + d8 + (Math.sin(d7) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d9 = 0.01745329238474369d * d5;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d9) * Math.sin(dAsin))) / (Math.cos(d9) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f6143c = 1;
            this.f6141a = -1L;
            this.f6142b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f6143c = 0;
                this.f6141a = -1L;
                this.f6142b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f6141a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f6142b = jRound;
            if (jRound >= j5 || this.f6141a <= j5) {
                this.f6143c = 1;
            } else {
                this.f6143c = 0;
            }
        }
    }
}
