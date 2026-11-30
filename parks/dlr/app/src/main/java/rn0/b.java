package rn0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class b implements c {
    private double a;
    private double b;
    private double c;

    public b(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    @Override // rn0.c
    public double a(int i, double d) {
        double dPow;
        if (d == 0.0d) {
            return -1.0d;
        }
        sn0.e.a("CurveFittedDistanceCalculator", "calculating distance based on mRssi of %s and txPower of %s", Double.valueOf(d), Integer.valueOf(i));
        double d2 = (d * 1.0d) / ((double) i);
        if (d2 < 1.0d) {
            dPow = Math.pow(d2, 10.0d);
        } else {
            dPow = this.c + (this.a * Math.pow(d2, this.b));
        }
        sn0.e.a("CurveFittedDistanceCalculator", "avg mRssi: %s distance: %s", Double.valueOf(d), Double.valueOf(dPow));
        return dPow;
    }
}
