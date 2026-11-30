package c4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f10082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C0136a[] f10083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10084c = true;

    /* JADX INFO: renamed from: c4.a$a, reason: collision with other inner class name */
    private static class C0136a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static double[] f10085s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f10086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f10087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f10088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f10089d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f10090e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f10091f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f10092g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f10093h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f10094i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f10095j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f10096k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f10097l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f10098m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f10099n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f10100o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f10101p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f10102q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f10103r;

        C0136a(int i6, double d6, double d7, double d8, double d9, double d10, double d11) {
            this.f10103r = false;
            this.f10102q = i6 == 1;
            this.f10088c = d6;
            this.f10089d = d7;
            this.f10094i = 1.0d / (d7 - d6);
            if (3 == i6) {
                this.f10103r = true;
            }
            double d12 = d10 - d8;
            double d13 = d11 - d9;
            if (!this.f10103r && Math.abs(d12) >= 0.001d && Math.abs(d13) >= 0.001d) {
                this.f10086a = new double[101];
                boolean z5 = this.f10102q;
                this.f10095j = d12 * ((double) (z5 ? -1 : 1));
                this.f10096k = d13 * ((double) (z5 ? 1 : -1));
                this.f10097l = z5 ? d10 : d8;
                this.f10098m = z5 ? d9 : d11;
                a(d8, d9, d10, d11);
                this.f10099n = this.f10087b * this.f10094i;
                return;
            }
            this.f10103r = true;
            this.f10090e = d8;
            this.f10091f = d10;
            this.f10092g = d9;
            this.f10093h = d11;
            double dHypot = Math.hypot(d13, d12);
            this.f10087b = dHypot;
            this.f10099n = dHypot * this.f10094i;
            double d14 = this.f10089d;
            double d15 = this.f10088c;
            this.f10097l = d12 / (d14 - d15);
            this.f10098m = d13 / (d14 - d15);
        }

        private void a(double d6, double d7, double d8, double d9) {
            double d10 = d8 - d6;
            double d11 = d7 - d9;
            int i6 = 0;
            double dHypot = 0.0d;
            double d12 = 0.0d;
            double d13 = 0.0d;
            while (true) {
                double[] dArr = f10085s;
                if (i6 >= dArr.length) {
                    break;
                }
                int i7 = i6;
                double radians = Math.toRadians((((double) i6) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d10;
                double dCos = Math.cos(radians) * d11;
                if (i7 > 0) {
                    dHypot += Math.hypot(dSin - d12, dCos - d13);
                    f10085s[i7] = dHypot;
                }
                i6 = i7 + 1;
                d12 = dSin;
                d13 = dCos;
            }
            this.f10087b = dHypot;
            int i8 = 0;
            while (true) {
                double[] dArr2 = f10085s;
                if (i8 >= dArr2.length) {
                    break;
                }
                dArr2[i8] = dArr2[i8] / dHypot;
                i8++;
            }
            int i9 = 0;
            while (true) {
                double[] dArr3 = this.f10086a;
                if (i9 >= dArr3.length) {
                    return;
                }
                double length = ((double) i9) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(f10085s, length);
                if (iBinarySearch >= 0) {
                    this.f10086a[i9] = ((double) iBinarySearch) / ((double) (f10085s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f10086a[i9] = 0.0d;
                } else {
                    int i10 = -iBinarySearch;
                    int i11 = i10 - 2;
                    double[] dArr4 = f10085s;
                    double d14 = dArr4[i11];
                    this.f10086a[i9] = (((double) i11) + ((length - d14) / (dArr4[i10 - 1] - d14))) / ((double) (dArr4.length - 1));
                }
                i9++;
            }
        }

        double b() {
            double d6 = this.f10095j * this.f10101p;
            double dHypot = this.f10099n / Math.hypot(d6, (-this.f10096k) * this.f10100o);
            return this.f10102q ? (-d6) * dHypot : d6 * dHypot;
        }

        double c() {
            double d6 = this.f10095j * this.f10101p;
            double d7 = (-this.f10096k) * this.f10100o;
            double dHypot = this.f10099n / Math.hypot(d6, d7);
            return this.f10102q ? (-d7) * dHypot : d7 * dHypot;
        }

        public double d(double d6) {
            return this.f10097l;
        }

        public double e(double d6) {
            return this.f10098m;
        }

        public double f(double d6) {
            double d7 = (d6 - this.f10088c) * this.f10094i;
            double d8 = this.f10090e;
            return d8 + (d7 * (this.f10091f - d8));
        }

        public double g(double d6) {
            double d7 = (d6 - this.f10088c) * this.f10094i;
            double d8 = this.f10092g;
            return d8 + (d7 * (this.f10093h - d8));
        }

        double h() {
            return this.f10097l + (this.f10095j * this.f10100o);
        }

        double i() {
            return this.f10098m + (this.f10096k * this.f10101p);
        }

        double j(double d6) {
            if (d6 <= 0.0d) {
                return 0.0d;
            }
            if (d6 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f10086a;
            double length = d6 * ((double) (dArr.length - 1));
            int i6 = (int) length;
            double d7 = length - ((double) i6);
            double d8 = dArr[i6];
            return d8 + (d7 * (dArr[i6 + 1] - d8));
        }

        void k(double d6) {
            double dJ = j((this.f10102q ? this.f10089d - d6 : d6 - this.f10088c) * this.f10094i) * 1.5707963267948966d;
            this.f10100o = Math.sin(dJ);
            this.f10101p = Math.cos(dJ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f10082a = dArr;
        this.f10083b = new C0136a[dArr.length - 1];
        int i6 = 1;
        int i7 = 1;
        int i8 = 0;
        while (true) {
            C0136a[] c0136aArr = this.f10083b;
            if (i8 >= c0136aArr.length) {
                return;
            }
            int i9 = iArr[i8];
            int i10 = 3;
            if (i9 != 0) {
                if (i9 == 1) {
                    i6 = 1;
                    i10 = i6;
                } else {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            i10 = i7;
                        } else {
                            if (i6 != 1) {
                                i6 = 1;
                            }
                            i10 = i6;
                        }
                    }
                    i6 = 2;
                    i10 = i6;
                }
            }
            double d6 = dArr[i8];
            int i11 = i8 + 1;
            double d7 = dArr[i11];
            double[] dArr3 = dArr2[i8];
            double d8 = dArr3[0];
            double d9 = dArr3[1];
            double[] dArr4 = dArr2[i11];
            c0136aArr[i8] = new C0136a(i10, d6, d7, d8, d9, dArr4[0], dArr4[1]);
            i8 = i11;
            i7 = i10;
        }
    }

    @Override // c4.b
    public double c(double d6, int i6) {
        double dG;
        double dE;
        double dI;
        double dC;
        double dG2;
        double dE2;
        int i7 = 0;
        if (this.f10084c) {
            C0136a[] c0136aArr = this.f10083b;
            C0136a c0136a = c0136aArr[0];
            double d7 = c0136a.f10088c;
            if (d6 < d7) {
                double d8 = d6 - d7;
                if (c0136a.f10103r) {
                    if (i6 == 0) {
                        dG2 = c0136a.f(d7);
                        dE2 = this.f10083b[0].d(d7);
                    } else {
                        dG2 = c0136a.g(d7);
                        dE2 = this.f10083b[0].e(d7);
                    }
                    return dG2 + (d8 * dE2);
                }
                c0136a.k(d7);
                if (i6 == 0) {
                    dI = this.f10083b[0].h();
                    dC = this.f10083b[0].b();
                } else {
                    dI = this.f10083b[0].i();
                    dC = this.f10083b[0].c();
                }
                return dI + (d8 * dC);
            }
            if (d6 > c0136aArr[c0136aArr.length - 1].f10089d) {
                double d9 = c0136aArr[c0136aArr.length - 1].f10089d;
                double d10 = d6 - d9;
                int length = c0136aArr.length - 1;
                if (i6 == 0) {
                    dG = c0136aArr[length].f(d9);
                    dE = this.f10083b[length].d(d9);
                } else {
                    dG = c0136aArr[length].g(d9);
                    dE = this.f10083b[length].e(d9);
                }
                return dG + (d10 * dE);
            }
        } else {
            C0136a[] c0136aArr2 = this.f10083b;
            double d11 = c0136aArr2[0].f10088c;
            if (d6 < d11) {
                d6 = d11;
            } else if (d6 > c0136aArr2[c0136aArr2.length - 1].f10089d) {
                d6 = c0136aArr2[c0136aArr2.length - 1].f10089d;
            }
        }
        while (true) {
            C0136a[] c0136aArr3 = this.f10083b;
            if (i7 >= c0136aArr3.length) {
                return Double.NaN;
            }
            C0136a c0136a2 = c0136aArr3[i7];
            if (d6 <= c0136a2.f10089d) {
                if (c0136a2.f10103r) {
                    return i6 == 0 ? c0136a2.f(d6) : c0136a2.g(d6);
                }
                c0136a2.k(d6);
                return i6 == 0 ? this.f10083b[i7].h() : this.f10083b[i7].i();
            }
            i7++;
        }
    }

    @Override // c4.b
    public void d(double d6, double[] dArr) {
        if (this.f10084c) {
            C0136a[] c0136aArr = this.f10083b;
            C0136a c0136a = c0136aArr[0];
            double d7 = c0136a.f10088c;
            if (d6 < d7) {
                double d8 = d6 - d7;
                if (c0136a.f10103r) {
                    dArr[0] = c0136a.f(d7) + (this.f10083b[0].d(d7) * d8);
                    dArr[1] = this.f10083b[0].g(d7) + (d8 * this.f10083b[0].e(d7));
                    return;
                } else {
                    c0136a.k(d7);
                    dArr[0] = this.f10083b[0].h() + (this.f10083b[0].b() * d8);
                    dArr[1] = this.f10083b[0].i() + (d8 * this.f10083b[0].c());
                    return;
                }
            }
            if (d6 > c0136aArr[c0136aArr.length - 1].f10089d) {
                double d9 = c0136aArr[c0136aArr.length - 1].f10089d;
                double d10 = d6 - d9;
                int length = c0136aArr.length - 1;
                C0136a c0136a2 = c0136aArr[length];
                if (c0136a2.f10103r) {
                    dArr[0] = c0136a2.f(d9) + (this.f10083b[length].d(d9) * d10);
                    dArr[1] = this.f10083b[length].g(d9) + (d10 * this.f10083b[length].e(d9));
                    return;
                } else {
                    c0136a2.k(d6);
                    dArr[0] = this.f10083b[length].h() + (this.f10083b[length].b() * d10);
                    dArr[1] = this.f10083b[length].i() + (d10 * this.f10083b[length].c());
                    return;
                }
            }
        } else {
            C0136a[] c0136aArr2 = this.f10083b;
            double d11 = c0136aArr2[0].f10088c;
            if (d6 < d11) {
                d6 = d11;
            }
            if (d6 > c0136aArr2[c0136aArr2.length - 1].f10089d) {
                d6 = c0136aArr2[c0136aArr2.length - 1].f10089d;
            }
        }
        int i6 = 0;
        while (true) {
            C0136a[] c0136aArr3 = this.f10083b;
            if (i6 >= c0136aArr3.length) {
                return;
            }
            C0136a c0136a3 = c0136aArr3[i6];
            if (d6 <= c0136a3.f10089d) {
                if (c0136a3.f10103r) {
                    dArr[0] = c0136a3.f(d6);
                    dArr[1] = this.f10083b[i6].g(d6);
                    return;
                } else {
                    c0136a3.k(d6);
                    dArr[0] = this.f10083b[i6].h();
                    dArr[1] = this.f10083b[i6].i();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // c4.b
    public void e(double d6, float[] fArr) {
        if (this.f10084c) {
            C0136a[] c0136aArr = this.f10083b;
            C0136a c0136a = c0136aArr[0];
            double d7 = c0136a.f10088c;
            if (d6 < d7) {
                double d8 = d6 - d7;
                if (c0136a.f10103r) {
                    fArr[0] = (float) (c0136a.f(d7) + (this.f10083b[0].d(d7) * d8));
                    fArr[1] = (float) (this.f10083b[0].g(d7) + (d8 * this.f10083b[0].e(d7)));
                    return;
                } else {
                    c0136a.k(d7);
                    fArr[0] = (float) (this.f10083b[0].h() + (this.f10083b[0].b() * d8));
                    fArr[1] = (float) (this.f10083b[0].i() + (d8 * this.f10083b[0].c()));
                    return;
                }
            }
            if (d6 > c0136aArr[c0136aArr.length - 1].f10089d) {
                double d9 = c0136aArr[c0136aArr.length - 1].f10089d;
                double d10 = d6 - d9;
                int length = c0136aArr.length - 1;
                C0136a c0136a2 = c0136aArr[length];
                if (c0136a2.f10103r) {
                    fArr[0] = (float) (c0136a2.f(d9) + (this.f10083b[length].d(d9) * d10));
                    fArr[1] = (float) (this.f10083b[length].g(d9) + (d10 * this.f10083b[length].e(d9)));
                    return;
                } else {
                    c0136a2.k(d6);
                    fArr[0] = (float) this.f10083b[length].h();
                    fArr[1] = (float) this.f10083b[length].i();
                    return;
                }
            }
        } else {
            C0136a[] c0136aArr2 = this.f10083b;
            double d11 = c0136aArr2[0].f10088c;
            if (d6 < d11) {
                d6 = d11;
            } else if (d6 > c0136aArr2[c0136aArr2.length - 1].f10089d) {
                d6 = c0136aArr2[c0136aArr2.length - 1].f10089d;
            }
        }
        int i6 = 0;
        while (true) {
            C0136a[] c0136aArr3 = this.f10083b;
            if (i6 >= c0136aArr3.length) {
                return;
            }
            C0136a c0136a3 = c0136aArr3[i6];
            if (d6 <= c0136a3.f10089d) {
                if (c0136a3.f10103r) {
                    fArr[0] = (float) c0136a3.f(d6);
                    fArr[1] = (float) this.f10083b[i6].g(d6);
                    return;
                } else {
                    c0136a3.k(d6);
                    fArr[0] = (float) this.f10083b[i6].h();
                    fArr[1] = (float) this.f10083b[i6].i();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // c4.b
    public void f(double d6, double[] dArr) {
        C0136a[] c0136aArr = this.f10083b;
        double d7 = c0136aArr[0].f10088c;
        if (d6 < d7) {
            d6 = d7;
        } else if (d6 > c0136aArr[c0136aArr.length - 1].f10089d) {
            d6 = c0136aArr[c0136aArr.length - 1].f10089d;
        }
        int i6 = 0;
        while (true) {
            C0136a[] c0136aArr2 = this.f10083b;
            if (i6 >= c0136aArr2.length) {
                return;
            }
            C0136a c0136a = c0136aArr2[i6];
            if (d6 <= c0136a.f10089d) {
                if (c0136a.f10103r) {
                    dArr[0] = c0136a.d(d6);
                    dArr[1] = this.f10083b[i6].e(d6);
                    return;
                } else {
                    c0136a.k(d6);
                    dArr[0] = this.f10083b[i6].b();
                    dArr[1] = this.f10083b[i6].c();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // c4.b
    public double[] g() {
        return this.f10082a;
    }
}
