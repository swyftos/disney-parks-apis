package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import p159m0.Q;

/* JADX INFO: compiled from: AutoScrollHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f17946r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f17949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f17950d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17954h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f17959m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f17960n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f17961o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17962p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17963q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0208a f17947a = new C0208a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f17948b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f17951e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f17952f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f17955i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f17956j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f17957k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private static class C0208a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f17964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f17965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f17966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f17967d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f17973j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f17974k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f17968e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f17972i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f17969f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f17970g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f17971h = 0;

        C0208a() {
        }

        private float e(long j10) {
            long j11 = this.f17968e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f17972i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f17964a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f17973j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f17974k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f17969f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f17969f;
            this.f17969f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f17970g = (int) (this.f17966c * f10);
            this.f17971h = (int) (f10 * this.f17967d);
        }

        public int b() {
            return this.f17970g;
        }

        public int c() {
            return this.f17971h;
        }

        public int d() {
            float f10 = this.f17966c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f17967d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f17972i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f17972i + ((long) this.f17974k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f17974k = a.f((int) (jCurrentAnimationTimeMillis - this.f17968e), 0, this.f17965b);
            this.f17973j = e(jCurrentAnimationTimeMillis);
            this.f17972i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f17965b = i10;
        }

        public void k(int i10) {
            this.f17964a = i10;
        }

        public void l(float f10, float f11) {
            this.f17966c = f10;
            this.f17967d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f17968e = jCurrentAnimationTimeMillis;
            this.f17972i = -1L;
            this.f17969f = jCurrentAnimationTimeMillis;
            this.f17973j = 0.5f;
            this.f17970g = 0;
            this.f17971h = 0;
        }
    }

    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f17961o) {
                if (aVar.f17959m) {
                    aVar.f17959m = false;
                    aVar.f17947a.m();
                }
                C0208a c0208a = a.this.f17947a;
                if (c0208a.h() || !a.this.u()) {
                    a.this.f17961o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f17960n) {
                    aVar2.f17960n = false;
                    aVar2.c();
                }
                c0208a.a();
                a.this.j(c0208a.b(), c0208a.c());
                Q.c0(a.this.f17949c, this);
            }
        }
    }

    public a(View view) {
        this.f17949c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f17946r);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f17951e[i10], f11, this.f17952f[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f17955i[i10];
        float f14 = this.f17956j[i10];
        float f15 = this.f17957k[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f17953g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f17961o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f17948b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f17948b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f17959m) {
            this.f17961o = false;
        } else {
            this.f17947a.i();
        }
    }

    private void v() {
        int i10;
        if (this.f17950d == null) {
            this.f17950d = new b();
        }
        this.f17961o = true;
        this.f17959m = true;
        if (this.f17958l || (i10 = this.f17954h) <= 0) {
            this.f17950d.run();
        } else {
            Q.d0(this.f17949c, this.f17950d, i10);
        }
        this.f17958l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f17949c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f17954h = i10;
        return this;
    }

    public a l(int i10) {
        this.f17953g = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f17962p && !z10) {
            i();
        }
        this.f17962p = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f17952f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f17957k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f17962p) {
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
            return !this.f17963q && this.f17961o;
        }
        this.f17960n = true;
        this.f17958l = false;
        this.f17947a.l(d(0, motionEvent.getX(), view.getWidth(), this.f17949c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f17949c.getHeight()));
        if (!this.f17961o && u()) {
            v();
        }
        if (this.f17963q) {
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f17956j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f17947a.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f17947a.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f17951e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f17955i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0208a c0208a = this.f17947a;
        int iF = c0208a.f();
        int iD = c0208a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
