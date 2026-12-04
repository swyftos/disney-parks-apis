package A2;

import android.view.Choreographer;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p072o2.d f81j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f74c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f75d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f76e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f77f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f79h = -2.1474836E9f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80i = 2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f82k = false;

    private void I() {
        if (this.f81j == null) {
            return;
        }
        float f5 = this.f77f;
        if (f5 < this.f79h || f5 > this.f80i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f79h), Float.valueOf(this.f80i), Float.valueOf(this.f77f)));
        }
    }

    private float o() {
        p072o2.d dVar = this.f81j;
        if (dVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / dVar.i()) / Math.abs(this.f74c);
    }

    private boolean s() {
        return r() < 0.0f;
    }

    public void A(p072o2.d dVar) {
        boolean z4 = this.f81j == null;
        this.f81j = dVar;
        if (z4) {
            D((int) Math.max(this.f79h, dVar.p()), (int) Math.min(this.f80i, dVar.f()));
        } else {
            D((int) dVar.p(), (int) dVar.f());
        }
        float f5 = this.f77f;
        this.f77f = 0.0f;
        B((int) f5);
        g();
    }

    public void B(float f5) {
        if (this.f77f == f5) {
            return;
        }
        this.f77f = g.c(f5, q(), p());
        this.f76e = 0L;
        g();
    }

    public void C(float f5) {
        D(this.f79h, f5);
    }

    public void D(float f5, float f6) {
        if (f5 > f6) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f5), Float.valueOf(f6)));
        }
        p072o2.d dVar = this.f81j;
        float fP = dVar == null ? -3.4028235E38f : dVar.p();
        p072o2.d dVar2 = this.f81j;
        float f7 = dVar2 == null ? Float.MAX_VALUE : dVar2.f();
        float fC = g.c(f5, fP, f7);
        float fC2 = g.c(f6, fP, f7);
        if (fC == this.f79h && fC2 == this.f80i) {
            return;
        }
        this.f79h = fC;
        this.f80i = fC2;
        B((int) g.c(this.f77f, fC, fC2));
    }

    public void F(int i5) {
        D(i5, (int) this.f80i);
    }

    public void H(float f5) {
        this.f74c = f5;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        b();
        w();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j5) {
        v();
        if (this.f81j == null || !isRunning()) {
            return;
        }
        p072o2.c.a("LottieValueAnimator#doFrame");
        long j6 = this.f76e;
        float fO = (j6 != 0 ? j5 - j6 : 0L) / o();
        float f5 = this.f77f;
        if (s()) {
            fO = -fO;
        }
        float f6 = f5 + fO;
        this.f77f = f6;
        boolean zE = g.e(f6, q(), p());
        this.f77f = g.c(this.f77f, q(), p());
        this.f76e = j5;
        g();
        if (!zE) {
            if (getRepeatCount() == -1 || this.f78g < getRepeatCount()) {
                e();
                this.f78g++;
                if (getRepeatMode() == 2) {
                    this.f75d = !this.f75d;
                    z();
                } else {
                    this.f77f = s() ? p() : q();
                }
                this.f76e = j5;
            } else {
                this.f77f = this.f74c < 0.0f ? q() : p();
                w();
                d(s());
            }
        }
        I();
        p072o2.c.b("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fQ;
        float fP;
        float fQ2;
        if (this.f81j == null) {
            return 0.0f;
        }
        if (s()) {
            fQ = p() - this.f77f;
            fP = p();
            fQ2 = q();
        } else {
            fQ = this.f77f - q();
            fP = p();
            fQ2 = q();
        }
        return fQ / (fP - fQ2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        p072o2.d dVar = this.f81j;
        if (dVar == null) {
            return 0L;
        }
        return (long) dVar.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f82k;
    }

    public void j() {
        this.f81j = null;
        this.f79h = -2.1474836E9f;
        this.f80i = 2.1474836E9f;
    }

    public void l() {
        w();
        d(s());
    }

    public float m() {
        p072o2.d dVar = this.f81j;
        if (dVar == null) {
            return 0.0f;
        }
        return (this.f77f - dVar.p()) / (this.f81j.f() - this.f81j.p());
    }

    public float n() {
        return this.f77f;
    }

    public float p() {
        p072o2.d dVar = this.f81j;
        if (dVar == null) {
            return 0.0f;
        }
        float f5 = this.f80i;
        return f5 == 2.1474836E9f ? dVar.f() : f5;
    }

    public float q() {
        p072o2.d dVar = this.f81j;
        if (dVar == null) {
            return 0.0f;
        }
        float f5 = this.f79h;
        return f5 == -2.1474836E9f ? dVar.p() : f5;
    }

    public float r() {
        return this.f74c;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i5) {
        super.setRepeatMode(i5);
        if (i5 == 2 || !this.f75d) {
            return;
        }
        this.f75d = false;
        z();
    }

    public void t() {
        w();
    }

    public void u() {
        this.f82k = true;
        f(s());
        B((int) (s() ? p() : q()));
        this.f76e = 0L;
        this.f78g = 0;
        v();
    }

    protected void v() {
        if (isRunning()) {
            x(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void w() {
        x(true);
    }

    protected void x(boolean z4) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z4) {
            this.f82k = false;
        }
    }

    public void y() {
        this.f82k = true;
        v();
        this.f76e = 0L;
        if (s() && n() == q()) {
            this.f77f = p();
        } else {
            if (s() || n() != p()) {
                return;
            }
            this.f77f = q();
        }
    }

    public void z() {
        H(-r());
    }
}
