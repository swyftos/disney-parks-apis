package androidx.recyclerview.widget;

import Ta.Q;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;

/* JADX INFO: compiled from: FastScroller.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class j extends RecyclerView.o implements RecyclerView.t {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f12382D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f12383E = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f12384A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Runnable f12385B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RecyclerView.u f12386C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f12389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f12390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f12393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f12394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f12395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f12396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f12397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f12399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f12400n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f12401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f12402p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f12405s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f12412z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12403q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12404r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f12406t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f12407u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12408v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12409w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f12410x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f12411y = new int[2];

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
        public void b(RecyclerView recyclerView, int i5, int i6) {
            j.this.x(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12415a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12415a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f12415a) {
                this.f12415a = false;
                return;
            }
            if (((Float) j.this.f12412z.getAnimatedValue()).floatValue() == 0.0f) {
                j jVar = j.this;
                jVar.f12384A = 0;
                jVar.u(0);
            } else {
                j jVar2 = j.this;
                jVar2.f12384A = 2;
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
            j.this.f12389c.setAlpha(iFloatValue);
            j.this.f12390d.setAlpha(iFloatValue);
            j.this.r();
        }
    }

    j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i5, int i6, int i7) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f12412z = valueAnimatorOfFloat;
        this.f12384A = 0;
        this.f12385B = new a();
        this.f12386C = new b();
        this.f12389c = stateListDrawable;
        this.f12390d = drawable;
        this.f12393g = stateListDrawable2;
        this.f12394h = drawable2;
        this.f12391e = Math.max(i5, stateListDrawable.getIntrinsicWidth());
        this.f12392f = Math.max(i5, drawable.getIntrinsicWidth());
        this.f12395i = Math.max(i5, stateListDrawable2.getIntrinsicWidth());
        this.f12396j = Math.max(i5, drawable2.getIntrinsicWidth());
        this.f12387a = i6;
        this.f12388b = i7;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        f(recyclerView);
    }

    private void g() {
        this.f12405s.removeCallbacks(this.f12385B);
    }

    private void h() {
        this.f12405s.q1(this);
        this.f12405s.s1(this);
        this.f12405s.t1(this.f12386C);
        g();
    }

    private void i(Canvas canvas) {
        int i5 = this.f12404r;
        int i6 = this.f12395i;
        int i7 = i5 - i6;
        int i8 = this.f12401o;
        int i9 = this.f12400n;
        int i10 = i8 - (i9 / 2);
        this.f12393g.setBounds(0, 0, i9, i6);
        this.f12394h.setBounds(0, 0, this.f12403q, this.f12396j);
        canvas.translate(0.0f, i7);
        this.f12394h.draw(canvas);
        canvas.translate(i10, 0.0f);
        this.f12393g.draw(canvas);
        canvas.translate(-i10, -i7);
    }

    private void j(Canvas canvas) {
        int i5 = this.f12403q;
        int i6 = this.f12391e;
        int i7 = i5 - i6;
        int i8 = this.f12398l;
        int i9 = this.f12397k;
        int i10 = i8 - (i9 / 2);
        this.f12389c.setBounds(0, 0, i6, i9);
        this.f12390d.setBounds(0, 0, this.f12392f, this.f12404r);
        if (!o()) {
            canvas.translate(i7, 0.0f);
            this.f12390d.draw(canvas);
            canvas.translate(0.0f, i10);
            this.f12389c.draw(canvas);
            canvas.translate(-i7, -i10);
            return;
        }
        this.f12390d.draw(canvas);
        canvas.translate(this.f12391e, i10);
        canvas.scale(-1.0f, 1.0f);
        this.f12389c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f12391e, -i10);
    }

    private int[] k() {
        int[] iArr = this.f12411y;
        int i5 = this.f12388b;
        iArr[0] = i5;
        iArr[1] = this.f12403q - i5;
        return iArr;
    }

    private int[] l() {
        int[] iArr = this.f12410x;
        int i5 = this.f12388b;
        iArr[0] = i5;
        iArr[1] = this.f12404r - i5;
        return iArr;
    }

    private void n(float f5) {
        int[] iArrK = k();
        float fMax = Math.max(iArrK[0], Math.min(iArrK[1], f5));
        if (Math.abs(this.f12401o - fMax) < 2.0f) {
            return;
        }
        int iT = t(this.f12402p, fMax, iArrK, this.f12405s.computeHorizontalScrollRange(), this.f12405s.computeHorizontalScrollOffset(), this.f12403q);
        if (iT != 0) {
            this.f12405s.scrollBy(iT, 0);
        }
        this.f12402p = fMax;
    }

    private boolean o() {
        return Q.y(this.f12405s) == 1;
    }

    private void s(int i5) {
        g();
        this.f12405s.postDelayed(this.f12385B, i5);
    }

    private int t(float f5, float f6, int[] iArr, int i5, int i6, int i7) {
        int i8 = iArr[1] - iArr[0];
        if (i8 == 0) {
            return 0;
        }
        int i9 = i5 - i7;
        int i10 = (int) (((f6 - f5) / i8) * i9);
        int i11 = i6 + i10;
        if (i11 >= i9 || i11 < 0) {
            return 0;
        }
        return i10;
    }

    private void v() {
        this.f12405s.n(this);
        this.f12405s.q(this);
        this.f12405s.r(this.f12386C);
    }

    private void y(float f5) {
        int[] iArrL = l();
        float fMax = Math.max(iArrL[0], Math.min(iArrL[1], f5));
        if (Math.abs(this.f12398l - fMax) < 2.0f) {
            return;
        }
        int iT = t(this.f12399m, fMax, iArrL, this.f12405s.computeVerticalScrollRange(), this.f12405s.computeVerticalScrollOffset(), this.f12404r);
        if (iT != 0) {
            this.f12405s.scrollBy(0, iT);
        }
        this.f12399m = fMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f12408v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zQ = q(motionEvent.getX(), motionEvent.getY());
            boolean zP = p(motionEvent.getX(), motionEvent.getY());
            if (zQ || zP) {
                if (zP) {
                    this.f12409w = 1;
                    this.f12402p = (int) motionEvent.getX();
                } else if (zQ) {
                    this.f12409w = 2;
                    this.f12399m = (int) motionEvent.getY();
                }
                u(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f12408v == 2) {
            this.f12399m = 0.0f;
            this.f12402p = 0.0f;
            u(1);
            this.f12409w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f12408v == 2) {
            w();
            if (this.f12409w == 1) {
                n(motionEvent.getX());
            }
            if (this.f12409w == 2) {
                y(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i5 = this.f12408v;
        if (i5 != 1) {
            return i5 == 2;
        }
        boolean zQ = q(motionEvent.getX(), motionEvent.getY());
        boolean zP = p(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zQ && !zP)) {
            return false;
        }
        if (zP) {
            this.f12409w = 1;
            this.f12402p = (int) motionEvent.getX();
        } else if (zQ) {
            this.f12409w = 2;
            this.f12399m = (int) motionEvent.getY();
        }
        u(2);
        return true;
    }

    public void f(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f12405s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            h();
        }
        this.f12405s = recyclerView;
        if (recyclerView != null) {
            v();
        }
    }

    void m(int i5) {
        int i6 = this.f12384A;
        if (i6 == 1) {
            this.f12412z.cancel();
        } else if (i6 != 2) {
            return;
        }
        this.f12384A = 3;
        ValueAnimator valueAnimator = this.f12412z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f12412z.setDuration(i5);
        this.f12412z.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b5) {
        if (this.f12403q != this.f12405s.getWidth() || this.f12404r != this.f12405s.getHeight()) {
            this.f12403q = this.f12405s.getWidth();
            this.f12404r = this.f12405s.getHeight();
            u(0);
        } else if (this.f12384A != 0) {
            if (this.f12406t) {
                j(canvas);
            }
            if (this.f12407u) {
                i(canvas);
            }
        }
    }

    boolean p(float f5, float f6) {
        if (f6 < this.f12404r - this.f12395i) {
            return false;
        }
        int i5 = this.f12401o;
        int i6 = this.f12400n;
        return f5 >= ((float) (i5 - (i6 / 2))) && f5 <= ((float) (i5 + (i6 / 2)));
    }

    boolean q(float f5, float f6) {
        if (o()) {
            if (f5 > this.f12391e) {
                return false;
            }
        } else if (f5 < this.f12403q - this.f12391e) {
            return false;
        }
        int i5 = this.f12398l;
        int i6 = this.f12397k;
        return f6 >= ((float) (i5 - (i6 / 2))) && f6 <= ((float) (i5 + (i6 / 2)));
    }

    void r() {
        this.f12405s.invalidate();
    }

    void u(int i5) {
        if (i5 == 2 && this.f12408v != 2) {
            this.f12389c.setState(f12382D);
            g();
        }
        if (i5 == 0) {
            r();
        } else {
            w();
        }
        if (this.f12408v == 2 && i5 != 2) {
            this.f12389c.setState(f12383E);
            s(1200);
        } else if (i5 == 1) {
            s(1500);
        }
        this.f12408v = i5;
    }

    public void w() {
        int i5 = this.f12384A;
        if (i5 != 0) {
            if (i5 != 3) {
                return;
            } else {
                this.f12412z.cancel();
            }
        }
        this.f12384A = 1;
        ValueAnimator valueAnimator = this.f12412z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f12412z.setDuration(500L);
        this.f12412z.setStartDelay(0L);
        this.f12412z.start();
    }

    void x(int i5, int i6) {
        int iComputeVerticalScrollRange = this.f12405s.computeVerticalScrollRange();
        int i7 = this.f12404r;
        this.f12406t = iComputeVerticalScrollRange - i7 > 0 && i7 >= this.f12387a;
        int iComputeHorizontalScrollRange = this.f12405s.computeHorizontalScrollRange();
        int i8 = this.f12403q;
        boolean z4 = iComputeHorizontalScrollRange - i8 > 0 && i8 >= this.f12387a;
        this.f12407u = z4;
        boolean z5 = this.f12406t;
        if (!z5 && !z4) {
            if (this.f12408v != 0) {
                u(0);
                return;
            }
            return;
        }
        if (z5) {
            float f5 = i7;
            this.f12398l = (int) ((f5 * (i6 + (f5 / 2.0f))) / iComputeVerticalScrollRange);
            this.f12397k = Math.min(i7, (i7 * i7) / iComputeVerticalScrollRange);
        }
        if (this.f12407u) {
            float f6 = i8;
            this.f12401o = (int) ((f6 * (i5 + (f6 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f12400n = Math.min(i8, (i8 * i8) / iComputeHorizontalScrollRange);
        }
        int i9 = this.f12408v;
        if (i9 == 0 || i9 == 1) {
            u(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void e(boolean z4) {
    }
}
