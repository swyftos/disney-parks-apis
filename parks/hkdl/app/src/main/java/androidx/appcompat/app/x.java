package androidx.appcompat.app;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static x f1127d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1130c;

    x() {
    }

    static x b() {
        if (f1127d == null) {
            f1127d = new x();
        }
        return f1127d;
    }

    public void a(long j6, double d7, double d8) {
        float f6 = (j6 - 946728000000L) / 8.64E7f;
        float f7 = (0.01720197f * f6) + 6.24006f;
        double d9 = f7;
        double dSin = (Math.sin(d9) * 0.03341960161924362d) + d9 + (Math.sin(2.0f * f7) * 3.4906598739326E-4d) + (Math.sin(f7 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d10 = (-d8) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f6 - 9.0E-4f)) - d10) + 9.0E-4f)) + d10 + (Math.sin(d9) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d11 = 0.01745329238474369d * d7;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d11) * Math.sin(dAsin))) / (Math.cos(d11) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f1130c = 1;
            this.f1128a = -1L;
            this.f1129b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f1130c = 0;
                this.f1128a = -1L;
                this.f1129b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f1128a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f1129b = jRound;
            if (jRound >= j6 || this.f1128a <= j6) {
                this.f1130c = 1;
            } else {
                this.f1130c = 0;
            }
        }
    }
}
