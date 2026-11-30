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
import androidx.core.view.r0;
import androidx.customview.view.AbsSavedState;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.sidesheet.SideSheetBehavior;
import gb0.i;
import gb0.n;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import qa0.k;
import qa0.l;
import y4.j;
import y4.m;

/* JADX INFO: loaded from: classes30.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements bb0.b {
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
    private androidx.customview.widget.c k;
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
    private bb0.g v;
    private int w;
    private final Set<g> x;
    private final androidx.customview.widget.c.c y;
    private static final int z = k.side_sheet_accessibility_pane_title;
    private static final int A = l.Widget_Material3_SideSheet;

    class a extends androidx.customview.widget.c.c {
        a() {
        }

        public int a(View view, int i, int i2) {
            return r4.a.c(i, SideSheetBehavior.this.a.g(), SideSheetBehavior.this.a.f());
        }

        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        public int d(View view) {
            return SideSheetBehavior.this.n + SideSheetBehavior.this.x();
        }

        public void j(int i) {
            if (i == 1 && SideSheetBehavior.this.h) {
                SideSheetBehavior.this.setStateInternal(1);
            }
        }

        public void k(View view, int i, int i2, int i3, int i4) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewU = SideSheetBehavior.this.u();
            if (viewU != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewU.getLayoutParams()) != null) {
                SideSheetBehavior.this.a.p(marginLayoutParams, view.getLeft(), view.getRight());
                viewU.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.q(view, i);
        }

        public void l(View view, float f, float f2) {
            int iO = SideSheetBehavior.this.o(view, f, f2);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.startSettling(view, iO, sideSheetBehavior.shouldSkipSmoothAnimation());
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
            SideSheetBehavior.this.setStateInternal(5);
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
            if (SideSheetBehavior.this.k != null && SideSheetBehavior.this.k.m(true)) {
                cVar.b(cVar.a);
            } else if (SideSheetBehavior.this.i == 2) {
                SideSheetBehavior.this.setStateInternal(cVar.a);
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

    private CoordinatorLayout.f C() {
        V v;
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || (v = weakReference.get()) == null || !(v.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return v.getLayoutParams();
    }

    private boolean D() {
        CoordinatorLayout.f fVarC = C();
        return fVarC != null && ((ViewGroup.MarginLayoutParams) fVarC).leftMargin > 0;
    }

    private boolean E() {
        CoordinatorLayout.f fVarC = C();
        return fVarC != null && ((ViewGroup.MarginLayoutParams) fVarC).rightMargin > 0;
    }

    private boolean F(MotionEvent motionEvent) {
        return shouldHandleDraggingWithHelper() && n((float) this.w, motionEvent.getX()) > ((float) this.k.z());
    }

    private boolean G(float f) {
        return this.a.k(f);
    }

    private boolean H(V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && v.isAttachedToWindow();
    }

    private boolean I(View view, int i, boolean z2) {
        int iY = y(i);
        androidx.customview.widget.c cVarB = B();
        if (cVarB == null) {
            return false;
        }
        if (z2) {
            return cVarB.O(iY, view.getTop());
        }
        return cVarB.Q(view, iY, view.getTop());
    }

    private void J(CoordinatorLayout coordinatorLayout) {
        int i;
        View viewFindViewById;
        if (this.s != null || (i = this.t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i)) == null) {
            return;
        }
        this.s = new WeakReference<>(viewFindViewById);
    }

    private void K() {
        VelocityTracker velocityTracker = this.u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.u = null;
        }
    }

    private void M(int i) {
        d dVar = this.a;
        if (dVar == null || dVar.j() != i) {
            if (i == 0) {
                this.a = new com.google.android.material.sidesheet.b(this);
                if (this.e == null || E()) {
                    return;
                }
                n.b bVarW = this.e.w();
                bVarW.H(BitmapDescriptorFactory.HUE_RED).z(BitmapDescriptorFactory.HUE_RED);
                Q(bVarW.m());
                return;
            }
            if (i == 1) {
                this.a = new com.google.android.material.sidesheet.a(this);
                if (this.e == null || D()) {
                    return;
                }
                n.b bVarW2 = this.e.w();
                bVarW2.D(BitmapDescriptorFactory.HUE_RED).v(BitmapDescriptorFactory.HUE_RED);
                Q(bVarW2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i + ". Must be 0 or 1.");
        }
    }

    private void N(V v, int i) {
        M(Gravity.getAbsoluteGravity(v.getLayoutParams().c, i) == 3 ? 1 : 0);
    }

    private boolean O(V v) {
        return (v.isShown() || r0.n(v) != null) && this.h;
    }

    private void P() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v = this.r.get();
        View viewU = u();
        if (viewU == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewU.getLayoutParams()) == null) {
            return;
        }
        this.a.o(marginLayoutParams, (int) ((this.n * v.getScaleX()) + this.q));
        viewU.requestLayout();
    }

    private void Q(n nVar) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(nVar);
        }
    }

    private void R(View view) {
        int i = this.i == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public static /* synthetic */ boolean a(SideSheetBehavior sideSheetBehavior, int i, View view, m.a aVar) {
        sideSheetBehavior.setState(i);
        return true;
    }

    public static /* synthetic */ void b(SideSheetBehavior sideSheetBehavior, int i) {
        V v = sideSheetBehavior.r.get();
        if (v != null) {
            sideSheetBehavior.startSettling(v, i, false);
        }
    }

    public static /* synthetic */ void c(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.a.o(marginLayoutParams, ra0.a.c(i, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    private m createAccessibilityViewCommandForState(final int i) {
        return new m() { // from class: hb0.b
            public final boolean a(View view, m.a aVar) {
                return SideSheetBehavior.a(this.a, i, view, aVar);
            }
        };
    }

    private void createMaterialShapeDrawableIfNeeded(Context context) {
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

    private int getChildMeasureSpec(int i, int i2, int i3, int i4) {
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

    private int m(int i, V v) {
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

    private float n(float f, float f2) {
        return Math.abs(f - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o(View view, float f, float f2) {
        if (G(f)) {
            return 3;
        }
        if (shouldHide(view, f)) {
            return (this.a.m(f, f2) || this.a.l(view)) ? 5 : 3;
        }
        if (f != BitmapDescriptorFactory.HUE_RED && e.a(f, f2)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - getExpandedOffset()) < Math.abs(left - this.a.e()) ? 3 : 5;
    }

    private void p() {
        WeakReference<View> weakReference = this.s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(View view, int i) {
        if (this.x.isEmpty()) {
            return;
        }
        float fB = this.a.b(i);
        Iterator<g> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().b(view, fB);
        }
    }

    private void r(View view) {
        if (r0.n(view) == null) {
            r0.p0(view, view.getResources().getString(z));
        }
    }

    private void replaceAccessibilityActionForState(V v, j.a aVar, int i) {
        r0.j0(v, aVar, (CharSequence) null, createAccessibilityViewCommandForState(i));
    }

    private void runAfterLayout(V v, Runnable runnable) {
        if (H(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    private boolean shouldHandleDraggingWithHelper() {
        if (this.k != null) {
            return this.h || this.i == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSettling(View view, int i, boolean z2) {
        if (!I(view, i, z2)) {
            setStateInternal(i);
        } else {
            setStateInternal(2);
            this.f.b(i);
        }
    }

    private ValueAnimator.AnimatorUpdateListener t() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewU = u();
        if (viewU == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewU.getLayoutParams()) == null) {
            return null;
        }
        final int iC = this.a.c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: hb0.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.c(this.a, marginLayoutParams, iC, viewU, valueAnimator);
            }
        };
    }

    private void updateAccessibilityActions() {
        V v;
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        r0.h0(v, 262144);
        r0.h0(v, ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        if (this.i != 5) {
            replaceAccessibilityActionForState(v, j.a.y, 5);
        }
        if (this.i != 3) {
            replaceAccessibilityActionForState(v, j.a.w, 3);
        }
    }

    private int v() {
        d dVar = this.a;
        return (dVar == null || dVar.j() == 0) ? 5 : 3;
    }

    int A() {
        return this.o;
    }

    androidx.customview.widget.c B() {
        return this.k;
    }

    public void L(int i) {
        this.t = i;
        p();
        WeakReference<V> weakReference = this.r;
        if (weakReference != null) {
            V v = weakReference.get();
            if (i == -1 || !v.isLaidOut()) {
                return;
            }
            v.requestLayout();
        }
    }

    @Override // bb0.b
    public void cancelBackProgress() {
        bb0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        gVar.f();
    }

    public int getExpandedOffset() {
        return this.a.d();
    }

    public float getHideFriction() {
        return this.m;
    }

    int getSignificantVelocityThreshold() {
        return 500;
    }

    @Override // bb0.b
    public void handleBackInvoked() {
        bb0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        androidx.activity.e eVarC = gVar.c();
        if (eVarC == null || Build.VERSION.SDK_INT < 34) {
            setState(5);
        } else {
            this.v.h(eVarC, v(), new b(), t());
        }
    }

    public void onAttachedToLayoutParams(CoordinatorLayout.f fVar) {
        super.onAttachedToLayoutParams(fVar);
        this.r = null;
        this.k = null;
        this.v = null;
    }

    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.r = null;
        this.k = null;
        this.v = null;
    }

    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        androidx.customview.widget.c cVar;
        if (!O(v)) {
            this.l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            K();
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
        return (this.l || (cVar = this.k) == null || !cVar.P(motionEvent)) ? false : true;
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.r == null) {
            this.r = new WeakReference<>(v);
            this.v = new bb0.g(v);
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
                    r0.s0(v, colorStateList);
                }
            }
            R(v);
            updateAccessibilityActions();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
            r(v);
        }
        N(v, i);
        if (this.k == null) {
            this.k = androidx.customview.widget.c.o(coordinatorLayout, this.y);
        }
        int iH = this.a.h(v);
        coordinatorLayout.onLayoutChild(v, i);
        this.o = coordinatorLayout.getWidth();
        this.p = this.a.i(coordinatorLayout);
        this.n = v.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        this.q = marginLayoutParams != null ? this.a.a(marginLayoutParams) : 0;
        r0.X(v, m(iH, v));
        J(coordinatorLayout);
        for (g gVar : this.x) {
            if (gVar instanceof g) {
                gVar.c(v);
            }
        }
        return true;
    }

    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(getChildMeasureSpec(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, -1, marginLayoutParams.width), getChildMeasureSpec(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.a() != null) {
            super.onRestoreInstanceState(coordinatorLayout, v, savedState.a());
        }
        int i = savedState.c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.i = i;
        this.j = i;
    }

    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), (SideSheetBehavior<?>) this);
    }

    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.i == 1 && actionMasked == 0) {
            return true;
        }
        if (shouldHandleDraggingWithHelper()) {
            this.k.F(motionEvent);
        }
        if (actionMasked == 0) {
            K();
        }
        if (this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        this.u.addMovement(motionEvent);
        if (shouldHandleDraggingWithHelper() && actionMasked == 2 && !this.l && F(motionEvent)) {
            this.k.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.l;
    }

    int s() {
        return this.n;
    }

    public void setDraggable(boolean z2) {
        this.h = z2;
    }

    public void setState(final int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference<V> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null) {
            setStateInternal(i);
        } else {
            runAfterLayout(this.r.get(), new Runnable() { // from class: hb0.a
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.b(this.a, i);
                }
            });
        }
    }

    void setStateInternal(int i) {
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
        R(v);
        Iterator<g> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(v, i);
        }
        updateAccessibilityActions();
    }

    boolean shouldHide(View view, float f) {
        return this.a.n(view, f);
    }

    public boolean shouldSkipSmoothAnimation() {
        return true;
    }

    @Override // bb0.b
    public void startBackProgress(androidx.activity.e eVar) {
        bb0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        gVar.j(eVar);
    }

    public View u() {
        WeakReference<View> weakReference = this.s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // bb0.b
    public void updateBackProgress(androidx.activity.e eVar) {
        bb0.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        gVar.l(eVar, v());
        P();
    }

    float w() {
        return 0.5f;
    }

    int x() {
        return this.q;
    }

    int y(int i) {
        if (i == 3) {
            return getExpandedOffset();
        }
        if (i == 5) {
            return this.a.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i);
    }

    int z() {
        return this.p;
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qa0.m.SideSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(qa0.m.SideSheetBehavior_Layout_backgroundTint)) {
            this.d = db0.c.a(context, typedArrayObtainStyledAttributes, qa0.m.SideSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(qa0.m.SideSheetBehavior_Layout_shapeAppearance)) {
            this.e = n.e(context, attributeSet, 0, A).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(qa0.m.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            L(typedArrayObtainStyledAttributes.getResourceId(qa0.m.SideSheetBehavior_Layout_coplanarSiblingViewId, -1));
        }
        createMaterialShapeDrawableIfNeeded(context);
        this.g = typedArrayObtainStyledAttributes.getDimension(qa0.m.SideSheetBehavior_Layout_android_elevation, -1.0f);
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(qa0.m.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArrayObtainStyledAttributes.recycle();
        this.b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
