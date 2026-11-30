package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.r0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f7536r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f7539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f7540d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7544h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f7549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f7550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f7551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7553q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0095a f7537a = new C0095a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f7538b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f7541e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f7542f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f7545i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f7546j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f7547k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0095a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f7556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f7557d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f7563j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f7564k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f7558e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f7562i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f7559f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7560g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f7561h = 0;

        C0095a() {
        }

        private float e(long j6) {
            long j7 = this.f7558e;
            if (j6 < j7) {
                return 0.0f;
            }
            long j8 = this.f7562i;
            if (j8 < 0 || j6 < j8) {
                return a.e((j6 - j7) / this.f7554a, 0.0f, 1.0f) * 0.5f;
            }
            float f6 = this.f7563j;
            return (1.0f - f6) + (f6 * a.e((j6 - j8) / this.f7564k, 0.0f, 1.0f));
        }

        private float g(float f6) {
            return ((-4.0f) * f6 * f6) + (f6 * 4.0f);
        }

        public void a() {
            if (this.f7559f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j6 = jCurrentAnimationTimeMillis - this.f7559f;
            this.f7559f = jCurrentAnimationTimeMillis;
            float f6 = j6 * fG;
            this.f7560g = (int) (this.f7556c * f6);
            this.f7561h = (int) (f6 * this.f7557d);
        }

        public int b() {
            return this.f7560g;
        }

        public int c() {
            return this.f7561h;
        }

        public int d() {
            float f6 = this.f7556c;
            return (int) (f6 / Math.abs(f6));
        }

        public int f() {
            float f6 = this.f7557d;
            return (int) (f6 / Math.abs(f6));
        }

        public boolean h() {
            return this.f7562i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f7562i + ((long) this.f7564k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f7564k = a.f((int) (jCurrentAnimationTimeMillis - this.f7558e), 0, this.f7555b);
            this.f7563j = e(jCurrentAnimationTimeMillis);
            this.f7562i = jCurrentAnimationTimeMillis;
        }

        public void j(int i6) {
            this.f7555b = i6;
        }

        public void k(int i6) {
            this.f7554a = i6;
        }

        public void l(float f6, float f7) {
            this.f7556c = f6;
            this.f7557d = f7;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f7558e = jCurrentAnimationTimeMillis;
            this.f7562i = -1L;
            this.f7559f = jCurrentAnimationTimeMillis;
            this.f7563j = 0.5f;
            this.f7560g = 0;
            this.f7561h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f7551o) {
                if (aVar.f7549m) {
                    aVar.f7549m = false;
                    aVar.f7537a.m();
                }
                C0095a c0095a = a.this.f7537a;
                if (c0095a.h() || !a.this.u()) {
                    a.this.f7551o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f7550n) {
                    aVar2.f7550n = false;
                    aVar2.c();
                }
                c0095a.a();
                a.this.j(c0095a.b(), c0095a.c());
                r0.f0(a.this.f7539c, this);
            }
        }
    }

    public a(View view) {
        this.f7539c = view;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = (int) ((1575.0f * f6) + 0.5f);
        o(f7, f7);
        float f8 = (int) ((f6 * 315.0f) + 0.5f);
        p(f8, f8);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f7536r);
        r(500);
        q(500);
    }

    private float d(int i6, float f6, float f7, float f8) {
        float fH = h(this.f7541e[i6], f7, this.f7542f[i6], f6);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f9 = this.f7545i[i6];
        float f10 = this.f7546j[i6];
        float f11 = this.f7547k[i6];
        float f12 = f9 * f8;
        return fH > 0.0f ? e(fH * f12, f10, f11) : -e((-fH) * f12, f10, f11);
    }

    static float e(float f6, float f7, float f8) {
        if (f6 > f8) {
            return f8;
        }
        return f6 < f7 ? f7 : f6;
    }

    static int f(int i6, int i7, int i8) {
        if (i6 > i8) {
            return i8;
        }
        return i6 < i7 ? i7 : i6;
    }

    private float g(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        int i6 = this.f7543g;
        if (i6 == 0 || i6 == 1) {
            if (f6 < f7) {
                if (f6 >= 0.0f) {
                    return 1.0f - (f6 / f7);
                }
                if (this.f7551o && i6 == 1) {
                    return 1.0f;
                }
            }
        } else if (i6 == 2 && f6 < 0.0f) {
            return f6 / (-f7);
        }
        return 0.0f;
    }

    private float h(float f6, float f7, float f8, float f9) {
        float interpolation;
        float fE = e(f6 * f7, 0.0f, f8);
        float fG = g(f7 - f9, fE) - g(f9, fE);
        if (fG < 0.0f) {
            interpolation = -this.f7538b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f7538b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f7549m) {
            this.f7551o = false;
        } else {
            this.f7537a.i();
        }
    }

    private void v() {
        int i6;
        if (this.f7540d == null) {
            this.f7540d = new b();
        }
        this.f7551o = true;
        this.f7549m = true;
        if (this.f7548l || (i6 = this.f7544h) <= 0) {
            this.f7540d.run();
        } else {
            r0.g0(this.f7539c, this.f7540d, i6);
        }
        this.f7548l = true;
    }

    public abstract boolean a(int i6);

    public abstract boolean b(int i6);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f7539c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i6, int i7);

    public a k(int i6) {
        this.f7544h = i6;
        return this;
    }

    public a l(int i6) {
        this.f7543g = i6;
        return this;
    }

    public a m(boolean z5) {
        if (this.f7552p && !z5) {
            i();
        }
        this.f7552p = z5;
        return this;
    }

    public a n(float f6, float f7) {
        float[] fArr = this.f7542f;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a o(float f6, float f7) {
        float[] fArr = this.f7547k;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f7552p) {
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
            return !this.f7553q && this.f7551o;
        }
        this.f7550n = true;
        this.f7548l = false;
        this.f7537a.l(d(0, motionEvent.getX(), view.getWidth(), this.f7539c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f7539c.getHeight()));
        if (!this.f7551o && u()) {
            v();
        }
        if (this.f7553q) {
        }
    }

    public a p(float f6, float f7) {
        float[] fArr = this.f7546j;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    public a q(int i6) {
        this.f7537a.j(i6);
        return this;
    }

    public a r(int i6) {
        this.f7537a.k(i6);
        return this;
    }

    public a s(float f6, float f7) {
        float[] fArr = this.f7541e;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a t(float f6, float f7) {
        float[] fArr = this.f7545i;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    boolean u() {
        C0095a c0095a = this.f7537a;
        int iF = c0095a.f();
        int iD = c0095a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
