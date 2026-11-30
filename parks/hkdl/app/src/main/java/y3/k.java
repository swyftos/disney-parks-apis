package y3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f23924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f23925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f23926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f23927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f23928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f23929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f23930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f23931j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f23922a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23923b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23932k = 0;

    private void c(double d7) {
        double d8 = this.f23924c;
        double d9 = this.f23922a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d8 / ((double) this.f23930i)) * d7) * 4.0d)) + 1.0d);
        double d10 = d7 / ((double) iSqrt);
        int i6 = 0;
        while (i6 < iSqrt) {
            float f6 = this.f23928g;
            double d11 = this.f23925d;
            float f7 = this.f23929h;
            double d12 = d8;
            double d13 = ((-d8) * (((double) f6) - d11)) - (((double) f7) * d9);
            float f8 = this.f23930i;
            double d14 = d9;
            double d15 = ((double) f7) + (((d13 / ((double) f8)) * d10) / 2.0d);
            double d16 = ((((-((((double) f6) + ((d10 * d15) / 2.0d)) - d11)) * d12) - (d15 * d14)) / ((double) f8)) * d10;
            float f9 = (float) (((double) f7) + d16);
            this.f23929h = f9;
            float f10 = (float) (((double) f6) + ((((double) f7) + (d16 / 2.0d)) * d10));
            this.f23928g = f10;
            int i7 = this.f23932k;
            if (i7 > 0) {
                if (f10 < 0.0f && (i7 & 1) == 1) {
                    this.f23928g = -f10;
                    this.f23929h = -f9;
                }
                float f11 = this.f23928g;
                if (f11 > 1.0f && (i7 & 2) == 2) {
                    this.f23928g = 2.0f - f11;
                    this.f23929h = -this.f23929h;
                }
            }
            i6++;
            d8 = d12;
            d9 = d14;
        }
    }

    @Override // y3.m
    public float a() {
        return 0.0f;
    }

    @Override // y3.m
    public boolean b() {
        double d7 = ((double) this.f23928g) - this.f23925d;
        double d8 = this.f23924c;
        double d9 = this.f23929h;
        return Math.sqrt((((d9 * d9) * ((double) this.f23930i)) + ((d8 * d7) * d7)) / d8) <= ((double) this.f23931j);
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i6) {
        this.f23925d = f7;
        this.f23922a = f11;
        this.f23923b = false;
        this.f23928g = f6;
        this.f23926e = f8;
        this.f23924c = f10;
        this.f23930i = f9;
        this.f23931j = f12;
        this.f23932k = i6;
        this.f23927f = 0.0f;
    }

    @Override // y3.m
    public float getInterpolation(float f6) {
        c(f6 - this.f23927f);
        this.f23927f = f6;
        return this.f23928g;
    }
}
