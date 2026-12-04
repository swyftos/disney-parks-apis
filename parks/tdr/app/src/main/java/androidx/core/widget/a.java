package androidx.core.widget;

import Ta.Q;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: AutoScrollHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f8594r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f8597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f8598d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8602h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f8607m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f8608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f8609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f8610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f8611q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0092a f8595a = new C0092a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f8596b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f8599e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f8600f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f8603i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f8604j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f8605k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private static class C0092a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f8614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f8615d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f8621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f8622k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f8616e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f8620i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f8617f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8618g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f8619h = 0;

        C0092a() {
        }

        private float e(long j5) {
            long j6 = this.f8616e;
            if (j5 < j6) {
                return 0.0f;
            }
            long j7 = this.f8620i;
            if (j7 < 0 || j5 < j7) {
                return a.e((j5 - j6) / this.f8612a, 0.0f, 1.0f) * 0.5f;
            }
            float f5 = this.f8621j;
            return (1.0f - f5) + (f5 * a.e((j5 - j7) / this.f8622k, 0.0f, 1.0f));
        }

        private float g(float f5) {
            return ((-4.0f) * f5 * f5) + (f5 * 4.0f);
        }

        public void a() {
            if (this.f8617f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j5 = jCurrentAnimationTimeMillis - this.f8617f;
            this.f8617f = jCurrentAnimationTimeMillis;
            float f5 = j5 * fG;
            this.f8618g = (int) (this.f8614c * f5);
            this.f8619h = (int) (f5 * this.f8615d);
        }

        public int b() {
            return this.f8618g;
        }

        public int c() {
            return this.f8619h;
        }

        public int d() {
            float f5 = this.f8614c;
            return (int) (f5 / Math.abs(f5));
        }

        public int f() {
            float f5 = this.f8615d;
            return (int) (f5 / Math.abs(f5));
        }

        public boolean h() {
            return this.f8620i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f8620i + ((long) this.f8622k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f8622k = a.f((int) (jCurrentAnimationTimeMillis - this.f8616e), 0, this.f8613b);
            this.f8621j = e(jCurrentAnimationTimeMillis);
            this.f8620i = jCurrentAnimationTimeMillis;
        }

        public void j(int i5) {
            this.f8613b = i5;
        }

        public void k(int i5) {
            this.f8612a = i5;
        }

        public void l(float f5, float f6) {
            this.f8614c = f5;
            this.f8615d = f6;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f8616e = jCurrentAnimationTimeMillis;
            this.f8620i = -1L;
            this.f8617f = jCurrentAnimationTimeMillis;
            this.f8621j = 0.5f;
            this.f8618g = 0;
            this.f8619h = 0;
        }
    }

    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f8609o) {
                if (aVar.f8607m) {
                    aVar.f8607m = false;
                    aVar.f8595a.m();
                }
                C0092a c0092a = a.this.f8595a;
                if (c0092a.h() || !a.this.u()) {
                    a.this.f8609o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f8608n) {
                    aVar2.f8608n = false;
                    aVar2.c();
                }
                c0092a.a();
                a.this.j(c0092a.b(), c0092a.c());
                Q.c0(a.this.f8597c, this);
            }
        }
    }

    public a(View view) {
        this.f8597c = view;
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        float f6 = (int) ((1575.0f * f5) + 0.5f);
        o(f6, f6);
        float f7 = (int) ((f5 * 315.0f) + 0.5f);
        p(f7, f7);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f8594r);
        r(500);
        q(500);
    }

    private float d(int i5, float f5, float f6, float f7) {
        float fH = h(this.f8599e[i5], f6, this.f8600f[i5], f5);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f8 = this.f8603i[i5];
        float f9 = this.f8604j[i5];
        float f10 = this.f8605k[i5];
        float f11 = f8 * f7;
        return fH > 0.0f ? e(fH * f11, f9, f10) : -e((-fH) * f11, f9, f10);
    }

    static float e(float f5, float f6, float f7) {
        if (f5 > f7) {
            return f7;
        }
        return f5 < f6 ? f6 : f5;
    }

    static int f(int i5, int i6, int i7) {
        if (i5 > i7) {
            return i7;
        }
        return i5 < i6 ? i6 : i5;
    }

    private float g(float f5, float f6) {
        if (f6 == 0.0f) {
            return 0.0f;
        }
        int i5 = this.f8601g;
        if (i5 == 0 || i5 == 1) {
            if (f5 < f6) {
                if (f5 >= 0.0f) {
                    return 1.0f - (f5 / f6);
                }
                if (this.f8609o && i5 == 1) {
                    return 1.0f;
                }
            }
        } else if (i5 == 2 && f5 < 0.0f) {
            return f5 / (-f6);
        }
        return 0.0f;
    }

    private float h(float f5, float f6, float f7, float f8) {
        float interpolation;
        float fE = e(f5 * f6, 0.0f, f7);
        float fG = g(f6 - f8, fE) - g(f8, fE);
        if (fG < 0.0f) {
            interpolation = -this.f8596b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f8596b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f8607m) {
            this.f8609o = false;
        } else {
            this.f8595a.i();
        }
    }

    private void v() {
        int i5;
        if (this.f8598d == null) {
            this.f8598d = new b();
        }
        this.f8609o = true;
        this.f8607m = true;
        if (this.f8606l || (i5 = this.f8602h) <= 0) {
            this.f8598d.run();
        } else {
            Q.d0(this.f8597c, this.f8598d, i5);
        }
        this.f8606l = true;
    }

    public abstract boolean a(int i5);

    public abstract boolean b(int i5);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f8597c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i5, int i6);

    public a k(int i5) {
        this.f8602h = i5;
        return this;
    }

    public a l(int i5) {
        this.f8601g = i5;
        return this;
    }

    public a m(boolean z4) {
        if (this.f8610p && !z4) {
            i();
        }
        this.f8610p = z4;
        return this;
    }

    public a n(float f5, float f6) {
        float[] fArr = this.f8600f;
        fArr[0] = f5;
        fArr[1] = f6;
        return this;
    }

    public a o(float f5, float f6) {
        float[] fArr = this.f8605k;
        fArr[0] = f5 / 1000.0f;
        fArr[1] = f6 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f8610p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return !this.f8611q && this.f8609o;
        }
        this.f8608n = true;
        this.f8606l = false;
        this.f8595a.l(d(0, motionEvent.getX(), view.getWidth(), this.f8597c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f8597c.getHeight()));
        if (!this.f8609o && u()) {
            v();
        }
        if (this.f8611q) {
        }
    }

    public a p(float f5, float f6) {
        float[] fArr = this.f8604j;
        fArr[0] = f5 / 1000.0f;
        fArr[1] = f6 / 1000.0f;
        return this;
    }

    public a q(int i5) {
        this.f8595a.j(i5);
        return this;
    }

    public a r(int i5) {
        this.f8595a.k(i5);
        return this;
    }

    public a s(float f5, float f6) {
        float[] fArr = this.f8599e;
        fArr[0] = f5;
        fArr[1] = f6;
        return this;
    }

    public a t(float f5, float f6) {
        float[] fArr = this.f8603i;
        fArr[0] = f5 / 1000.0f;
        fArr[1] = f6 / 1000.0f;
        return this;
    }

    boolean u() {
        C0092a c0092a = this.f8595a;
        int iF = c0092a.f();
        int iD = c0092a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
