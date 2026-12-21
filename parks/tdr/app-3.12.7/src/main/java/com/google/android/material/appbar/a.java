package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p159m0.Q;

/* JADX INFO: compiled from: HeaderBehavior.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class a<V extends View> extends c<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f30500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f30501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f30506j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HeaderBehavior.java */
    private class RunnableC0291a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f30507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f30508b;

        RunnableC0291a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f30507a = coordinatorLayout;
            this.f30508b = v10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f30508b == null || (overScroller = a.this.f30501e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                a.this.N(this.f30507a, this.f30508b);
                return;
            }
            a aVar = a.this;
            aVar.P(this.f30507a, this.f30508b, aVar.f30501e.getCurrY());
            Q.c0(this.f30508b, this);
        }
    }

    public a() {
        this.f30503g = -1;
        this.f30505i = -1;
    }

    private void I() {
        if (this.f30506j == null) {
            this.f30506j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f30506j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f30506j.computeCurrentVelocity(1000);
                J(coordinatorLayout, v10, -L(v10), 0, this.f30506j.getYVelocity(this.f30503g));
                z10 = true;
            }
            this.f30502f = false;
            this.f30503g = -1;
            velocityTracker = this.f30506j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f30506j = null;
            }
            velocityTracker2 = this.f30506j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f30502f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f30503g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f30504h - y10;
            this.f30504h = y10;
            O(coordinatorLayout, v10, i10, K(v10), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f30503g = motionEvent.getPointerId(i11);
                this.f30504h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f30506j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f30502f || z10;
        z10 = false;
        this.f30502f = false;
        this.f30503g = -1;
        velocityTracker = this.f30506j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f30506j = null;
        }
        velocityTracker2 = this.f30506j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f30502f) {
        }
    }

    boolean H(V v10) {
        return false;
    }

    final boolean J(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, float f10) {
        Runnable runnable = this.f30500d;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.f30500d = null;
        }
        if (this.f30501e == null) {
            this.f30501e = new OverScroller(v10.getContext());
        }
        this.f30501e.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f30501e.computeScrollOffset()) {
            N(coordinatorLayout, v10);
            return false;
        }
        RunnableC0291a runnableC0291a = new RunnableC0291a(coordinatorLayout, v10);
        this.f30500d = runnableC0291a;
        Q.c0(v10, runnableC0291a);
        return true;
    }

    int K(V v10) {
        return -v10.getHeight();
    }

    int L(V v10) {
        return v10.getHeight();
    }

    int M() {
        return E();
    }

    final int O(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        return Q(coordinatorLayout, v10, M() - i10, i11, i12);
    }

    int P(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        return Q(coordinatorLayout, v10, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int Q(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int iB;
        int iE = E();
        if (i11 == 0 || iE < i11 || iE > i12 || iE == (iB = p080g0.a.b(i10, i11, i12))) {
            return 0;
        }
        G(iB);
        return iE - iB;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f30505i < 0) {
            this.f30505i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f30502f) {
            int i10 = this.f30503g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f30504h) > this.f30505i) {
                this.f30504h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f30503g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = H(v10) && coordinatorLayout.D(v10, x10, y11);
            this.f30502f = z10;
            if (z10) {
                this.f30504h = y11;
                this.f30503g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f30501e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f30501e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f30506j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30503g = -1;
        this.f30505i = -1;
    }

    void N(CoordinatorLayout coordinatorLayout, V v10) {
    }
}
