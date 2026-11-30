package c4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static c f10106b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String[] f10107c = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f10108a = "identity";

    static class a extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static double f10109h = 0.01d;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static double f10110i = 1.0E-4d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f10111d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f10112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f10113f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f10114g;

        a(String str) {
            this.f10108a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f10111d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i6 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i6);
            this.f10112e = Double.parseDouble(str.substring(i6, iIndexOf3).trim());
            int i7 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i7);
            this.f10113f = Double.parseDouble(str.substring(i7, iIndexOf4).trim());
            int i8 = iIndexOf4 + 1;
            this.f10114g = Double.parseDouble(str.substring(i8, str.indexOf(41, i8)).trim());
        }

        private double d(double d6) {
            double d7 = 1.0d - d6;
            double d8 = 3.0d * d7;
            return (this.f10111d * d7 * d8 * d6) + (this.f10113f * d8 * d6 * d6) + (d6 * d6 * d6);
        }

        private double e(double d6) {
            double d7 = 1.0d - d6;
            double d8 = 3.0d * d7;
            return (this.f10112e * d7 * d8 * d6) + (this.f10114g * d8 * d6 * d6) + (d6 * d6 * d6);
        }

        @Override // c4.c
        public double a(double d6) {
            if (d6 <= 0.0d) {
                return 0.0d;
            }
            if (d6 >= 1.0d) {
                return 1.0d;
            }
            double d7 = 0.5d;
            double d8 = 0.5d;
            while (d7 > f10109h) {
                d7 *= 0.5d;
                d8 = d(d8) < d6 ? d8 + d7 : d8 - d7;
            }
            double d9 = d8 - d7;
            double d10 = d(d9);
            double d11 = d8 + d7;
            double d12 = d(d11);
            double dE = e(d9);
            return (((e(d11) - dE) * (d6 - d10)) / (d12 - d10)) + dE;
        }

        @Override // c4.c
        public double b(double d6) {
            double d7 = 0.5d;
            double d8 = 0.5d;
            while (d7 > f10110i) {
                d7 *= 0.5d;
                d8 = d(d8) < d6 ? d8 + d7 : d8 - d7;
            }
            double d9 = d8 - d7;
            double d10 = d8 + d7;
            return (e(d10) - e(d9)) / (d(d10) - d(d9));
        }
    }

    public static c c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new l(str);
        }
        if (str.startsWith("Schlick")) {
            return new i(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f10107c));
                return f10106b;
        }
    }

    public double a(double d6) {
        return d6;
    }

    public double b(double d6) {
        return 1.0d;
    }

    public String toString() {
        return this.f10108a;
    }
}
