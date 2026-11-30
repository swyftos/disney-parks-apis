package y3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f23915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f23916e;

    i(String str) {
        this.f23860a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f23915d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i6 = iIndexOf2 + 1;
        this.f23916e = Double.parseDouble(str.substring(i6, str.indexOf(44, i6)).trim());
    }

    private double d(double d7) {
        double d8 = this.f23916e;
        if (d7 < d8) {
            double d9 = this.f23915d;
            return ((d9 * d8) * d8) / ((((d8 - d7) * d9) + d7) * ((d9 * (d8 - d7)) + d7));
        }
        double d10 = this.f23915d;
        return (((d8 - 1.0d) * d10) * (d8 - 1.0d)) / (((((-d10) * (d8 - d7)) - d7) + 1.0d) * ((((-d10) * (d8 - d7)) - d7) + 1.0d));
    }

    private double e(double d7) {
        double d8 = this.f23916e;
        return d7 < d8 ? (d8 * d7) / (d7 + (this.f23915d * (d8 - d7))) : ((1.0d - d8) * (d7 - 1.0d)) / ((1.0d - d7) - (this.f23915d * (d8 - d7)));
    }

    @Override // y3.c
    public double a(double d7) {
        return e(d7);
    }

    @Override // y3.c
    public double b(double d7) {
        return d(d7);
    }
}
