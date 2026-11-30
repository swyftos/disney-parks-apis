package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.q0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import pa0.i;
import pa0.n;
import u4.j;
import u4.m;
import z90.k;
import z90.l;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements ka0.b {
    private d a;
    private float b;
    private i c;
    private ColorStateList d;
    private n e;
    private final SideSheetBehavior<V>.c f;
    private float g;
    private boolean h;
    private int i;
    private int j;
    private a5.c k;
    private boolean l;
    private float m;
    private int n;
    private int o;
    private int p;
    private int q;
    private WeakReference<V> r;
    private WeakReference<View> s;
    private int t;
    private VelocityTracker u;
    private ka0.g v;
    private int w;
    private final Set<g> x;
    private final a5.c.c y;
    private static final int z = k.G;
    private static final int A = l.r;

    class a extends a5.c.c {
        a() {
        }

        public int a(View view, int i, int i2) {
            return n4.a.c(i, SideSheetBehavior.this.a.g(), SideSheetBehavior.this.a.f());
        }

        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        public int d(View view) {
            return SideSheetBehavior.this.n + SideSheetBehavior.this.k0();
        }

        public void j(int i) {
            if (i == 1 && SideSheetBehavior.this.h) {
                SideSheetBehavior.this.G0(1);
            }
        }

        public void k(View view, int i, int i2, int i3, int i4) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewF0 = SideSheetBehavior.this.f0();
            if (viewF0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewF0.getLayoutParams()) != null) {
                SideSheetBehavior.this.a.p(marginLayoutParams, view.getLeft(), view.getRight());
                viewF0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.a0(view, i);
        }

        public void l(View view, float f, float f2) {
            int iW = SideSheetBehavior.this.W(view, f, f2);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.L0(view, iW, sideSheetBehavior.K0());
        }

        public boolean m(View view, int i) {
            return (SideSheetBehavior.this.i == 1 || SideSheetBehavior.this.r == null || SideSheetBehavior.this.r.get() != view) ? false : true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.G0(5);
            if (SideSheetBehavior.this.r == null || SideSheetBehavior.this.r.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.r.get()).requestLayout();
        }
    }

    class c {
        private int a;
        private boolean b;
        private final Runnable c = new Runnable() { // from class: com.google.android.material.sidesheet.f
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(this.a);
            }
        };

        c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.b = false;
            if (SideSheetBehavior.this.k != null && SideSheetBehavior.this.k.k(true)) {
                cVar.b(cVar.a);
            } else if (SideSheetBehavior.this.i == 2) {
                SideSheetBehavior.this.G0(cVar.a);
            }
        }

        void b(int i) {
            if (SideSheetBehavior.this.r == null || SideSheetBehavior.this.r.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            ((View) SideSheetBehavior.this.r.get()).postOnAnimation(this.c);
            this.b = true;
        }
    }

    public SideSheetBehavior() {
        this.f = new c();
        this.h = true;
        this.i = 5;
        this.j = 5;
        this.m = 0.1f;
        this.t = -1;
        this.x = new LinkedHashSet();
        this.y = new a();
    }

    private void A0(V v, Runnable runnable) {
        if (v0(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void D0(int i) {
        d dVar = this.a;
        if (dVar == null || dVar.j() != i) {
            if (i == 0) {
                this.a = new com.google.android.material.sidesheet.b(this);
                if (this.e == null || s0()) {
                    return;
                }
                n.b bVarW = this.e.w();
                bVarW.H(0.0f).z(0.0f);
                O0(bVarW.m());
                return;
            }
            if (i == 1) {
                this.a = new com.google.android.material.sidesheet.a(this);
                if (this.e == null || r0()) {
                    return;
                }
                n.b bVarW2 = this.e.w();
                bVarW2.D(0.0f).v(0.0f);
                O0(bVarW2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i + ". Must be 0 or 1.");
        }
    }

    private void E0(V v, int i) {
        D0(Gravity.getAbsoluteGravity(v.getLayoutParams().c, i) == 3 ? 1 : 0);
    }

    private boolean H0() {
        if (this.k != null) {
            return this.h || this.i == 1;
        }
        return false;
    }

    public static /* synthetic */ boolean I(SideSheetBehavior sideSheetBehavior, int i, View view, m.a aVar) {
        sideSheetBehavior.F0(i);
        return true;
    }

    public static /* synthetic */ void J(SideSheetBehavior sideSheetBehavior, int i) {
        V v = sideSheetBehavior.r.get();
        if (v != null) {
            sideSheetBehavior.L0(v, i, false);
        }
    }

    private boolean J0(V v) {
        return (v.isShown() || q0.m(v) != null) && this.h;
    }

    public static /* synthetic */ void K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.a.o(marginLayoutParams, aa0.a.c(i, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(View view, int i, boolean z2) {
        if (!w0(view, i, z2)) {
            G0(i);
        } else {
            G0(2);
            this.f.b(i);
        }
    }

    private void M0() {
        V v;
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        q0.f0(v, 262144);
        q0.f0(v, 1048576);
        if (this.i != 5) {
            y0(v, j.a.y, 5);
        }
        if (this.i != 3) {
            y0(v, j.a.w, 3);
        }
    }

    private void N0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v = this.r.get();
        View viewF0 = f0();
        if (viewF0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewF0.getLayoutParams()) == null) {
            return;
        }
        this.a.o(marginLayoutParams, (int) ((this.n * v.getScaleX()) + this.q));
        viewF0.requestLayout();
    }

    private void O0(n nVar) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(nVar);
        }
    }

    private void P0(View view) {
        int i = this.i == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    private int U(int i, V v) {
        int i2 = this.i;
        if (i2 == 1 || i2 == 2) {
            return i - this.a.h(v);
        }
        if (i2 == 3) {
            return 0;
        }
        if (i2 == 5) {
            return this.a.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.i);
    }

    private float V(float f, float f2) {
        return Math.abs(f - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int W(View view, float f, float f2) {
        if (u0(f)) {
            return 3;
        }
        if (I0(view, f)) {
            return (this.a.m(f, f2) || this.a.l(view)) ? 5 : 3;
        }
        if (f != 0.0f && e.a(f, f2)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - g0()) < Math.abs(left - this.a.e()) ? 3 : 5;
    }

    private void X() {
        WeakReference<View> weakReference = this.s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.s = null;
    }

    private m Y(final int i) {
        return new m() { // from class: qa0.b
            public final boolean a(View view, m.a aVar) {
                return SideSheetBehavior.I(this.a, i, view, aVar);
            }
        };
    }

    private void Z(Context context) {
        if (this.e == null) {
            return;
        }
        i iVar = new i(this.e);
        this.c = iVar;
        iVar.W(context);
        ColorStateList colorStateList = this.d;
        if (colorStateList != null) {
            this.c.i0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(View view, int i) {
        if (this.x.isEmpty()) {
            return;
        }
        float fB = this.a.b(i);
        Iterator<g> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().b(view, fB);
        }
    }

    private void b0(View view) {
        if (q0.m(view) == null) {
            q0.n0(view, view.getResources().getString(z));
        }
    }

    private int c0(int i, int i2, int i3, int i4) {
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

    private ValueAnimator.AnimatorUpdateListener e0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewF0 = f0();
        if (viewF0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewF0.getLayoutParams()) == null) {
            return null;
        }
        final int iC = this.a.c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: qa0.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.K(this.a, marginLayoutParams, iC, viewF0, valueAnimator);
            }
        };
    }

    private int h0() {
        d dVar = this.a;
        return (dVar == null || dVar.j() == 0) ? 5 : 3;
    }

    private CoordinatorLayout.f q0() {
        V v;
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || (v = weakReference.get()) == null || !(v.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return v.getLayoutParams();
    }

    private boolean r0() {
        CoordinatorLayout.f fVarQ0 = q0();
        return fVarQ0 != null && ((ViewGroup.MarginLayoutParams) fVarQ0).leftMargin > 0;
    }

    private boolean s0() {
        CoordinatorLayout.f fVarQ0 = q0();
        return fVarQ0 != null && ((ViewGroup.MarginLayoutParams) fVarQ0).rightMargin > 0;
    }

    private boolean t0(MotionEvent motionEvent) {
        return H0() && V((float) this.w, motionEvent.getX()) > ((float) this.k.u());
    }

    private boolean u0(float f) {
        return this.a.k(f);
    }

    private boolean v0(V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && v.isAttachedToWindow();
    }

    private boolean w0(View view, int i, boolean z2) {
        int iL0 = l0(i);
        a5.c cVarP0 = p0();
        if (cVarP0 == null) {
            return false;
        }
        if (z2) {
            return cVarP0.F(iL0, view.getTop());
        }
        return cVarP0.H(view, iL0, view.getTop());
    }

    private void x0(CoordinatorLayout coordinatorLayout) {
        int i;
        View viewFindViewById;
        if (this.s != null || (i = this.t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i)) == null) {
            return;
        }
        this.s = new WeakReference<>(viewFindViewById);
    }

    private void y0(V v, j.a aVar, int i) {
        q0.h0(v, aVar, (CharSequence) null, Y(i));
    }

    private void z0() {
        VelocityTracker velocityTracker = this.u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.u = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void B(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.a() != null) {
            super.B(coordinatorLayout, v, savedState.a());
        }
        int i = savedState.c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.i = i;
        this.j = i;
    }

    public void B0(int i) {
        this.t = i;
        X();
        WeakReference<V> weakReference = this.r;
        if (weakReference != null) {
            V v = weakReference.get();
            if (i == -1 || !v.isLaidOut()) {
                return;
            }
            v.requestLayout();
        }
    }

    public Parcelable C(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.C(coordinatorLayout, v), (SideSheetBehavior<?>) this);
    }

    public void C0(boolean z2) {
        this.h = z2;
    }

    public void F0(final int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null) {
            G0(i);
        } else {
            A0(this.r.get(), new Runnable() { // from class: qa0.a
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.J(this.a, i);
                }
            });
        }
    }

    void G0(int i) {
        V v;
        if (this.i == i) {
            return;
        }
        this.i = i;
        if (i == 3 || i == 5) {
            this.j = i;
        }
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        P0(v);
        Iterator<g> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(v, i);
        }
        M0();
    }

    public boolean H(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.i == 1 && actionMasked == 0) {
            return true;
        }
        if (H0()) {
            this.k.z(motionEvent);
        }
        if (actionMasked == 0) {
            z0();
        }
        if (this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        this.u.addMovement(motionEvent);
        if (H0() && actionMasked == 2 && !this.l && t0(motionEvent)) {
            this.k.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.l;
    }

    boolean I0(View view, float f) {
        return this.a.n(view, f);
    }

    public boolean K0() {
        return true;
    }

    public void a(androidx.activity.e eVar) {
        ka0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        gVar.j(eVar);
    }

    public void b(androidx.activity.e eVar) {
        ka0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        gVar.l(eVar, h0());
        N0();
    }

    public void c() {
        ka0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        androidx.activity.e eVarC = gVar.c();
        if (eVarC == null || Build.VERSION.SDK_INT < 34) {
            F0(5);
        } else {
            this.v.h(eVarC, h0(), new b(), e0());
        }
    }

    public void d() {
        ka0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        gVar.f();
    }

    int d0() {
        return this.n;
    }

    public View f0() {
        WeakReference<View> weakReference = this.s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int g0() {
        return this.a.d();
    }

    public float i0() {
        return this.m;
    }

    float j0() {
        return 0.5f;
    }

    public void k(CoordinatorLayout.f fVar) {
        super.k(fVar);
        this.r = null;
        this.k = null;
        this.v = null;
    }

    int k0() {
        return this.q;
    }

    int l0(int i) {
        if (i == 3) {
            return g0();
        }
        if (i == 5) {
            return this.a.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i);
    }

    int m0() {
        return this.p;
    }

    public void n() {
        super.n();
        this.r = null;
        this.k = null;
        this.v = null;
    }

    int n0() {
        return this.o;
    }

    public boolean o(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        a5.c cVar;
        if (!J0(v)) {
            this.l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z0();
        }
        if (this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        this.u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.l) {
            this.l = false;
            return false;
        }
        return (this.l || (cVar = this.k) == null || !cVar.G(motionEvent)) ? false : true;
    }

    int o0() {
        return 500;
    }

    public boolean p(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.r == null) {
            this.r = new WeakReference<>(v);
            this.v = new ka0.g(v);
            i iVar = this.c;
            if (iVar != null) {
                v.setBackground(iVar);
                i iVar2 = this.c;
                float elevation = this.g;
                if (elevation == -1.0f) {
                    elevation = v.getElevation();
                }
                iVar2.h0(elevation);
            } else {
                ColorStateList colorStateList = this.d;
                if (colorStateList != null) {
                    q0.q0(v, colorStateList);
                }
            }
            P0(v);
            M0();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
            b0(v);
        }
        E0(v, i);
        if (this.k == null) {
            this.k = a5.c.m(coordinatorLayout, this.y);
        }
        int iH = this.a.h(v);
        coordinatorLayout.I(v, i);
        this.o = coordinatorLayout.getWidth();
        this.p = this.a.i(coordinatorLayout);
        this.n = v.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        this.q = marginLayoutParams != null ? this.a.a(marginLayoutParams) : 0;
        q0.V(v, U(iH, v));
        x0(coordinatorLayout);
        for (g gVar : this.x) {
            if (gVar instanceof g) {
                gVar.c(v);
            }
        }
        return true;
    }

    a5.c p0() {
        return this.k;
    }

    public boolean q(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(c0(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, -1, marginLayoutParams.width), c0(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, -1, marginLayoutParams.height));
        return true;
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final int c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt();
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.c = ((SideSheetBehavior) sideSheetBehavior).i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new c();
        this.h = true;
        this.i = 5;
        this.j = 5;
        this.m = 0.1f;
        this.t = -1;
        this.x = new LinkedHashSet();
        this.y = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z90.m.l6);
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.n6)) {
            this.d = ma0.c.a(context, typedArrayObtainStyledAttributes, z90.m.n6);
        }
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.q6)) {
            this.e = n.e(context, attributeSet, 0, A).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.p6)) {
            B0(typedArrayObtainStyledAttributes.getResourceId(z90.m.p6, -1));
        }
        Z(context);
        this.g = typedArrayObtainStyledAttributes.getDimension(z90.m.m6, -1.0f);
        C0(typedArrayObtainStyledAttributes.getBoolean(z90.m.o6, true));
        typedArrayObtainStyledAttributes.recycle();
        this.b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
