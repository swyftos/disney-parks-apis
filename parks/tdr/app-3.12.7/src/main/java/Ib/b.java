package Ib;

/* JADX INFO: compiled from: CurveFittedDistanceCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f3051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f3052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f3053c;

    public b(double d10, double d11, double d12) {
        this.f3051a = d10;
        this.f3052b = d11;
        this.f3053c = d12;
    }

    @Override // Ib.c
    public double a(int i10, double d10) {
        double dPow;
        if (d10 == 0.0d) {
            return -1.0d;
        }
        Jb.d.a("CurveFittedDistanceCalculator", "calculating distance based on mRssi of %s and txPower of %s", Double.valueOf(d10), Integer.valueOf(i10));
        double d11 = (d10 * 1.0d) / ((double) i10);
        if (d11 < 1.0d) {
            dPow = Math.pow(d11, 10.0d);
        } else {
            dPow = this.f3053c + (this.f3051a * Math.pow(d11, this.f3052b));
        }
        Jb.d.a("CurveFittedDistanceCalculator", "avg mRssi: %s distance: %s", Double.valueOf(d10), Double.valueOf(dPow));
        return dPow;
    }
}
