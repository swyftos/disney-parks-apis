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

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f7353r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f7356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f7357d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7361h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f7366m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f7367n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f7368o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7369p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7370q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0095a f7354a = new C0095a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f7355b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f7358e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f7359f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f7362i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f7363j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f7364k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0095a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f7373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f7374d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f7380j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f7381k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f7375e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f7379i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f7376f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7377g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f7378h = 0;

        C0095a() {
        }

        private float e(long j6) {
            long j7 = this.f7375e;
            if (j6 < j7) {
                return 0.0f;
            }
            long j8 = this.f7379i;
            if (j8 < 0 || j6 < j8) {
                return a.e((j6 - j7) / this.f7371a, 0.0f, 1.0f) * 0.5f;
            }
            float f6 = this.f7380j;
            return (1.0f - f6) + (f6 * a.e((j6 - j8) / this.f7381k, 0.0f, 1.0f));
        }

        private float g(float f6) {
            return ((-4.0f) * f6 * f6) + (f6 * 4.0f);
        }

        public void a() {
            if (this.f7376f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j6 = jCurrentAnimationTimeMillis - this.f7376f;
            this.f7376f = jCurrentAnimationTimeMillis;
            float f6 = j6 * fG;
            this.f7377g = (int) (this.f7373c * f6);
            this.f7378h = (int) (f6 * this.f7374d);
        }

        public int b() {
            return this.f7377g;
        }

        public int c() {
            return this.f7378h;
        }

        public int d() {
            float f6 = this.f7373c;
            return (int) (f6 / Math.abs(f6));
        }

        public int f() {
            float f6 = this.f7374d;
            return (int) (f6 / Math.abs(f6));
        }

        public boolean h() {
            return this.f7379i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f7379i + ((long) this.f7381k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f7381k = a.f((int) (jCurrentAnimationTimeMillis - this.f7375e), 0, this.f7372b);
            this.f7380j = e(jCurrentAnimationTimeMillis);
            this.f7379i = jCurrentAnimationTimeMillis;
        }

        public void j(int i6) {
            this.f7372b = i6;
        }

        public void k(int i6) {
            this.f7371a = i6;
        }

        public void l(float f6, float f7) {
            this.f7373c = f6;
            this.f7374d = f7;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f7375e = jCurrentAnimationTimeMillis;
            this.f7379i = -1L;
            this.f7376f = jCurrentAnimationTimeMillis;
            this.f7380j = 0.5f;
            this.f7377g = 0;
            this.f7378h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f7368o) {
                if (aVar.f7366m) {
                    aVar.f7366m = false;
                    aVar.f7354a.m();
                }
                C0095a c0095a = a.this.f7354a;
                if (c0095a.h() || !a.this.u()) {
                    a.this.f7368o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f7367n) {
                    aVar2.f7367n = false;
                    aVar2.c();
                }
                c0095a.a();
                a.this.j(c0095a.b(), c0095a.c());
                r0.f0(a.this.f7356c, this);
            }
        }
    }

    public a(View view) {
        this.f7356c = view;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = (int) ((1575.0f * f6) + 0.5f);
        o(f7, f7);
        float f8 = (int) ((f6 * 315.0f) + 0.5f);
        p(f8, f8);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f7353r);
        r(500);
        q(500);
    }

    private float d(int i6, float f6, float f7, float f8) {
        float fH = h(this.f7358e[i6], f7, this.f7359f[i6], f6);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f9 = this.f7362i[i6];
        float f10 = this.f7363j[i6];
        float f11 = this.f7364k[i6];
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
        int i6 = this.f7360g;
        if (i6 == 0 || i6 == 1) {
            if (f6 < f7) {
                if (f6 >= 0.0f) {
                    return 1.0f - (f6 / f7);
                }
                if (this.f7368o && i6 == 1) {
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
            interpolation = -this.f7355b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f7355b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f7366m) {
            this.f7368o = false;
        } else {
            this.f7354a.i();
        }
    }

    private void v() {
        int i6;
        if (this.f7357d == null) {
            this.f7357d = new b();
        }
        this.f7368o = true;
        this.f7366m = true;
        if (this.f7365l || (i6 = this.f7361h) <= 0) {
            this.f7357d.run();
        } else {
            r0.g0(this.f7356c, this.f7357d, i6);
        }
        this.f7365l = true;
    }

    public abstract boolean a(int i6);

    public abstract boolean b(int i6);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f7356c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i6, int i7);

    public a k(int i6) {
        this.f7361h = i6;
        return this;
    }

    public a l(int i6) {
        this.f7360g = i6;
        return this;
    }

    public a m(boolean z5) {
        if (this.f7369p && !z5) {
            i();
        }
        this.f7369p = z5;
        return this;
    }

    public a n(float f6, float f7) {
        float[] fArr = this.f7359f;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a o(float f6, float f7) {
        float[] fArr = this.f7364k;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f7369p) {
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
            return !this.f7370q && this.f7368o;
        }
        this.f7367n = true;
        this.f7365l = false;
        this.f7354a.l(d(0, motionEvent.getX(), view.getWidth(), this.f7356c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f7356c.getHeight()));
        if (!this.f7368o && u()) {
            v();
        }
        if (this.f7370q) {
        }
    }

    public a p(float f6, float f7) {
        float[] fArr = this.f7363j;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    public a q(int i6) {
        this.f7354a.j(i6);
        return this;
    }

    public a r(int i6) {
        this.f7354a.k(i6);
        return this;
    }

    public a s(float f6, float f7) {
        float[] fArr = this.f7358e;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a t(float f6, float f7) {
        float[] fArr = this.f7362i;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    boolean u() {
        C0095a c0095a = this.f7354a;
        int iF = c0095a.f();
        int iD = c0095a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
