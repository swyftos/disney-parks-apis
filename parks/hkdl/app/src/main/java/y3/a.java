package y3;

import com.baidu.location.LocationConst;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f23834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C0311a[] f23835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23836c = true;

    /* JADX INFO: renamed from: y3.a$a, reason: collision with other inner class name */
    private static class C0311a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static double[] f23837s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f23838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f23839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f23840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f23841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f23842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f23843f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f23844g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f23845h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f23846i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f23847j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f23848k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f23849l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f23850m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f23851n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f23852o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f23853p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f23854q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f23855r;

        C0311a(int i6, double d7, double d8, double d9, double d10, double d11, double d12) {
            this.f23855r = false;
            this.f23854q = i6 == 1;
            this.f23840c = d7;
            this.f23841d = d8;
            this.f23846i = 1.0d / (d8 - d7);
            if (3 == i6) {
                this.f23855r = true;
            }
            double d13 = d11 - d9;
            double d14 = d12 - d10;
            if (!this.f23855r && Math.abs(d13) >= 0.001d && Math.abs(d14) >= 0.001d) {
                this.f23838a = new double[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH];
                boolean z6 = this.f23854q;
                this.f23847j = d13 * ((double) (z6 ? -1 : 1));
                this.f23848k = d14 * ((double) (z6 ? 1 : -1));
                this.f23849l = z6 ? d11 : d9;
                this.f23850m = z6 ? d10 : d12;
                a(d9, d10, d11, d12);
                this.f23851n = this.f23839b * this.f23846i;
                return;
            }
            this.f23855r = true;
            this.f23842e = d9;
            this.f23843f = d11;
            this.f23844g = d10;
            this.f23845h = d12;
            double dHypot = Math.hypot(d14, d13);
            this.f23839b = dHypot;
            this.f23851n = dHypot * this.f23846i;
            double d15 = this.f23841d;
            double d16 = this.f23840c;
            this.f23849l = d13 / (d15 - d16);
            this.f23850m = d14 / (d15 - d16);
        }

        private void a(double d7, double d8, double d9, double d10) {
            double d11 = d9 - d7;
            double d12 = d8 - d10;
            int i6 = 0;
            double dHypot = 0.0d;
            double d13 = 0.0d;
            double d14 = 0.0d;
            while (true) {
                double[] dArr = f23837s;
                if (i6 >= dArr.length) {
                    break;
                }
                int i7 = i6;
                double radians = Math.toRadians((((double) i6) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d11;
                double dCos = Math.cos(radians) * d12;
                if (i7 > 0) {
                    dHypot += Math.hypot(dSin - d13, dCos - d14);
                    f23837s[i7] = dHypot;
                }
                i6 = i7 + 1;
                d13 = dSin;
                d14 = dCos;
            }
            this.f23839b = dHypot;
            int i8 = 0;
            while (true) {
                double[] dArr2 = f23837s;
                if (i8 >= dArr2.length) {
                    break;
                }
                dArr2[i8] = dArr2[i8] / dHypot;
                i8++;
            }
            int i9 = 0;
            while (true) {
                double[] dArr3 = this.f23838a;
                if (i9 >= dArr3.length) {
                    return;
                }
                double length = ((double) i9) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(f23837s, length);
                if (iBinarySearch >= 0) {
                    this.f23838a[i9] = ((double) iBinarySearch) / ((double) (f23837s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f23838a[i9] = 0.0d;
                } else {
                    int i10 = -iBinarySearch;
                    int i11 = i10 - 2;
                    double[] dArr4 = f23837s;
                    double d15 = dArr4[i11];
                    this.f23838a[i9] = (((double) i11) + ((length - d15) / (dArr4[i10 - 1] - d15))) / ((double) (dArr4.length - 1));
                }
                i9++;
            }
        }

        double b() {
            double d7 = this.f23847j * this.f23853p;
            double dHypot = this.f23851n / Math.hypot(d7, (-this.f23848k) * this.f23852o);
            return this.f23854q ? (-d7) * dHypot : d7 * dHypot;
        }

        double c() {
            double d7 = this.f23847j * this.f23853p;
            double d8 = (-this.f23848k) * this.f23852o;
            double dHypot = this.f23851n / Math.hypot(d7, d8);
            return this.f23854q ? (-d8) * dHypot : d8 * dHypot;
        }

        public double d(double d7) {
            return this.f23849l;
        }

        public double e(double d7) {
            return this.f23850m;
        }

        public double f(double d7) {
            double d8 = (d7 - this.f23840c) * this.f23846i;
            double d9 = this.f23842e;
            return d9 + (d8 * (this.f23843f - d9));
        }

        public double g(double d7) {
            double d8 = (d7 - this.f23840c) * this.f23846i;
            double d9 = this.f23844g;
            return d9 + (d8 * (this.f23845h - d9));
        }

        double h() {
            return this.f23849l + (this.f23847j * this.f23852o);
        }

        double i() {
            return this.f23850m + (this.f23848k * this.f23853p);
        }

        double j(double d7) {
            if (d7 <= 0.0d) {
                return 0.0d;
            }
            if (d7 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f23838a;
            double length = d7 * ((double) (dArr.length - 1));
            int i6 = (int) length;
            double d8 = length - ((double) i6);
            double d9 = dArr[i6];
            return d9 + (d8 * (dArr[i6 + 1] - d9));
        }

        void k(double d7) {
            double dJ = j((this.f23854q ? this.f23841d - d7 : d7 - this.f23840c) * this.f23846i) * 1.5707963267948966d;
            this.f23852o = Math.sin(dJ);
            this.f23853p = Math.cos(dJ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f23834a = dArr;
        this.f23835b = new C0311a[dArr.length - 1];
        int i6 = 1;
        int i7 = 1;
        int i8 = 0;
        while (true) {
            C0311a[] c0311aArr = this.f23835b;
            if (i8 >= c0311aArr.length) {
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
            double d7 = dArr[i8];
            int i11 = i8 + 1;
            double d8 = dArr[i11];
            double[] dArr3 = dArr2[i8];
            double d9 = dArr3[0];
            double d10 = dArr3[1];
            double[] dArr4 = dArr2[i11];
            c0311aArr[i8] = new C0311a(i10, d7, d8, d9, d10, dArr4[0], dArr4[1]);
            i8 = i11;
            i7 = i10;
        }
    }

    @Override // y3.b
    public double c(double d7, int i6) {
        double dG;
        double dE;
        double dI;
        double dC;
        double dG2;
        double dE2;
        int i7 = 0;
        if (this.f23836c) {
            C0311a[] c0311aArr = this.f23835b;
            C0311a c0311a = c0311aArr[0];
            double d8 = c0311a.f23840c;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (c0311a.f23855r) {
                    if (i6 == 0) {
                        dG2 = c0311a.f(d8);
                        dE2 = this.f23835b[0].d(d8);
                    } else {
                        dG2 = c0311a.g(d8);
                        dE2 = this.f23835b[0].e(d8);
                    }
                    return dG2 + (d9 * dE2);
                }
                c0311a.k(d8);
                if (i6 == 0) {
                    dI = this.f23835b[0].h();
                    dC = this.f23835b[0].b();
                } else {
                    dI = this.f23835b[0].i();
                    dC = this.f23835b[0].c();
                }
                return dI + (d9 * dC);
            }
            if (d7 > c0311aArr[c0311aArr.length - 1].f23841d) {
                double d10 = c0311aArr[c0311aArr.length - 1].f23841d;
                double d11 = d7 - d10;
                int length = c0311aArr.length - 1;
                if (i6 == 0) {
                    dG = c0311aArr[length].f(d10);
                    dE = this.f23835b[length].d(d10);
                } else {
                    dG = c0311aArr[length].g(d10);
                    dE = this.f23835b[length].e(d10);
                }
                return dG + (d11 * dE);
            }
        } else {
            C0311a[] c0311aArr2 = this.f23835b;
            double d12 = c0311aArr2[0].f23840c;
            if (d7 < d12) {
                d7 = d12;
            } else if (d7 > c0311aArr2[c0311aArr2.length - 1].f23841d) {
                d7 = c0311aArr2[c0311aArr2.length - 1].f23841d;
            }
        }
        while (true) {
            C0311a[] c0311aArr3 = this.f23835b;
            if (i7 >= c0311aArr3.length) {
                return Double.NaN;
            }
            C0311a c0311a2 = c0311aArr3[i7];
            if (d7 <= c0311a2.f23841d) {
                if (c0311a2.f23855r) {
                    return i6 == 0 ? c0311a2.f(d7) : c0311a2.g(d7);
                }
                c0311a2.k(d7);
                return i6 == 0 ? this.f23835b[i7].h() : this.f23835b[i7].i();
            }
            i7++;
        }
    }

    @Override // y3.b
    public void d(double d7, double[] dArr) {
        if (this.f23836c) {
            C0311a[] c0311aArr = this.f23835b;
            C0311a c0311a = c0311aArr[0];
            double d8 = c0311a.f23840c;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (c0311a.f23855r) {
                    dArr[0] = c0311a.f(d8) + (this.f23835b[0].d(d8) * d9);
                    dArr[1] = this.f23835b[0].g(d8) + (d9 * this.f23835b[0].e(d8));
                    return;
                } else {
                    c0311a.k(d8);
                    dArr[0] = this.f23835b[0].h() + (this.f23835b[0].b() * d9);
                    dArr[1] = this.f23835b[0].i() + (d9 * this.f23835b[0].c());
                    return;
                }
            }
            if (d7 > c0311aArr[c0311aArr.length - 1].f23841d) {
                double d10 = c0311aArr[c0311aArr.length - 1].f23841d;
                double d11 = d7 - d10;
                int length = c0311aArr.length - 1;
                C0311a c0311a2 = c0311aArr[length];
                if (c0311a2.f23855r) {
                    dArr[0] = c0311a2.f(d10) + (this.f23835b[length].d(d10) * d11);
                    dArr[1] = this.f23835b[length].g(d10) + (d11 * this.f23835b[length].e(d10));
                    return;
                } else {
                    c0311a2.k(d7);
                    dArr[0] = this.f23835b[length].h() + (this.f23835b[length].b() * d11);
                    dArr[1] = this.f23835b[length].i() + (d11 * this.f23835b[length].c());
                    return;
                }
            }
        } else {
            C0311a[] c0311aArr2 = this.f23835b;
            double d12 = c0311aArr2[0].f23840c;
            if (d7 < d12) {
                d7 = d12;
            }
            if (d7 > c0311aArr2[c0311aArr2.length - 1].f23841d) {
                d7 = c0311aArr2[c0311aArr2.length - 1].f23841d;
            }
        }
        int i6 = 0;
        while (true) {
            C0311a[] c0311aArr3 = this.f23835b;
            if (i6 >= c0311aArr3.length) {
                return;
            }
            C0311a c0311a3 = c0311aArr3[i6];
            if (d7 <= c0311a3.f23841d) {
                if (c0311a3.f23855r) {
                    dArr[0] = c0311a3.f(d7);
                    dArr[1] = this.f23835b[i6].g(d7);
                    return;
                } else {
                    c0311a3.k(d7);
                    dArr[0] = this.f23835b[i6].h();
                    dArr[1] = this.f23835b[i6].i();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // y3.b
    public void e(double d7, float[] fArr) {
        if (this.f23836c) {
            C0311a[] c0311aArr = this.f23835b;
            C0311a c0311a = c0311aArr[0];
            double d8 = c0311a.f23840c;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (c0311a.f23855r) {
                    fArr[0] = (float) (c0311a.f(d8) + (this.f23835b[0].d(d8) * d9));
                    fArr[1] = (float) (this.f23835b[0].g(d8) + (d9 * this.f23835b[0].e(d8)));
                    return;
                } else {
                    c0311a.k(d8);
                    fArr[0] = (float) (this.f23835b[0].h() + (this.f23835b[0].b() * d9));
                    fArr[1] = (float) (this.f23835b[0].i() + (d9 * this.f23835b[0].c()));
                    return;
                }
            }
            if (d7 > c0311aArr[c0311aArr.length - 1].f23841d) {
                double d10 = c0311aArr[c0311aArr.length - 1].f23841d;
                double d11 = d7 - d10;
                int length = c0311aArr.length - 1;
                C0311a c0311a2 = c0311aArr[length];
                if (c0311a2.f23855r) {
                    fArr[0] = (float) (c0311a2.f(d10) + (this.f23835b[length].d(d10) * d11));
                    fArr[1] = (float) (this.f23835b[length].g(d10) + (d11 * this.f23835b[length].e(d10)));
                    return;
                } else {
                    c0311a2.k(d7);
                    fArr[0] = (float) this.f23835b[length].h();
                    fArr[1] = (float) this.f23835b[length].i();
                    return;
                }
            }
        } else {
            C0311a[] c0311aArr2 = this.f23835b;
            double d12 = c0311aArr2[0].f23840c;
            if (d7 < d12) {
                d7 = d12;
            } else if (d7 > c0311aArr2[c0311aArr2.length - 1].f23841d) {
                d7 = c0311aArr2[c0311aArr2.length - 1].f23841d;
            }
        }
        int i6 = 0;
        while (true) {
            C0311a[] c0311aArr3 = this.f23835b;
            if (i6 >= c0311aArr3.length) {
                return;
            }
            C0311a c0311a3 = c0311aArr3[i6];
            if (d7 <= c0311a3.f23841d) {
                if (c0311a3.f23855r) {
                    fArr[0] = (float) c0311a3.f(d7);
                    fArr[1] = (float) this.f23835b[i6].g(d7);
                    return;
                } else {
                    c0311a3.k(d7);
                    fArr[0] = (float) this.f23835b[i6].h();
                    fArr[1] = (float) this.f23835b[i6].i();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // y3.b
    public void f(double d7, double[] dArr) {
        C0311a[] c0311aArr = this.f23835b;
        double d8 = c0311aArr[0].f23840c;
        if (d7 < d8) {
            d7 = d8;
        } else if (d7 > c0311aArr[c0311aArr.length - 1].f23841d) {
            d7 = c0311aArr[c0311aArr.length - 1].f23841d;
        }
        int i6 = 0;
        while (true) {
            C0311a[] c0311aArr2 = this.f23835b;
            if (i6 >= c0311aArr2.length) {
                return;
            }
            C0311a c0311a = c0311aArr2[i6];
            if (d7 <= c0311a.f23841d) {
                if (c0311a.f23855r) {
                    dArr[0] = c0311a.d(d7);
                    dArr[1] = this.f23835b[i6].e(d7);
                    return;
                } else {
                    c0311a.k(d7);
                    dArr[0] = this.f23835b[i6].b();
                    dArr[1] = this.f23835b[i6].c();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // y3.b
    public double[] g() {
        return this.f23834a;
    }
}
