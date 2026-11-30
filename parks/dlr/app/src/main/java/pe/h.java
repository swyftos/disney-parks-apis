package pe;

import android.view.Choreographer;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class h extends a implements Choreographer.FrameCallback {
    private be.j l;
    private float d = 1.0f;
    private boolean e = false;
    private long f = 0;
    private float g = 0.0f;
    private float h = 0.0f;
    private int i = 0;
    private float j = -2.1474836E9f;
    private float k = 2.1474836E9f;
    protected boolean m = false;
    private boolean n = false;

    private void J() {
        if (this.l == null) {
            return;
        }
        float f = this.h;
        if (f < this.j || f > this.k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.j), Float.valueOf(this.k), Float.valueOf(this.h)));
        }
    }

    private void h(float f) {
        if (this.n && this.g == f) {
            return;
        }
        g();
    }

    private float n() {
        be.j jVar = this.l;
        if (jVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / jVar.i()) / Math.abs(this.d);
    }

    private boolean s() {
        return r() < 0.0f;
    }

    public void A(be.j jVar) {
        boolean z = this.l == null;
        this.l = jVar;
        if (z) {
            E(Math.max(this.j, jVar.p()), Math.min(this.k, jVar.f()));
        } else {
            E((int) jVar.p(), (int) jVar.f());
        }
        float f = this.h;
        this.h = 0.0f;
        this.g = 0.0f;
        B((int) f);
        g();
    }

    public void B(float f) {
        if (this.g == f) {
            return;
        }
        float fB = j.b(f, p(), o());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.h = fB;
        this.f = 0L;
        g();
    }

    public void C(float f) {
        E(this.j, f);
    }

    public void E(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        be.j jVar = this.l;
        float fP = jVar == null ? -3.4028235E38f : jVar.p();
        be.j jVar2 = this.l;
        float f3 = jVar2 == null ? Float.MAX_VALUE : jVar2.f();
        float fB = j.b(f, fP, f3);
        float fB2 = j.b(f2, fP, f3);
        if (fB == this.j && fB2 == this.k) {
            return;
        }
        this.j = fB;
        this.k = fB2;
        B((int) j.b(this.h, fB, fB2));
    }

    public void F(int i) {
        E(i, (int) this.k);
    }

    public void G(float f) {
        this.d = f;
    }

    public void I(boolean z) {
        this.n = z;
    }

    @Override // pe.a
    void a() {
        super.a();
        b(s());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        w();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        v();
        if (this.l == null || !isRunning()) {
            return;
        }
        if (be.f.h()) {
            be.f.b("LottieValueAnimator#doFrame");
        }
        long j2 = this.f;
        float fN = (j2 != 0 ? j - j2 : 0L) / n();
        float f = this.g;
        if (s()) {
            fN = -fN;
        }
        float f2 = f + fN;
        boolean zD = j.d(f2, p(), o());
        float f3 = this.g;
        float fB = j.b(f2, p(), o());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.h = fB;
        this.f = j;
        if (zD) {
            h(f3);
        } else if (getRepeatCount() == -1 || this.i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.e = !this.e;
                z();
            } else {
                float fO = s() ? o() : p();
                this.g = fO;
                this.h = fO;
            }
            this.f = j;
            h(f3);
            d();
            this.i++;
        } else {
            float fP = this.d < 0.0f ? p() : o();
            this.g = fP;
            this.h = fP;
            w();
            h(f3);
            b(s());
        }
        J();
        if (be.f.h()) {
            be.f.c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fP;
        float fO;
        float fP2;
        if (this.l == null) {
            return 0.0f;
        }
        if (s()) {
            fP = o() - this.h;
            fO = o();
            fP2 = p();
        } else {
            fP = this.h - p();
            fO = o();
            fP2 = p();
        }
        return fP / (fO - fP2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(k());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        be.j jVar = this.l;
        if (jVar == null) {
            return 0L;
        }
        return (long) jVar.d();
    }

    public void i() {
        this.l = null;
        this.j = -2.1474836E9f;
        this.k = 2.1474836E9f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.m;
    }

    public void j() {
        w();
        b(s());
    }

    public float k() {
        be.j jVar = this.l;
        if (jVar == null) {
            return 0.0f;
        }
        return (this.h - jVar.p()) / (this.l.f() - this.l.p());
    }

    public float l() {
        return this.h;
    }

    public float o() {
        be.j jVar = this.l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.k;
        return f == 2.1474836E9f ? jVar.f() : f;
    }

    public float p() {
        be.j jVar = this.l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.j;
        return f == -2.1474836E9f ? jVar.p() : f;
    }

    public float r() {
        return this.d;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.e) {
            return;
        }
        this.e = false;
        z();
    }

    public void t() {
        w();
        c();
    }

    public void u() {
        this.m = true;
        f(s());
        B((int) (s() ? o() : p()));
        this.f = 0L;
        this.i = 0;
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

    protected void x(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.m = false;
        }
    }

    public void y() {
        this.m = true;
        v();
        this.f = 0L;
        if (s() && l() == p()) {
            B(o());
        } else if (!s() && l() == o()) {
            B(p());
        }
        e();
    }

    public void z() {
        G(-r());
    }
}
