package n5;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f20116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f20117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f20119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f20120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f20121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f20122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f20123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f20124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e.p f20125j;

    public j() {
        this.f20116a = Math.sqrt(1500.0d);
        this.f20117b = 0.5d;
        this.f20118c = false;
        this.f20124i = Double.MAX_VALUE;
        this.f20125j = new e.p();
    }

    private void d() {
        if (this.f20118c) {
            return;
        }
        if (this.f20124i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d6 = this.f20117b;
        if (d6 > 1.0d) {
            double d7 = this.f20116a;
            this.f20121f = ((-d6) * d7) + (d7 * Math.sqrt((d6 * d6) - 1.0d));
            double d8 = this.f20117b;
            double d9 = this.f20116a;
            this.f20122g = ((-d8) * d9) - (d9 * Math.sqrt((d8 * d8) - 1.0d));
        } else if (d6 >= 0.0d && d6 < 1.0d) {
            this.f20123h = this.f20116a * Math.sqrt(1.0d - (d6 * d6));
        }
        this.f20118c = true;
    }

    public float a() {
        return (float) this.f20117b;
    }

    public float b() {
        return (float) this.f20124i;
    }

    public float c() {
        double d6 = this.f20116a;
        return (float) (d6 * d6);
    }

    public boolean e(float f6, float f7) {
        return ((double) Math.abs(f7)) < this.f20120e && ((double) Math.abs(f6 - b())) < this.f20119d;
    }

    public j f(float f6) {
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f20117b = f6;
        this.f20118c = false;
        return this;
    }

    public j g(float f6) {
        this.f20124i = f6;
        return this;
    }

    public j h(float f6) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f20116a = Math.sqrt(f6);
        this.f20118c = false;
        return this;
    }

    void i(double d6) {
        double dAbs = Math.abs(d6);
        this.f20119d = dAbs;
        this.f20120e = dAbs * 62.5d;
    }

    e.p j(double d6, double d7, long j6) {
        double dPow;
        double dCos;
        d();
        double d8 = j6 / 1000.0d;
        double d9 = d6 - this.f20124i;
        double d10 = this.f20117b;
        if (d10 > 1.0d) {
            double d11 = this.f20122g;
            double d12 = this.f20121f;
            double d13 = d9 - (((d11 * d9) - d7) / (d11 - d12));
            double d14 = ((d9 * d11) - d7) / (d11 - d12);
            dPow = (Math.pow(2.718281828459045d, d11 * d8) * d13) + (Math.pow(2.718281828459045d, this.f20121f * d8) * d14);
            double d15 = this.f20122g;
            double dPow2 = d13 * d15 * Math.pow(2.718281828459045d, d15 * d8);
            double d16 = this.f20121f;
            dCos = dPow2 + (d14 * d16 * Math.pow(2.718281828459045d, d16 * d8));
        } else if (d10 == 1.0d) {
            double d17 = this.f20116a;
            double d18 = d7 + (d17 * d9);
            double d19 = d9 + (d18 * d8);
            dPow = Math.pow(2.718281828459045d, (-d17) * d8) * d19;
            double dPow3 = d19 * Math.pow(2.718281828459045d, (-this.f20116a) * d8);
            double d20 = this.f20116a;
            dCos = (d18 * Math.pow(2.718281828459045d, (-d20) * d8)) + (dPow3 * (-d20));
        } else {
            double d21 = 1.0d / this.f20123h;
            double d22 = this.f20116a;
            double d23 = d21 * ((d10 * d22 * d9) + d7);
            dPow = Math.pow(2.718281828459045d, (-d10) * d22 * d8) * ((Math.cos(this.f20123h * d8) * d9) + (Math.sin(this.f20123h * d8) * d23));
            double d24 = this.f20116a;
            double d25 = this.f20117b;
            double dPow4 = Math.pow(2.718281828459045d, (-d25) * d24 * d8);
            double d26 = this.f20123h;
            double dSin = (-d26) * d9 * Math.sin(d26 * d8);
            double d27 = this.f20123h;
            dCos = ((-d24) * dPow * d25) + (dPow4 * (dSin + (d23 * d27 * Math.cos(d27 * d8))));
        }
        e.p pVar = this.f20125j;
        pVar.f20112a = (float) (dPow + this.f20124i);
        pVar.f20113b = (float) dCos;
        return pVar;
    }

    public j(float f6) {
        this.f20116a = Math.sqrt(1500.0d);
        this.f20117b = 0.5d;
        this.f20118c = false;
        this.f20124i = Double.MAX_VALUE;
        this.f20125j = new e.p();
        this.f20124i = f6;
    }
}
