package c4;

/* JADX INFO: loaded from: classes.dex */
public class k implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f10172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f10173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f10174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10179j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f10170a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10171b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10180k = 0;

    private void c(double d6) {
        double d7 = this.f10172c;
        double d8 = this.f10170a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d7 / ((double) this.f10178i)) * d6) * 4.0d)) + 1.0d);
        double d9 = d6 / ((double) iSqrt);
        int i6 = 0;
        while (i6 < iSqrt) {
            float f6 = this.f10176g;
            double d10 = this.f10173d;
            float f7 = this.f10177h;
            double d11 = d7;
            double d12 = ((-d7) * (((double) f6) - d10)) - (((double) f7) * d8);
            float f8 = this.f10178i;
            double d13 = d8;
            double d14 = ((double) f7) + (((d12 / ((double) f8)) * d9) / 2.0d);
            double d15 = ((((-((((double) f6) + ((d9 * d14) / 2.0d)) - d10)) * d11) - (d14 * d13)) / ((double) f8)) * d9;
            float f9 = (float) (((double) f7) + d15);
            this.f10177h = f9;
            float f10 = (float) (((double) f6) + ((((double) f7) + (d15 / 2.0d)) * d9));
            this.f10176g = f10;
            int i7 = this.f10180k;
            if (i7 > 0) {
                if (f10 < 0.0f && (i7 & 1) == 1) {
                    this.f10176g = -f10;
                    this.f10177h = -f9;
                }
                float f11 = this.f10176g;
                if (f11 > 1.0f && (i7 & 2) == 2) {
                    this.f10176g = 2.0f - f11;
                    this.f10177h = -this.f10177h;
                }
            }
            i6++;
            d7 = d11;
            d8 = d13;
        }
    }

    @Override // c4.m
    public float a() {
        return 0.0f;
    }

    @Override // c4.m
    public boolean b() {
        double d6 = ((double) this.f10176g) - this.f10173d;
        double d7 = this.f10172c;
        double d8 = this.f10177h;
        return Math.sqrt((((d8 * d8) * ((double) this.f10178i)) + ((d7 * d6) * d6)) / d7) <= ((double) this.f10179j);
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i6) {
        this.f10173d = f7;
        this.f10170a = f11;
        this.f10171b = false;
        this.f10176g = f6;
        this.f10174e = f8;
        this.f10172c = f10;
        this.f10178i = f9;
        this.f10179j = f12;
        this.f10180k = i6;
        this.f10175f = 0.0f;
    }

    @Override // c4.m
    public float getInterpolation(float f6) {
        c(f6 - this.f10175f);
        this.f10175f = f6;
        return this.f10176g;
    }
}
