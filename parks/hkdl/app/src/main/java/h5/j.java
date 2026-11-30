package h5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f16752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f16753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f16755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f16756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f16757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f16758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f16759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f16760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e.p f16761j;

    public j() {
        this.f16752a = Math.sqrt(1500.0d);
        this.f16753b = 0.5d;
        this.f16754c = false;
        this.f16760i = Double.MAX_VALUE;
        this.f16761j = new e.p();
    }

    private void d() {
        if (this.f16754c) {
            return;
        }
        if (this.f16760i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d7 = this.f16753b;
        if (d7 > 1.0d) {
            double d8 = this.f16752a;
            this.f16757f = ((-d7) * d8) + (d8 * Math.sqrt((d7 * d7) - 1.0d));
            double d9 = this.f16753b;
            double d10 = this.f16752a;
            this.f16758g = ((-d9) * d10) - (d10 * Math.sqrt((d9 * d9) - 1.0d));
        } else if (d7 >= 0.0d && d7 < 1.0d) {
            this.f16759h = this.f16752a * Math.sqrt(1.0d - (d7 * d7));
        }
        this.f16754c = true;
    }

    public float a() {
        return (float) this.f16753b;
    }

    public float b() {
        return (float) this.f16760i;
    }

    public float c() {
        double d7 = this.f16752a;
        return (float) (d7 * d7);
    }

    public boolean e(float f6, float f7) {
        return ((double) Math.abs(f7)) < this.f16756e && ((double) Math.abs(f6 - b())) < this.f16755d;
    }

    public j f(float f6) {
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f16753b = f6;
        this.f16754c = false;
        return this;
    }

    public j g(float f6) {
        this.f16760i = f6;
        return this;
    }

    public j h(float f6) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f16752a = Math.sqrt(f6);
        this.f16754c = false;
        return this;
    }

    void i(double d7) {
        double dAbs = Math.abs(d7);
        this.f16755d = dAbs;
        this.f16756e = dAbs * 62.5d;
    }

    e.p j(double d7, double d8, long j6) {
        double dPow;
        double dCos;
        d();
        double d9 = j6 / 1000.0d;
        double d10 = d7 - this.f16760i;
        double d11 = this.f16753b;
        if (d11 > 1.0d) {
            double d12 = this.f16758g;
            double d13 = this.f16757f;
            double d14 = d10 - (((d12 * d10) - d8) / (d12 - d13));
            double d15 = ((d10 * d12) - d8) / (d12 - d13);
            dPow = (Math.pow(2.718281828459045d, d12 * d9) * d14) + (Math.pow(2.718281828459045d, this.f16757f * d9) * d15);
            double d16 = this.f16758g;
            double dPow2 = d14 * d16 * Math.pow(2.718281828459045d, d16 * d9);
            double d17 = this.f16757f;
            dCos = dPow2 + (d15 * d17 * Math.pow(2.718281828459045d, d17 * d9));
        } else if (d11 == 1.0d) {
            double d18 = this.f16752a;
            double d19 = d8 + (d18 * d10);
            double d20 = d10 + (d19 * d9);
            dPow = Math.pow(2.718281828459045d, (-d18) * d9) * d20;
            double dPow3 = d20 * Math.pow(2.718281828459045d, (-this.f16752a) * d9);
            double d21 = this.f16752a;
            dCos = (d19 * Math.pow(2.718281828459045d, (-d21) * d9)) + (dPow3 * (-d21));
        } else {
            double d22 = 1.0d / this.f16759h;
            double d23 = this.f16752a;
            double d24 = d22 * ((d11 * d23 * d10) + d8);
            dPow = Math.pow(2.718281828459045d, (-d11) * d23 * d9) * ((Math.cos(this.f16759h * d9) * d10) + (Math.sin(this.f16759h * d9) * d24));
            double d25 = this.f16752a;
            double d26 = this.f16753b;
            double dPow4 = Math.pow(2.718281828459045d, (-d26) * d25 * d9);
            double d27 = this.f16759h;
            double dSin = (-d27) * d10 * Math.sin(d27 * d9);
            double d28 = this.f16759h;
            dCos = ((-d25) * dPow * d26) + (dPow4 * (dSin + (d24 * d28 * Math.cos(d28 * d9))));
        }
        e.p pVar = this.f16761j;
        pVar.f16748a = (float) (dPow + this.f16760i);
        pVar.f16749b = (float) dCos;
        return pVar;
    }

    public j(float f6) {
        this.f16752a = Math.sqrt(1500.0d);
        this.f16753b = 0.5d;
        this.f16754c = false;
        this.f16760i = Double.MAX_VALUE;
        this.f16761j = new e.p();
        this.f16760i = f6;
    }
}
