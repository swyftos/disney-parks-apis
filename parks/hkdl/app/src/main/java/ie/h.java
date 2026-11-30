package ie;

import android.view.Choreographer;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class h extends a implements Choreographer.FrameCallback {
    private ud.j l;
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

    private void L() {
        if (this.l == null) {
            return;
        }
        float f = this.h;
        if (f < this.j || f > this.k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.j), Float.valueOf(this.k), Float.valueOf(this.h)));
        }
    }

    private void j(float f) {
        if (this.n && this.g == f) {
            return;
        }
        h();
    }

    private float o() {
        ud.j jVar = this.l;
        if (jVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / jVar.i()) / Math.abs(this.d);
    }

    private boolean t() {
        return s() < 0.0f;
    }

    public void C() {
        J(-s());
    }

    public void D(ud.j jVar) {
        boolean z = this.l == null;
        this.l = jVar;
        if (z) {
            H(Math.max(this.j, jVar.p()), Math.min(this.k, jVar.f()));
        } else {
            H((int) jVar.p(), (int) jVar.f());
        }
        float f = this.h;
        this.h = 0.0f;
        this.g = 0.0f;
        E((int) f);
        h();
    }

    public void E(float f) {
        if (this.g == f) {
            return;
        }
        float fB = j.b(f, r(), p());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.h = fB;
        this.f = 0L;
        h();
    }

    public void G(float f) {
        H(this.j, f);
    }

    public void H(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        ud.j jVar = this.l;
        float fP = jVar == null ? -3.4028235E38f : jVar.p();
        ud.j jVar2 = this.l;
        float f3 = jVar2 == null ? Float.MAX_VALUE : jVar2.f();
        float fB = j.b(f, fP, f3);
        float fB2 = j.b(f2, fP, f3);
        if (fB == this.j && fB2 == this.k) {
            return;
        }
        this.j = fB;
        this.k = fB2;
        E((int) j.b(this.h, fB, fB2));
    }

    public void I(int i) {
        H(i, (int) this.k);
    }

    public void J(float f) {
        this.d = f;
    }

    public void K(boolean z) {
        this.n = z;
    }

    @Override // ie.a
    void a() {
        super.a();
        b(t());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        x();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        w();
        if (this.l == null || !isRunning()) {
            return;
        }
        if (ud.f.h()) {
            ud.f.b("LottieValueAnimator#doFrame");
        }
        long j2 = this.f;
        float fO = (j2 != 0 ? j - j2 : 0L) / o();
        float f = this.g;
        if (t()) {
            fO = -fO;
        }
        float f2 = f + fO;
        boolean zD = j.d(f2, r(), p());
        float f3 = this.g;
        float fB = j.b(f2, r(), p());
        this.g = fB;
        if (this.n) {
            fB = (float) Math.floor(fB);
        }
        this.h = fB;
        this.f = j;
        if (zD) {
            j(f3);
        } else if (getRepeatCount() == -1 || this.i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.e = !this.e;
                C();
            } else {
                float fP = t() ? p() : r();
                this.g = fP;
                this.h = fP;
            }
            this.f = j;
            j(f3);
            d();
            this.i++;
        } else {
            float fR = this.d < 0.0f ? r() : p();
            this.g = fR;
            this.h = fR;
            x();
            j(f3);
            b(t());
        }
        L();
        if (ud.f.h()) {
            ud.f.c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fR;
        float fP;
        float fR2;
        if (this.l == null) {
            return 0.0f;
        }
        if (t()) {
            fR = p() - this.h;
            fP = p();
            fR2 = r();
        } else {
            fR = this.h - r();
            fP = p();
            fR2 = r();
        }
        return fR / (fP - fR2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        ud.j jVar = this.l;
        if (jVar == null) {
            return 0L;
        }
        return (long) jVar.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.m;
    }

    public void k() {
        this.l = null;
        this.j = -2.1474836E9f;
        this.k = 2.1474836E9f;
    }

    public void l() {
        x();
        b(t());
    }

    public float m() {
        ud.j jVar = this.l;
        if (jVar == null) {
            return 0.0f;
        }
        return (this.h - jVar.p()) / (this.l.f() - this.l.p());
    }

    public float n() {
        return this.h;
    }

    public float p() {
        ud.j jVar = this.l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.k;
        return f == 2.1474836E9f ? jVar.f() : f;
    }

    public float r() {
        ud.j jVar = this.l;
        if (jVar == null) {
            return 0.0f;
        }
        float f = this.j;
        return f == -2.1474836E9f ? jVar.p() : f;
    }

    public float s() {
        return this.d;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.e) {
            return;
        }
        this.e = false;
        C();
    }

    public void u() {
        x();
        c();
    }

    public void v() {
        this.m = true;
        g(t());
        E((int) (t() ? p() : r()));
        this.f = 0L;
        this.i = 0;
        w();
    }

    protected void w() {
        if (isRunning()) {
            y(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void x() {
        y(true);
    }

    protected void y(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.m = false;
        }
    }

    public void z() {
        this.m = true;
        w();
        this.f = 0L;
        if (t() && n() == r()) {
            E(p());
        } else if (!t() && n() == p()) {
            E(r());
        }
        e();
    }
}
