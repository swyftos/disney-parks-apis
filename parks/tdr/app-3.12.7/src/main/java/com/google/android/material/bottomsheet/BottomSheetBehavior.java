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
import p159m0.Q;
import p159m0.f0;
import p189o5.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final int f30594d0 = R$style.Widget_Design_BottomSheet_Modal;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ValueAnimator f30595A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f30596B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f30597C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f30598D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    float f30599E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f30600F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    float f30601G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f30602H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f30603I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f30604J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    int f30605K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f30606L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    p249t0.c f30607M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f30608N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f30609O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f30610P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f30611Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    int f30612R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    int f30613S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    WeakReference<V> f30614T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    WeakReference<View> f30615U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final ArrayList<f> f30616V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private VelocityTracker f30617W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    int f30618X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private int f30619Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    boolean f30620Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30621a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Map<View, Integer> f30622a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30623b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f30624b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30625c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final p249t0.c.AbstractC0493c f30626c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f30627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p189o5.g f30632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f30633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f30634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f30635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f30639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f30641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f30642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f30643t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f30644u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f30645v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f30646w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k f30647x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f30648y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final BottomSheetBehavior<V>.h f30649z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f30650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f30651b;

        a(View view, int i10) {
            this.f30650a = view;
            this.f30651b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.P0(this.f30650a, this.f30651b, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f30632i != null) {
                BottomSheetBehavior.this.f30632i.a0(fFloatValue);
            }
        }
    }

    class c implements o.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f30654a;

        c(boolean z10) {
            this.f30654a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.o.d
        public f0 a(View view, f0 f0Var, o.e eVar) {
            boolean z10;
            p015b0.f fVarF = f0Var.f(f0.k.e());
            p015b0.f fVarF2 = f0Var.f(f0.k.c());
            BottomSheetBehavior.this.f30646w = fVarF.f22482b;
            boolean zE = o.e(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f30638o) {
                BottomSheetBehavior.this.f30645v = f0Var.h();
                paddingBottom = eVar.f31269d + BottomSheetBehavior.this.f30645v;
            }
            if (BottomSheetBehavior.this.f30639p) {
                paddingLeft = (zE ? eVar.f31268c : eVar.f31266a) + fVarF.f22481a;
            }
            if (BottomSheetBehavior.this.f30640q) {
                paddingRight = (zE ? eVar.f31266a : eVar.f31268c) + fVarF.f22483c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f30642s) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = fVarF.f22481a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f30643t) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = fVarF.f22483c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f30644u) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = fVarF.f22482b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f30654a) {
                BottomSheetBehavior.this.f30636m = fVarF2.f22484d;
            }
            if (!BottomSheetBehavior.this.f30638o && !this.f30654a) {
                return f0Var;
            }
            BottomSheetBehavior.this.T0(false);
            return f0Var;
        }
    }

    class d extends p249t0.c.AbstractC0493c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f30656a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f30613S + bottomSheetBehavior.h0()) / 2;
        }

        @Override // p249t0.c.AbstractC0493c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // p249t0.c.AbstractC0493c
        public int b(View view, int i10, int i11) {
            int iH0 = BottomSheetBehavior.this.h0();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return p080g0.a.b(i10, iH0, bottomSheetBehavior.f30602H ? bottomSheetBehavior.f30613S : bottomSheetBehavior.f30600F);
        }

        @Override // p249t0.c.AbstractC0493c
        public int e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f30602H ? bottomSheetBehavior.f30613S : bottomSheetBehavior.f30600F;
        }

        @Override // p249t0.c.AbstractC0493c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f30604J) {
                BottomSheetBehavior.this.I0(1);
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.d0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // p249t0.c.AbstractC0493c
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f30602H && bottomSheetBehavior.M0(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > 500.0f) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f30623b || Math.abs(view.getTop() - BottomSheetBehavior.this.h0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f30598D)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f30623b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.f30598D;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f30600F)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.N0()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.f30600F) || BottomSheetBehavior.this.N0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f30597C) < Math.abs(top - BottomSheetBehavior.this.f30600F)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f30623b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f30598D) >= Math.abs(top2 - BottomSheetBehavior.this.f30600F) || BottomSheetBehavior.this.N0()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f30623b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f30656a;
                if (BottomSheetBehavior.this.N0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.K0(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f30613S)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f30598D) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.P0(view, i10, bottomSheetBehavior4.O0());
        }

        @Override // p249t0.c.AbstractC0493c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f30605K;
            if (i11 == 1 || bottomSheetBehavior.f30620Z) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f30618X == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f30615U;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f30656a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f30614T;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements p172n0.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f30658a;

        e(int i10) {
            this.f30658a = i10;
        }

        @Override // p172n0.k
        public boolean a(View view, n0.k.a aVar) {
            BottomSheetBehavior.this.H0(this.f30658a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f30621a = 0;
        this.f30623b = true;
        this.f30625c = false;
        this.f30634k = -1;
        this.f30635l = -1;
        this.f30649z = new h(this, null);
        this.f30599E = 0.5f;
        this.f30601G = -1.0f;
        this.f30604J = true;
        this.f30605K = 4;
        this.f30606L = 4;
        this.f30616V = new ArrayList<>();
        this.f30624b0 = -1;
        this.f30626c0 = new d();
    }

    private void J0(View view) {
        boolean z10 = (m0() || this.f30629f) ? false : true;
        if (this.f30638o || this.f30639p || this.f30640q || this.f30642s || this.f30643t || this.f30644u || z10) {
            o.a(view, new c(z10));
        }
    }

    private boolean L0() {
        if (this.f30607M != null) {
            return this.f30604J || this.f30605K == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(View view, int i10, boolean z10) {
        int iK0 = k0(i10);
        p249t0.c cVar = this.f30607M;
        if (cVar == null || (!z10 ? cVar.H(view, view.getLeft(), iK0) : cVar.F(view.getLeft(), iK0))) {
            I0(i10);
            return;
        }
        I0(2);
        R0(i10);
        this.f30649z.c(i10);
    }

    private void Q0() {
        V v10;
        WeakReference<V> weakReference = this.f30614T;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        Q.e0(v10, 524288);
        Q.e0(v10, 262144);
        Q.e0(v10, 1048576);
        int i10 = this.f30624b0;
        if (i10 != -1) {
            Q.e0(v10, i10);
        }
        if (!this.f30623b && this.f30605K != 6) {
            this.f30624b0 = V(v10, R$string.bottomsheet_action_expand_halfway, 6);
        }
        if (this.f30602H && this.f30605K != 5) {
            r0(v10, n0.h.a.f48719y, 5);
        }
        int i11 = this.f30605K;
        if (i11 == 3) {
            r0(v10, n0.h.a.f48718x, this.f30623b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            r0(v10, n0.h.a.f48717w, this.f30623b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            r0(v10, n0.h.a.f48718x, 4);
            r0(v10, n0.h.a.f48717w, 3);
        }
    }

    private void R0(int i10) {
        ValueAnimator valueAnimator;
        if (i10 == 2) {
            return;
        }
        boolean z10 = i10 == 3;
        if (this.f30648y != z10) {
            this.f30648y = z10;
            if (this.f30632i == null || (valueAnimator = this.f30595A) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f30595A.reverse();
                return;
            }
            float f10 = z10 ? 0.0f : 1.0f;
            this.f30595A.setFloatValues(1.0f - f10, f10);
            this.f30595A.start();
        }
    }

    private void S0(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f30614T;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f30622a0 != null) {
                    return;
                } else {
                    this.f30622a0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f30614T.get()) {
                    if (z10) {
                        this.f30622a0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f30625c) {
                            Q.v0(childAt, 4);
                        }
                    } else if (this.f30625c && (map = this.f30622a0) != null && map.containsKey(childAt)) {
                        Q.v0(childAt, this.f30622a0.get(childAt).intValue());
                    }
                }
            }
            if (!z10) {
                this.f30622a0 = null;
            } else if (this.f30625c) {
                this.f30614T.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0(boolean z10) {
        V v10;
        if (this.f30614T != null) {
            X();
            if (this.f30605K != 4 || (v10 = this.f30614T.get()) == null) {
                return;
            }
            if (z10) {
                H0(4);
            } else {
                v10.requestLayout();
            }
        }
    }

    private int V(V v10, int i10, int i11) {
        return Q.c(v10, v10.getResources().getString(i10), a0(i11));
    }

    private void X() {
        int iZ = Z();
        if (this.f30623b) {
            this.f30600F = Math.max(this.f30613S - iZ, this.f30597C);
        } else {
            this.f30600F = this.f30613S - iZ;
        }
    }

    private void Y() {
        this.f30598D = (int) (this.f30613S * (1.0f - this.f30599E));
    }

    private int Z() {
        int iMin;
        int i10;
        int i11;
        if (this.f30629f) {
            iMin = Math.min(Math.max(this.f30630g, this.f30613S - ((this.f30612R * 9) / 16)), this.f30611Q);
            i10 = this.f30645v;
        } else {
            if (!this.f30637n && !this.f30638o && (i11 = this.f30636m) > 0) {
                return Math.max(this.f30628e, i11 + this.f30631h);
            }
            iMin = this.f30628e;
            i10 = this.f30645v;
        }
        return iMin + i10;
    }

    private p172n0.k a0(int i10) {
        return new e(i10);
    }

    private void b0(Context context) {
        if (this.f30647x == null) {
            return;
        }
        p189o5.g gVar = new p189o5.g(this.f30647x);
        this.f30632i = gVar;
        gVar.O(context);
        ColorStateList colorStateList = this.f30633j;
        if (colorStateList != null) {
            this.f30632i.Z(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f30632i.setTint(typedValue.data);
    }

    private void c0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f30595A = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f30595A.addUpdateListener(new b());
    }

    public static <V extends View> BottomSheetBehavior<V> f0(V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) layoutParams).f();
        if (cVarF instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVarF;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private int g0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    private int k0(int i10) {
        if (i10 == 3) {
            return h0();
        }
        if (i10 == 4) {
            return this.f30600F;
        }
        if (i10 == 5) {
            return this.f30613S;
        }
        if (i10 == 6) {
            return this.f30598D;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float l0() {
        VelocityTracker velocityTracker = this.f30617W;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f30627d);
        return this.f30617W.getYVelocity(this.f30618X);
    }

    private boolean o0(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && Q.O(v10);
    }

    private void r0(V v10, n0.h.a aVar, int i10) {
        Q.g0(v10, aVar, null, a0(i10));
    }

    private void s0() {
        this.f30618X = -1;
        VelocityTracker velocityTracker = this.f30617W;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f30617W = null;
        }
    }

    private void t0(g gVar) {
        int i10 = this.f30621a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f30628e = gVar.f30661d;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f30623b = gVar.f30662e;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f30602H = gVar.f30663f;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f30603I = gVar.f30664g;
        }
    }

    private void u0(V v10, Runnable runnable) {
        if (o0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        this.f30609O = 0;
        this.f30610P = false;
        return (i10 & 2) != 0;
    }

    public void A0(boolean z10) {
        if (this.f30602H != z10) {
            this.f30602H = z10;
            if (!z10 && this.f30605K == 5) {
                H0(4);
            }
            Q0();
        }
    }

    public void B0(int i10) {
        this.f30635l = i10;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, V v10, View view, int i10) {
        WeakReference<View> weakReference;
        int i11 = 3;
        if (v10.getTop() == h0()) {
            I0(3);
            return;
        }
        if (!p0() || ((weakReference = this.f30615U) != null && view == weakReference.get() && this.f30610P)) {
            if (this.f30609O > 0) {
                if (!this.f30623b && v10.getTop() > this.f30598D) {
                    i11 = 6;
                }
            } else if (this.f30602H && M0(v10, l0())) {
                i11 = 5;
            } else if (this.f30609O == 0) {
                int top = v10.getTop();
                if (!this.f30623b) {
                    int i12 = this.f30598D;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f30600F)) {
                            if (N0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f30600F)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f30597C) >= Math.abs(top - this.f30600F)) {
                    i11 = 4;
                }
            } else {
                if (!this.f30623b) {
                    int top2 = v10.getTop();
                    if (Math.abs(top2 - this.f30598D) < Math.abs(top2 - this.f30600F)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            P0(v10, i11, false);
            this.f30610P = false;
        }
    }

    public void C0(int i10) {
        this.f30634k = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f30605K == 1 && actionMasked == 0) {
            return true;
        }
        if (L0()) {
            this.f30607M.z(motionEvent);
        }
        if (actionMasked == 0) {
            s0();
        }
        if (this.f30617W == null) {
            this.f30617W = VelocityTracker.obtain();
        }
        this.f30617W.addMovement(motionEvent);
        if (L0() && actionMasked == 2 && !this.f30608N && Math.abs(this.f30619Y - motionEvent.getY()) > this.f30607M.u()) {
            this.f30607M.b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f30608N;
    }

    public void D0(int i10) {
        E0(i10, false);
    }

    public final void E0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f30629f) {
                return;
            } else {
                this.f30629f = true;
            }
        } else {
            if (!this.f30629f && this.f30628e == i10) {
                return;
            }
            this.f30629f = false;
            this.f30628e = Math.max(0, i10);
        }
        T0(z10);
    }

    public void F0(int i10) {
        this.f30621a = i10;
    }

    public void G0(boolean z10) {
        this.f30603I = z10;
    }

    public void H0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f30602H && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f30623b && k0(i10) <= this.f30597C) ? 3 : i10;
        WeakReference<V> weakReference = this.f30614T;
        if (weakReference == null || weakReference.get() == null) {
            I0(i10);
        } else {
            V v10 = this.f30614T.get();
            u0(v10, new a(v10, i11));
        }
    }

    void I0(int i10) {
        V v10;
        if (this.f30605K == i10) {
            return;
        }
        this.f30605K = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f30602H && i10 == 5)) {
            this.f30606L = i10;
        }
        WeakReference<V> weakReference = this.f30614T;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            S0(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            S0(false);
        }
        R0(i10);
        for (int i11 = 0; i11 < this.f30616V.size(); i11++) {
            this.f30616V.get(i11).c(v10, i10);
        }
        Q0();
    }

    public boolean K0(long j10, float f10) {
        return false;
    }

    boolean M0(View view, float f10) {
        if (this.f30603I) {
            return true;
        }
        if (view.getTop() < this.f30600F) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f10 * 0.1f)) - ((float) this.f30600F)) / ((float) Z()) > 0.5f;
    }

    public boolean N0() {
        return false;
    }

    public boolean O0() {
        return true;
    }

    public void W(f fVar) {
        if (this.f30616V.contains(fVar)) {
            return;
        }
        this.f30616V.add(fVar);
    }

    void d0(int i10) {
        float f10;
        float fH0;
        V v10 = this.f30614T.get();
        if (v10 == null || this.f30616V.isEmpty()) {
            return;
        }
        int i11 = this.f30600F;
        if (i10 > i11 || i11 == h0()) {
            int i12 = this.f30600F;
            f10 = i12 - i10;
            fH0 = this.f30613S - i12;
        } else {
            int i13 = this.f30600F;
            f10 = i13 - i10;
            fH0 = i13 - h0();
        }
        float f11 = f10 / fH0;
        for (int i14 = 0; i14 < this.f30616V.size(); i14++) {
            this.f30616V.get(i14).b(v10, f11);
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
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewE0 = e0(viewGroup.getChildAt(i10));
            if (viewE0 != null) {
                return viewE0;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f30614T = null;
        this.f30607M = null;
    }

    public int h0() {
        if (this.f30623b) {
            return this.f30597C;
        }
        return Math.max(this.f30596B, this.f30641r ? 0 : this.f30646w);
    }

    p189o5.g i0() {
        return this.f30632i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f30614T = null;
        this.f30607M = null;
    }

    public int j0() {
        return this.f30605K;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        p249t0.c cVar;
        if (!v10.isShown() || !this.f30604J) {
            this.f30608N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s0();
        }
        if (this.f30617W == null) {
            this.f30617W = VelocityTracker.obtain();
        }
        this.f30617W.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f30619Y = (int) motionEvent.getY();
            if (this.f30605K != 2) {
                WeakReference<View> weakReference = this.f30615U;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.D(view, x10, this.f30619Y)) {
                    this.f30618X = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f30620Z = true;
                }
            }
            this.f30608N = this.f30618X == -1 && !coordinatorLayout.D(v10, x10, this.f30619Y);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f30620Z = false;
            this.f30618X = -1;
            if (this.f30608N) {
                this.f30608N = false;
                return false;
            }
        }
        if (!this.f30608N && (cVar = this.f30607M) != null && cVar.G(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f30615U;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f30608N || this.f30605K == 1 || coordinatorLayout.D(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f30607M == null || Math.abs(((float) this.f30619Y) - motionEvent.getY()) <= ((float) this.f30607M.u())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (Q.v(coordinatorLayout) && !Q.v(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f30614T == null) {
            this.f30630g = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            J0(v10);
            this.f30614T = new WeakReference<>(v10);
            p189o5.g gVar = this.f30632i;
            if (gVar != null) {
                Q.o0(v10, gVar);
                p189o5.g gVar2 = this.f30632i;
                float fT = this.f30601G;
                if (fT == -1.0f) {
                    fT = Q.t(v10);
                }
                gVar2.Y(fT);
                boolean z10 = this.f30605K == 3;
                this.f30648y = z10;
                this.f30632i.a0(z10 ? 0.0f : 1.0f);
            } else {
                ColorStateList colorStateList = this.f30633j;
                if (colorStateList != null) {
                    Q.p0(v10, colorStateList);
                }
            }
            Q0();
            if (Q.w(v10) == 0) {
                Q.v0(v10, 1);
            }
        }
        if (this.f30607M == null) {
            this.f30607M = p249t0.c.m(coordinatorLayout, this.f30626c0);
        }
        int top = v10.getTop();
        coordinatorLayout.K(v10, i10);
        this.f30612R = coordinatorLayout.getWidth();
        this.f30613S = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.f30611Q = height;
        int i11 = this.f30613S;
        int i12 = i11 - height;
        int i13 = this.f30646w;
        if (i12 < i13) {
            if (this.f30641r) {
                this.f30611Q = i11;
            } else {
                this.f30611Q = i11 - i13;
            }
        }
        this.f30597C = Math.max(0, i11 - this.f30611Q);
        Y();
        X();
        int i14 = this.f30605K;
        if (i14 == 3) {
            Q.V(v10, h0());
        } else if (i14 == 6) {
            Q.V(v10, this.f30598D);
        } else if (this.f30602H && i14 == 5) {
            Q.V(v10, this.f30613S);
        } else if (i14 == 4) {
            Q.V(v10, this.f30600F);
        } else if (i14 == 1 || i14 == 2) {
            Q.V(v10, top - v10.getTop());
        }
        this.f30615U = new WeakReference<>(e0(v10));
        for (int i15 = 0; i15 < this.f30616V.size(); i15++) {
            this.f30616V.get(i15).a(v10);
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(g0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f30634k, marginLayoutParams.width), g0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f30635l, marginLayoutParams.height));
        return true;
    }

    public boolean m0() {
        return this.f30637n;
    }

    public boolean n0() {
        return this.f30602H;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11) {
        WeakReference<View> weakReference;
        return p0() && (weakReference = this.f30615U) != null && view == weakReference.get() && (this.f30605K != 3 || super.o(coordinatorLayout, v10, view, f10, f11));
    }

    public boolean p0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f30615U;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!p0() || view == view2) {
            int top = v10.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < h0()) {
                    int iH0 = top - h0();
                    iArr[1] = iH0;
                    Q.V(v10, -iH0);
                    I0(3);
                } else {
                    if (!this.f30604J) {
                        return;
                    }
                    iArr[1] = i11;
                    Q.V(v10, -i11);
                    I0(1);
                }
            } else if (i11 < 0 && !view.canScrollVertically(-1)) {
                int i14 = this.f30600F;
                if (i13 > i14 && !this.f30602H) {
                    int i15 = top - i14;
                    iArr[1] = i15;
                    Q.V(v10, -i15);
                    I0(4);
                } else {
                    if (!this.f30604J) {
                        return;
                    }
                    iArr[1] = i11;
                    Q.V(v10, -i11);
                    I0(1);
                }
            }
            d0(v10.getTop());
            this.f30609O = i11;
            this.f30610P = true;
        }
    }

    public void q0(f fVar) {
        this.f30616V.remove(fVar);
    }

    public void v0(boolean z10) {
        this.f30604J = z10;
    }

    public void w0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f30596B = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, v10, gVar.a());
        t0(gVar);
        int i10 = gVar.f30660c;
        if (i10 == 1 || i10 == 2) {
            this.f30605K = 4;
            this.f30606L = 4;
        } else {
            this.f30605K = i10;
            this.f30606L = i10;
        }
    }

    public void x0(boolean z10) {
        if (this.f30623b == z10) {
            return;
        }
        this.f30623b = z10;
        if (this.f30614T != null) {
            X();
        }
        I0((this.f30623b && this.f30605K == 6) ? 3 : this.f30605K);
        Q0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v10) {
        return new g(super.y(coordinatorLayout, v10), (BottomSheetBehavior<?>) this);
    }

    public void y0(boolean z10) {
        this.f30637n = z10;
    }

    public void z0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f30599E = f10;
        if (this.f30614T != null) {
            Y();
        }
    }

    private class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f30665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f30666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f30667c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f30666b = false;
                p249t0.c cVar = BottomSheetBehavior.this.f30607M;
                if (cVar != null && cVar.k(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f30665a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f30605K == 2) {
                    bottomSheetBehavior.I0(hVar2.f30665a);
                }
            }
        }

        private h() {
            this.f30667c = new a();
        }

        void c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f30614T;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f30665a = i10;
            if (this.f30666b) {
                return;
            }
            Q.c0(BottomSheetBehavior.this.f30614T.get(), this.f30667c);
            this.f30666b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class g extends p236s0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f30660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f30661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f30662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f30663f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f30664g;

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
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f30660c = parcel.readInt();
            this.f30661d = parcel.readInt();
            this.f30662e = parcel.readInt() == 1;
            this.f30663f = parcel.readInt() == 1;
            this.f30664g = parcel.readInt() == 1;
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f30660c);
            parcel.writeInt(this.f30661d);
            parcel.writeInt(this.f30662e ? 1 : 0);
            parcel.writeInt(this.f30663f ? 1 : 0);
            parcel.writeInt(this.f30664g ? 1 : 0);
        }

        public g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f30660c = bottomSheetBehavior.f30605K;
            this.f30661d = ((BottomSheetBehavior) bottomSheetBehavior).f30628e;
            this.f30662e = ((BottomSheetBehavior) bottomSheetBehavior).f30623b;
            this.f30663f = bottomSheetBehavior.f30602H;
            this.f30664g = ((BottomSheetBehavior) bottomSheetBehavior).f30603I;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f30621a = 0;
        this.f30623b = true;
        this.f30625c = false;
        this.f30634k = -1;
        this.f30635l = -1;
        this.f30649z = new h(this, null);
        this.f30599E = 0.5f;
        this.f30601G = -1.0f;
        this.f30604J = true;
        this.f30605K = 4;
        this.f30606L = 4;
        this.f30616V = new ArrayList<>();
        this.f30624b0 = -1;
        this.f30626c0 = new d();
        this.f30631h = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_backgroundTint)) {
            this.f30633j = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.BottomSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f30647x = k.e(context, attributeSet, R$attr.bottomSheetStyle, f30594d0).m();
        }
        b0(context);
        c0();
        this.f30601G = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            C0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
            B0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxHeight, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            D0(i10);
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
        this.f30638o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f30639p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f30640q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f30641r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f30642s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f30643t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.f30644u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f30627d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static abstract class f {
        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);

        void a(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }
}
