package c4;

/* JADX INFO: loaded from: classes.dex */
public class i extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f10394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f10395e;

    i(String str) {
        this.f10339a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f10394d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i6 = iIndexOf2 + 1;
        this.f10395e = Double.parseDouble(str.substring(i6, str.indexOf(44, i6)).trim());
    }

    private double d(double d6) {
        double d7 = this.f10395e;
        if (d6 < d7) {
            double d8 = this.f10394d;
            return ((d8 * d7) * d7) / ((((d7 - d6) * d8) + d6) * ((d8 * (d7 - d6)) + d6));
        }
        double d9 = this.f10394d;
        return (((d7 - 1.0d) * d9) * (d7 - 1.0d)) / (((((-d9) * (d7 - d6)) - d6) + 1.0d) * ((((-d9) * (d7 - d6)) - d6) + 1.0d));
    }

    private double e(double d6) {
        double d7 = this.f10395e;
        return d6 < d7 ? (d7 * d6) / (d6 + (this.f10394d * (d7 - d6))) : ((1.0d - d7) * (d6 - 1.0d)) / ((1.0d - d6) - (this.f10394d * (d7 - d6)));
    }

    @Override // c4.c
    public double a(double d6) {
        return e(d6);
    }

    @Override // c4.c
    public double b(double d6) {
        return d(d6);
    }
}
