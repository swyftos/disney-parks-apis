package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import p159m0.Q;

/* JADX INFO: compiled from: FastScroller.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class j extends RecyclerView.o implements RecyclerView.t {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f21734D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f21735E = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f21736A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Runnable f21737B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RecyclerView.u f21738C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f21741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f21742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f21745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f21746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f21747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f21748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f21749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f21750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f21751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f21752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f21753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f21754p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f21757s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f21764z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21755q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f21756r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f21758t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f21759u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21760v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21761w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f21762x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f21763y = new int[2];

    /* JADX INFO: compiled from: FastScroller.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.m(500);
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    class b extends RecyclerView.u {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            j.this.x(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21767a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f21767a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f21767a) {
                this.f21767a = false;
                return;
            }
            if (((Float) j.this.f21764z.getAnimatedValue()).floatValue() == 0.0f) {
                j jVar = j.this;
                jVar.f21736A = 0;
                jVar.u(0);
            } else {
                j jVar2 = j.this;
                jVar2.f21736A = 2;
                jVar2.r();
            }
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            j.this.f21741c.setAlpha(iFloatValue);
            j.this.f21742d.setAlpha(iFloatValue);
            j.this.r();
        }
    }

    j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f21764z = valueAnimatorOfFloat;
        this.f21736A = 0;
        this.f21737B = new a();
        this.f21738C = new b();
        this.f21741c = stateListDrawable;
        this.f21742d = drawable;
        this.f21745g = stateListDrawable2;
        this.f21746h = drawable2;
        this.f21743e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f21744f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f21747i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f21748j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f21739a = i11;
        this.f21740b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        f(recyclerView);
    }

    private void g() {
        this.f21757s.removeCallbacks(this.f21737B);
    }

    private void h() {
        this.f21757s.q1(this);
        this.f21757s.s1(this);
        this.f21757s.t1(this.f21738C);
        g();
    }

    private void i(Canvas canvas) {
        int i10 = this.f21756r;
        int i11 = this.f21747i;
        int i12 = i10 - i11;
        int i13 = this.f21753o;
        int i14 = this.f21752n;
        int i15 = i13 - (i14 / 2);
        this.f21745g.setBounds(0, 0, i14, i11);
        this.f21746h.setBounds(0, 0, this.f21755q, this.f21748j);
        canvas.translate(0.0f, i12);
        this.f21746h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f21745g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void j(Canvas canvas) {
        int i10 = this.f21755q;
        int i11 = this.f21743e;
        int i12 = i10 - i11;
        int i13 = this.f21750l;
        int i14 = this.f21749k;
        int i15 = i13 - (i14 / 2);
        this.f21741c.setBounds(0, 0, i11, i14);
        this.f21742d.setBounds(0, 0, this.f21744f, this.f21756r);
        if (!o()) {
            canvas.translate(i12, 0.0f);
            this.f21742d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f21741c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f21742d.draw(canvas);
        canvas.translate(this.f21743e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f21741c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f21743e, -i15);
    }

    private int[] k() {
        int[] iArr = this.f21763y;
        int i10 = this.f21740b;
        iArr[0] = i10;
        iArr[1] = this.f21755q - i10;
        return iArr;
    }

    private int[] l() {
        int[] iArr = this.f21762x;
        int i10 = this.f21740b;
        iArr[0] = i10;
        iArr[1] = this.f21756r - i10;
        return iArr;
    }

    private void n(float f10) {
        int[] iArrK = k();
        float fMax = Math.max(iArrK[0], Math.min(iArrK[1], f10));
        if (Math.abs(this.f21753o - fMax) < 2.0f) {
            return;
        }
        int iT = t(this.f21754p, fMax, iArrK, this.f21757s.computeHorizontalScrollRange(), this.f21757s.computeHorizontalScrollOffset(), this.f21755q);
        if (iT != 0) {
            this.f21757s.scrollBy(iT, 0);
        }
        this.f21754p = fMax;
    }

    private boolean o() {
        return Q.y(this.f21757s) == 1;
    }

    private void s(int i10) {
        g();
        this.f21757s.postDelayed(this.f21737B, i10);
    }

    private int t(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void v() {
        this.f21757s.o(this);
        this.f21757s.r(this);
        this.f21757s.s(this.f21738C);
    }

    private void y(float f10) {
        int[] iArrL = l();
        float fMax = Math.max(iArrL[0], Math.min(iArrL[1], f10));
        if (Math.abs(this.f21750l - fMax) < 2.0f) {
            return;
        }
        int iT = t(this.f21751m, fMax, iArrL, this.f21757s.computeVerticalScrollRange(), this.f21757s.computeVerticalScrollOffset(), this.f21756r);
        if (iT != 0) {
            this.f21757s.scrollBy(0, iT);
        }
        this.f21751m = fMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f21760v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zQ = q(motionEvent.getX(), motionEvent.getY());
            boolean zP = p(motionEvent.getX(), motionEvent.getY());
            if (zQ || zP) {
                if (zP) {
                    this.f21761w = 1;
                    this.f21754p = (int) motionEvent.getX();
                } else if (zQ) {
                    this.f21761w = 2;
                    this.f21751m = (int) motionEvent.getY();
                }
                u(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f21760v == 2) {
            this.f21751m = 0.0f;
            this.f21754p = 0.0f;
            u(1);
            this.f21761w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f21760v == 2) {
            w();
            if (this.f21761w == 1) {
                n(motionEvent.getX());
            }
            if (this.f21761w == 2) {
                y(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f21760v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zQ = q(motionEvent.getX(), motionEvent.getY());
        boolean zP = p(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zQ && !zP)) {
            return false;
        }
        if (zP) {
            this.f21761w = 1;
            this.f21754p = (int) motionEvent.getX();
        } else if (zQ) {
            this.f21761w = 2;
            this.f21751m = (int) motionEvent.getY();
        }
        u(2);
        return true;
    }

    public void f(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f21757s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            h();
        }
        this.f21757s = recyclerView;
        if (recyclerView != null) {
            v();
        }
    }

    void m(int i10) {
        int i11 = this.f21736A;
        if (i11 == 1) {
            this.f21764z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f21736A = 3;
        ValueAnimator valueAnimator = this.f21764z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f21764z.setDuration(i10);
        this.f21764z.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
        if (this.f21755q != this.f21757s.getWidth() || this.f21756r != this.f21757s.getHeight()) {
            this.f21755q = this.f21757s.getWidth();
            this.f21756r = this.f21757s.getHeight();
            u(0);
        } else if (this.f21736A != 0) {
            if (this.f21758t) {
                j(canvas);
            }
            if (this.f21759u) {
                i(canvas);
            }
        }
    }

    boolean p(float f10, float f11) {
        if (f11 < this.f21756r - this.f21747i) {
            return false;
        }
        int i10 = this.f21753o;
        int i11 = this.f21752n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    boolean q(float f10, float f11) {
        if (o()) {
            if (f10 > this.f21743e) {
                return false;
            }
        } else if (f10 < this.f21755q - this.f21743e) {
            return false;
        }
        int i10 = this.f21750l;
        int i11 = this.f21749k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    void r() {
        this.f21757s.invalidate();
    }

    void u(int i10) {
        if (i10 == 2 && this.f21760v != 2) {
            this.f21741c.setState(f21734D);
            g();
        }
        if (i10 == 0) {
            r();
        } else {
            w();
        }
        if (this.f21760v == 2 && i10 != 2) {
            this.f21741c.setState(f21735E);
            s(1200);
        } else if (i10 == 1) {
            s(1500);
        }
        this.f21760v = i10;
    }

    public void w() {
        int i10 = this.f21736A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f21764z.cancel();
            }
        }
        this.f21736A = 1;
        ValueAnimator valueAnimator = this.f21764z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f21764z.setDuration(500L);
        this.f21764z.setStartDelay(0L);
        this.f21764z.start();
    }

    void x(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f21757s.computeVerticalScrollRange();
        int i12 = this.f21756r;
        this.f21758t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f21739a;
        int iComputeHorizontalScrollRange = this.f21757s.computeHorizontalScrollRange();
        int i13 = this.f21755q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f21739a;
        this.f21759u = z10;
        boolean z11 = this.f21758t;
        if (!z11 && !z10) {
            if (this.f21760v != 0) {
                u(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f21750l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f21749k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f21759u) {
            float f11 = i13;
            this.f21753o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f21752n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f21760v;
        if (i14 == 0 || i14 == 1) {
            u(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void e(boolean z10) {
    }
}
