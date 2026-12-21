package p329z2;

import android.view.Choreographer;
import p173n2.c;
import p173n2.d;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f61261j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f61254c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f61255d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f61256e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f61257f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61258g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f61259h = -2.1474836E9f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f61260i = 2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f61262k = false;

    private void J() {
        if (this.f61261j == null) {
            return;
        }
        float f10 = this.f61257f;
        if (f10 < this.f61259h || f10 > this.f61260i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f61259h), Float.valueOf(this.f61260i), Float.valueOf(this.f61257f)));
        }
    }

    private float o() {
        d dVar = this.f61261j;
        if (dVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / dVar.i()) / Math.abs(this.f61254c);
    }

    private boolean s() {
        return r() < 0.0f;
    }

    public void A(d dVar) {
        boolean z10 = this.f61261j == null;
        this.f61261j = dVar;
        if (z10) {
            E((int) Math.max(this.f61259h, dVar.p()), (int) Math.min(this.f61260i, dVar.f()));
        } else {
            E((int) dVar.p(), (int) dVar.f());
        }
        float f10 = this.f61257f;
        this.f61257f = 0.0f;
        B((int) f10);
        g();
    }

    public void B(float f10) {
        if (this.f61257f == f10) {
            return;
        }
        this.f61257f = g.c(f10, q(), p());
        this.f61256e = 0L;
        g();
    }

    public void C(float f10) {
        E(this.f61259h, f10);
    }

    public void E(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        d dVar = this.f61261j;
        float fP = dVar == null ? -3.4028235E38f : dVar.p();
        d dVar2 = this.f61261j;
        float f12 = dVar2 == null ? Float.MAX_VALUE : dVar2.f();
        float fC = g.c(f10, fP, f12);
        float fC2 = g.c(f11, fP, f12);
        if (fC == this.f61259h && fC2 == this.f61260i) {
            return;
        }
        this.f61259h = fC;
        this.f61260i = fC2;
        B((int) g.c(this.f61257f, fC, fC2));
    }

    public void F(int i10) {
        E(i10, (int) this.f61260i);
    }

    public void G(float f10) {
        this.f61254c = f10;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        b();
        w();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        v();
        if (this.f61261j == null || !isRunning()) {
            return;
        }
        c.a("LottieValueAnimator#doFrame");
        long j11 = this.f61256e;
        float fO = (j11 != 0 ? j10 - j11 : 0L) / o();
        float f10 = this.f61257f;
        if (s()) {
            fO = -fO;
        }
        float f11 = f10 + fO;
        this.f61257f = f11;
        boolean zE = g.e(f11, q(), p());
        this.f61257f = g.c(this.f61257f, q(), p());
        this.f61256e = j10;
        g();
        if (!zE) {
            if (getRepeatCount() == -1 || this.f61258g < getRepeatCount()) {
                e();
                this.f61258g++;
                if (getRepeatMode() == 2) {
                    this.f61255d = !this.f61255d;
                    z();
                } else {
                    this.f61257f = s() ? p() : q();
                }
                this.f61256e = j10;
            } else {
                this.f61257f = this.f61254c < 0.0f ? q() : p();
                w();
                d(s());
            }
        }
        J();
        c.b("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fQ;
        float fP;
        float fQ2;
        if (this.f61261j == null) {
            return 0.0f;
        }
        if (s()) {
            fQ = p() - this.f61257f;
            fP = p();
            fQ2 = q();
        } else {
            fQ = this.f61257f - q();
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
        d dVar = this.f61261j;
        if (dVar == null) {
            return 0L;
        }
        return (long) dVar.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f61262k;
    }

    public void j() {
        this.f61261j = null;
        this.f61259h = -2.1474836E9f;
        this.f61260i = 2.1474836E9f;
    }

    public void l() {
        w();
        d(s());
    }

    public float m() {
        d dVar = this.f61261j;
        if (dVar == null) {
            return 0.0f;
        }
        return (this.f61257f - dVar.p()) / (this.f61261j.f() - this.f61261j.p());
    }

    public float n() {
        return this.f61257f;
    }

    public float p() {
        d dVar = this.f61261j;
        if (dVar == null) {
            return 0.0f;
        }
        float f10 = this.f61260i;
        return f10 == 2.1474836E9f ? dVar.f() : f10;
    }

    public float q() {
        d dVar = this.f61261j;
        if (dVar == null) {
            return 0.0f;
        }
        float f10 = this.f61259h;
        return f10 == -2.1474836E9f ? dVar.p() : f10;
    }

    public float r() {
        return this.f61254c;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f61255d) {
            return;
        }
        this.f61255d = false;
        z();
    }

    public void t() {
        w();
    }

    public void u() {
        this.f61262k = true;
        f(s());
        B((int) (s() ? p() : q()));
        this.f61256e = 0L;
        this.f61258g = 0;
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

    protected void x(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f61262k = false;
        }
    }

    public void y() {
        this.f61262k = true;
        v();
        this.f61256e = 0L;
        if (s() && n() == q()) {
            this.f61257f = p();
        } else {
            if (s() || n() != p()) {
                return;
            }
            this.f61257f = q();
        }
    }

    public void z() {
        G(-r());
    }
}
