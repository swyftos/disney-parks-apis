package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import n0.Q;
import n0.f0;
import p043p5.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    private static final int d0 = R$style.Widget_Design_BottomSheet_Modal;
    private ValueAnimator A;
    int B;
    int C;
    int D;
    float E;
    int F;
    float G;
    boolean H;
    private boolean I;
    private boolean J;
    int K;
    int L;
    u0.c M;
    private boolean N;
    private int O;
    private boolean P;
    private int Q;
    int R;
    int S;
    WeakReference<V> T;
    WeakReference<View> U;
    private final ArrayList<f> V;
    private VelocityTracker W;
    int X;
    private int Y;
    boolean Z;
    private int a;
    private Map<View, Integer> a0;
    private boolean b;
    private int b0;
    private boolean c;
    private final u0.c.c c0;
    private float d;
    private int e;
    private boolean f;
    private int g;
    private int h;
    private p043p5.g i;
    private ColorStateList j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private int v;
    private int w;
    private k x;
    private boolean y;
    private final BottomSheetBehavior<V>.h z;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int b;

        a(View view, int i) {
            this.a = view;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.P0(this.a, this.b, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.i != null) {
                BottomSheetBehavior.this.i.a0(fFloatValue);
            }
        }
    }

    class c implements o.d {
        final /* synthetic */ boolean a;

        c(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.o.d
        public f0 a(View view, f0 f0Var, o.e eVar) {
            boolean z;
            c0.f fVarF = f0Var.f(f0.k.e());
            c0.f fVarF2 = f0Var.f(f0.k.c());
            BottomSheetBehavior.this.w = fVarF.b;
            boolean zE = o.e(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.o) {
                BottomSheetBehavior.this.v = f0Var.h();
                paddingBottom = eVar.d + BottomSheetBehavior.this.v;
            }
            if (BottomSheetBehavior.this.p) {
                paddingLeft = (zE ? eVar.c : eVar.a) + fVarF.a;
            }
            if (BottomSheetBehavior.this.q) {
                paddingRight = (zE ? eVar.a : eVar.c) + fVarF.c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z2 = true;
            if (BottomSheetBehavior.this.s) {
                int i = marginLayoutParams.leftMargin;
                int i2 = fVarF.a;
                if (i != i2) {
                    marginLayoutParams.leftMargin = i2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (BottomSheetBehavior.this.t) {
                int i3 = marginLayoutParams.rightMargin;
                int i4 = fVarF.c;
                if (i3 != i4) {
                    marginLayoutParams.rightMargin = i4;
                    z = true;
                }
            }
            if (BottomSheetBehavior.this.u) {
                int i9 = marginLayoutParams.topMargin;
                int i10 = fVarF.b;
                if (i9 != i10) {
                    marginLayoutParams.topMargin = i10;
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.a) {
                BottomSheetBehavior.this.m = fVarF2.d;
            }
            if (!BottomSheetBehavior.this.o && !this.a) {
                return f0Var;
            }
            BottomSheetBehavior.this.T0(false);
            return f0Var;
        }
    }

    class d extends u0.c.c {
        private long a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.S + bottomSheetBehavior.h0()) / 2;
        }

        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        public int b(View view, int i, int i2) {
            int iH0 = BottomSheetBehavior.this.h0();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return h0.a.b(i, iH0, bottomSheetBehavior.H ? bottomSheetBehavior.S : bottomSheetBehavior.F);
        }

        public int e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.H ? bottomSheetBehavior.S : bottomSheetBehavior.F;
        }

        public void j(int i) {
            if (i == 1 && BottomSheetBehavior.this.J) {
                BottomSheetBehavior.this.I0(1);
            }
        }

        public void k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.d0(i2);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        public void l(View view, float f, float f2) {
            int i = 6;
            if (f2 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.H && bottomSheetBehavior.M0(view, f2)) {
                    if ((Math.abs(f) < Math.abs(f2) && f2 > 500.0f) || n(view)) {
                        i = 5;
                    } else if (BottomSheetBehavior.this.b || Math.abs(view.getTop() - BottomSheetBehavior.this.h0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.D)) {
                        i = 3;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i2 = bottomSheetBehavior2.D;
                        if (top < i2) {
                            if (top < Math.abs(top - bottomSheetBehavior2.F)) {
                                i = 3;
                            } else if (BottomSheetBehavior.this.N0()) {
                                i = 4;
                            }
                        } else if (Math.abs(top - i2) >= Math.abs(top - BottomSheetBehavior.this.F) || BottomSheetBehavior.this.N0()) {
                            i = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.C) < Math.abs(top - BottomSheetBehavior.this.F)) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                } else if (BottomSheetBehavior.this.b) {
                    i = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.D) >= Math.abs(top2 - BottomSheetBehavior.this.F) || BottomSheetBehavior.this.N0()) {
                        i = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.b) {
                i = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                if (BottomSheetBehavior.this.N0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.K0(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.S)) {
                        i = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.D) {
                }
                i = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.P0(view, i, bottomSheetBehavior4.O0());
        }

        public boolean m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.K;
            if (i2 == 1 || bottomSheetBehavior.Z) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.X == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.U;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.T;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements o0.k {
        final /* synthetic */ int a;

        e(int i) {
            this.a = i;
        }

        public boolean a(View view, o0.k.a aVar) {
            BottomSheetBehavior.this.H0(this.a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.c = false;
        this.k = -1;
        this.l = -1;
        this.z = new h(this, null);
        this.E = 0.5f;
        this.G = -1.0f;
        this.J = true;
        this.K = 4;
        this.L = 4;
        this.V = new ArrayList<>();
        this.b0 = -1;
        this.c0 = new d();
    }

    private void J0(View view) {
        boolean z = (m0() || this.f) ? false : true;
        if (this.o || this.p || this.q || this.s || this.t || this.u || z) {
            o.a(view, new c(z));
        }
    }

    private boolean L0() {
        if (this.M != null) {
            return this.J || this.K == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(View view, int i, boolean z) {
        int iK0 = k0(i);
        u0.c cVar = this.M;
        if (cVar == null || (!z ? cVar.H(view, view.getLeft(), iK0) : cVar.F(view.getLeft(), iK0))) {
            I0(i);
            return;
        }
        I0(2);
        R0(i);
        this.z.c(i);
    }

    private void Q0() {
        V v;
        WeakReference<V> weakReference = this.T;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        Q.e0(v, 524288);
        Q.e0(v, 262144);
        Q.e0(v, 1048576);
        int i = this.b0;
        if (i != -1) {
            Q.e0(v, i);
        }
        if (!this.b && this.K != 6) {
            this.b0 = V(v, R$string.bottomsheet_action_expand_halfway, 6);
        }
        if (this.H && this.K != 5) {
            r0(v, o0.h.a.y, 5);
        }
        int i2 = this.K;
        if (i2 == 3) {
            r0(v, o0.h.a.x, this.b ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            r0(v, o0.h.a.w, this.b ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            r0(v, o0.h.a.x, 4);
            r0(v, o0.h.a.w, 3);
        }
    }

    private void R0(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.y != z) {
            this.y = z;
            if (this.i == null || (valueAnimator = this.A) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.A.reverse();
                return;
            }
            float f2 = z ? 0.0f : 1.0f;
            this.A.setFloatValues(1.0f - f2, f2);
            this.A.start();
        }
    }

    private void S0(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.T;
        if (weakReference == null) {
            return;
        }
        CoordinatorLayout parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.a0 != null) {
                    return;
                } else {
                    this.a0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.T.get()) {
                    if (z) {
                        this.a0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.c) {
                            Q.v0(childAt, 4);
                        }
                    } else if (this.c && (map = this.a0) != null && map.containsKey(childAt)) {
                        Q.v0(childAt, this.a0.get(childAt).intValue());
                    }
                }
            }
            if (!z) {
                this.a0 = null;
            } else if (this.c) {
                this.T.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0(boolean z) {
        V v;
        if (this.T != null) {
            X();
            if (this.K != 4 || (v = this.T.get()) == null) {
                return;
            }
            if (z) {
                H0(4);
            } else {
                v.requestLayout();
            }
        }
    }

    private int V(V v, int i, int i2) {
        return Q.c(v, v.getResources().getString(i), a0(i2));
    }

    private void X() {
        int iZ = Z();
        if (this.b) {
            this.F = Math.max(this.S - iZ, this.C);
        } else {
            this.F = this.S - iZ;
        }
    }

    private void Y() {
        this.D = (int) (this.S * (1.0f - this.E));
    }

    private int Z() {
        int iMin;
        int i;
        int i2;
        if (this.f) {
            iMin = Math.min(Math.max(this.g, this.S - ((this.R * 9) / 16)), this.Q);
            i = this.v;
        } else {
            if (!this.n && !this.o && (i2 = this.m) > 0) {
                return Math.max(this.e, i2 + this.h);
            }
            iMin = this.e;
            i = this.v;
        }
        return iMin + i;
    }

    private o0.k a0(int i) {
        return new e(i);
    }

    private void b0(Context context) {
        if (this.x == null) {
            return;
        }
        p043p5.g gVar = new p043p5.g(this.x);
        this.i = gVar;
        gVar.O(context);
        ColorStateList colorStateList = this.j;
        if (colorStateList != null) {
            this.i.Z(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.i.setTint(typedValue.data);
    }

    private void c0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.A.addUpdateListener(new b());
    }

    public static <V extends View> BottomSheetBehavior<V> f0(V v) {
        CoordinatorLayout.f layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c cVarF = layoutParams.f();
        if (cVarF instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVarF;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private int g0(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    private int k0(int i) {
        if (i == 3) {
            return h0();
        }
        if (i == 4) {
            return this.F;
        }
        if (i == 5) {
            return this.S;
        }
        if (i == 6) {
            return this.D;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i);
    }

    private float l0() {
        VelocityTracker velocityTracker = this.W;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.d);
        return this.W.getYVelocity(this.X);
    }

    private boolean o0(V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && Q.O(v);
    }

    private void r0(V v, o0.h.a aVar, int i) {
        Q.g0(v, aVar, (CharSequence) null, a0(i));
    }

    private void s0() {
        this.X = -1;
        VelocityTracker velocityTracker = this.W;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.W = null;
        }
    }

    private void t0(g gVar) {
        int i = this.a;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.e = gVar.d;
        }
        if (i == -1 || (i & 2) == 2) {
            this.b = gVar.e;
        }
        if (i == -1 || (i & 4) == 4) {
            this.H = gVar.f;
        }
        if (i == -1 || (i & 8) == 8) {
            this.I = gVar.g;
        }
    }

    private void u0(V v, Runnable runnable) {
        if (o0(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    public boolean A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.O = 0;
        this.P = false;
        return (i & 2) != 0;
    }

    public void A0(boolean z) {
        if (this.H != z) {
            this.H = z;
            if (!z && this.K == 5) {
                H0(4);
            }
            Q0();
        }
    }

    public void B0(int i) {
        this.l = i;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    public void C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        WeakReference<View> weakReference;
        int i2 = 3;
        if (v.getTop() == h0()) {
            I0(3);
            return;
        }
        if (!p0() || ((weakReference = this.U) != null && view == weakReference.get() && this.P)) {
            if (this.O > 0) {
                if (!this.b && v.getTop() > this.D) {
                    i2 = 6;
                }
            } else if (this.H && M0(v, l0())) {
                i2 = 5;
            } else if (this.O == 0) {
                int top = v.getTop();
                if (!this.b) {
                    int i3 = this.D;
                    if (top < i3) {
                        if (top >= Math.abs(top - this.F)) {
                            if (N0()) {
                                i2 = 4;
                            } else {
                                i2 = 6;
                            }
                        }
                    } else if (Math.abs(top - i3) < Math.abs(top - this.F)) {
                        i2 = 6;
                    } else {
                        i2 = 4;
                    }
                } else if (Math.abs(top - this.C) >= Math.abs(top - this.F)) {
                    i2 = 4;
                }
            } else {
                if (!this.b) {
                    int top2 = v.getTop();
                    if (Math.abs(top2 - this.D) < Math.abs(top2 - this.F)) {
                        i2 = 6;
                    }
                }
                i2 = 4;
            }
            P0(v, i2, false);
            this.P = false;
        }
    }

    public void C0(int i) {
        this.k = i;
    }

    public boolean D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.K == 1 && actionMasked == 0) {
            return true;
        }
        if (L0()) {
            this.M.z(motionEvent);
        }
        if (actionMasked == 0) {
            s0();
        }
        if (this.W == null) {
            this.W = VelocityTracker.obtain();
        }
        this.W.addMovement(motionEvent);
        if (L0() && actionMasked == 2 && !this.N && Math.abs(this.Y - motionEvent.getY()) > this.M.u()) {
            this.M.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.N;
    }

    public void D0(int i) {
        E0(i, false);
    }

    public final void E0(int i, boolean z) {
        if (i == -1) {
            if (this.f) {
                return;
            } else {
                this.f = true;
            }
        } else {
            if (!this.f && this.e == i) {
                return;
            }
            this.f = false;
            this.e = Math.max(0, i);
        }
        T0(z);
    }

    public void F0(int i) {
        this.a = i;
    }

    public void G0(boolean z) {
        this.I = z;
    }

    public void H0(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.H && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && k0(i) <= this.C) ? 3 : i;
        WeakReference<V> weakReference = this.T;
        if (weakReference == null || weakReference.get() == null) {
            I0(i);
        } else {
            V v = this.T.get();
            u0(v, new a(v, i2));
        }
    }

    void I0(int i) {
        V v;
        if (this.K == i) {
            return;
        }
        this.K = i;
        if (i == 4 || i == 3 || i == 6 || (this.H && i == 5)) {
            this.L = i;
        }
        WeakReference<V> weakReference = this.T;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            S0(true);
        } else if (i == 6 || i == 5 || i == 4) {
            S0(false);
        }
        R0(i);
        for (int i2 = 0; i2 < this.V.size(); i2++) {
            this.V.get(i2).c(v, i);
        }
        Q0();
    }

    public boolean K0(long j, float f2) {
        return false;
    }

    boolean M0(View view, float f2) {
        if (this.I) {
            return true;
        }
        if (view.getTop() < this.F) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f2 * 0.1f)) - ((float) this.F)) / ((float) Z()) > 0.5f;
    }

    public boolean N0() {
        return false;
    }

    public boolean O0() {
        return true;
    }

    public void W(f fVar) {
        if (this.V.contains(fVar)) {
            return;
        }
        this.V.add(fVar);
    }

    void d0(int i) {
        float f2;
        float fH0;
        V v = this.T.get();
        if (v == null || this.V.isEmpty()) {
            return;
        }
        int i2 = this.F;
        if (i > i2 || i2 == h0()) {
            int i3 = this.F;
            f2 = i3 - i;
            fH0 = this.S - i3;
        } else {
            int i4 = this.F;
            f2 = i4 - i;
            fH0 = i4 - h0();
        }
        float f3 = f2 / fH0;
        for (int i9 = 0; i9 < this.V.size(); i9++) {
            this.V.get(i9).b(v, f3);
        }
    }

    View e0(View view) {
        if (Q.Q(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewE0 = e0(viewGroup.getChildAt(i));
            if (viewE0 != null) {
                return viewE0;
            }
        }
        return null;
    }

    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.T = null;
        this.M = null;
    }

    public int h0() {
        if (this.b) {
            return this.C;
        }
        return Math.max(this.B, this.r ? 0 : this.w);
    }

    p043p5.g i0() {
        return this.i;
    }

    public void j() {
        super.j();
        this.T = null;
        this.M = null;
    }

    public int j0() {
        return this.K;
    }

    public boolean k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        u0.c cVar;
        if (!v.isShown() || !this.J) {
            this.N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s0();
        }
        if (this.W == null) {
            this.W = VelocityTracker.obtain();
        }
        this.W.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.Y = (int) motionEvent.getY();
            if (this.K != 2) {
                WeakReference<View> weakReference = this.U;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.D(view, x, this.Y)) {
                    this.X = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.Z = true;
                }
            }
            this.N = this.X == -1 && !coordinatorLayout.D(v, x, this.Y);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.Z = false;
            this.X = -1;
            if (this.N) {
                this.N = false;
                return false;
            }
        }
        if (!this.N && (cVar = this.M) != null && cVar.G(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.U;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.N || this.K == 1 || coordinatorLayout.D(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.M == null || Math.abs(((float) this.Y) - motionEvent.getY()) <= ((float) this.M.u())) ? false : true;
    }

    public boolean l(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (Q.v(coordinatorLayout) && !Q.v(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.T == null) {
            this.g = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            J0(v);
            this.T = new WeakReference<>(v);
            p043p5.g gVar = this.i;
            if (gVar != null) {
                Q.o0(v, gVar);
                p043p5.g gVar2 = this.i;
                float fT = this.G;
                if (fT == -1.0f) {
                    fT = Q.t(v);
                }
                gVar2.Y(fT);
                boolean z = this.K == 3;
                this.y = z;
                this.i.a0(z ? 0.0f : 1.0f);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    Q.p0(v, colorStateList);
                }
            }
            Q0();
            if (Q.w(v) == 0) {
                Q.v0(v, 1);
            }
        }
        if (this.M == null) {
            this.M = u0.c.m(coordinatorLayout, this.c0);
        }
        int top = v.getTop();
        coordinatorLayout.K(v, i);
        this.R = coordinatorLayout.getWidth();
        this.S = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.Q = height;
        int i2 = this.S;
        int i3 = i2 - height;
        int i4 = this.w;
        if (i3 < i4) {
            if (this.r) {
                this.Q = i2;
            } else {
                this.Q = i2 - i4;
            }
        }
        this.C = Math.max(0, i2 - this.Q);
        Y();
        X();
        int i9 = this.K;
        if (i9 == 3) {
            Q.V(v, h0());
        } else if (i9 == 6) {
            Q.V(v, this.D);
        } else if (this.H && i9 == 5) {
            Q.V(v, this.S);
        } else if (i9 == 4) {
            Q.V(v, this.F);
        } else if (i9 == 1 || i9 == 2) {
            Q.V(v, top - v.getTop());
        }
        this.U = new WeakReference<>(e0(v));
        for (int i10 = 0; i10 < this.V.size(); i10++) {
            this.V.get(i10).a(v);
        }
        return true;
    }

    public boolean m(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(g0(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.k, marginLayoutParams.width), g0(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, this.l, marginLayoutParams.height));
        return true;
    }

    public boolean m0() {
        return this.n;
    }

    public boolean n0() {
        return this.H;
    }

    public boolean o(CoordinatorLayout coordinatorLayout, V v, View view, float f2, float f3) {
        WeakReference<View> weakReference;
        return p0() && (weakReference = this.U) != null && view == weakReference.get() && (this.K != 3 || super.o(coordinatorLayout, v, view, f2, f3));
    }

    public boolean p0() {
        return true;
    }

    public void q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.U;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!p0() || view == view2) {
            int top = v.getTop();
            int i4 = top - i2;
            if (i2 > 0) {
                if (i4 < h0()) {
                    int iH0 = top - h0();
                    iArr[1] = iH0;
                    Q.V(v, -iH0);
                    I0(3);
                } else {
                    if (!this.J) {
                        return;
                    }
                    iArr[1] = i2;
                    Q.V(v, -i2);
                    I0(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                int i9 = this.F;
                if (i4 > i9 && !this.H) {
                    int i10 = top - i9;
                    iArr[1] = i10;
                    Q.V(v, -i10);
                    I0(4);
                } else {
                    if (!this.J) {
                        return;
                    }
                    iArr[1] = i2;
                    Q.V(v, -i2);
                    I0(1);
                }
            }
            d0(v.getTop());
            this.O = i2;
            this.P = true;
        }
    }

    public void q0(f fVar) {
        this.V.remove(fVar);
    }

    public void v0(boolean z) {
        this.J = z;
    }

    public void w0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.B = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, v, gVar.a());
        t0(gVar);
        int i = gVar.c;
        if (i == 1 || i == 2) {
            this.K = 4;
            this.L = 4;
        } else {
            this.K = i;
            this.L = i;
        }
    }

    public void x0(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.T != null) {
            X();
        }
        I0((this.b && this.K == 6) ? 3 : this.K);
        Q0();
    }

    public Parcelable y(CoordinatorLayout coordinatorLayout, V v) {
        return new g(super.y(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    public void y0(boolean z) {
        this.n = z;
    }

    public void z0(float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.E = f2;
        if (this.T != null) {
            Y();
        }
    }

    private class h {
        private int a;
        private boolean b;
        private final Runnable c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.b = false;
                u0.c cVar = BottomSheetBehavior.this.M;
                if (cVar != null && cVar.k(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.K == 2) {
                    bottomSheetBehavior.I0(hVar2.a);
                }
            }
        }

        private h() {
            this.c = new a();
        }

        void c(int i) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.T;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            Q.c0(BottomSheetBehavior.this.T.get(), this.c);
            this.b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class g extends t0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();
        final int c;
        int d;
        boolean e;
        boolean f;
        boolean g;

        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i) {
                return new g[i];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt() == 1;
            this.f = parcel.readInt() == 1;
            this.g = parcel.readInt() == 1;
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.g ? 1 : 0);
        }

        public g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.c = bottomSheetBehavior.K;
            this.d = ((BottomSheetBehavior) bottomSheetBehavior).e;
            this.e = ((BottomSheetBehavior) bottomSheetBehavior).b;
            this.f = bottomSheetBehavior.H;
            this.g = ((BottomSheetBehavior) bottomSheetBehavior).I;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = 0;
        this.b = true;
        this.c = false;
        this.k = -1;
        this.l = -1;
        this.z = new h(this, null);
        this.E = 0.5f;
        this.G = -1.0f;
        this.J = true;
        this.K = 4;
        this.L = 4;
        this.V = new ArrayList<>();
        this.b0 = -1;
        this.c0 = new d();
        this.h = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_backgroundTint)) {
            this.j = p034m5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.BottomSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.x = k.e(context, attributeSet, R$attr.bottomSheetStyle, d0).m();
        }
        b0(context);
        c0();
        this.G = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            C0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
            B0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxHeight, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            D0(i);
        } else {
            D0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        }
        A0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        y0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        x0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        G0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        v0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        F0(typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        z0(typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            w0(typedValuePeekValue2.data);
        } else {
            w0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        }
        this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        this.d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static abstract class f {
        public abstract void b(View view, float f);

        public abstract void c(View view, int i);

        void a(View view) {
        }
    }

    public void t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i9, int[] iArr) {
    }
}
