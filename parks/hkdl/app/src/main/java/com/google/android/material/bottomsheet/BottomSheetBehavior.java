package com.google.android.material.bottomsheet;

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
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.k1;
import androidx.core.view.q0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.o;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import pa0.i;
import pa0.n;
import u4.j;
import u4.m;
import z90.k;
import z90.l;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Instrumented
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements ka0.b {
    private static final int DEF_STYLE_RES = l.i;
    WeakReference<View> accessibilityDelegateViewRef;
    int activePointerId;
    private ColorStateList backgroundTint;
    ka0.e bottomContainerBackHelper;
    private final ArrayList<g> callbacks;
    private int childHeight;
    int collapsedOffset;
    private final a5.c.c dragCallback;
    WeakReference<View> dragHandleViewRef;
    private boolean draggable;
    private boolean draggableOnNestedScroll;
    private boolean draggableOnNestedScrollLastDragIgnored;
    float elevation;
    final SparseIntArray expandHalfwayActionIds;
    private boolean expandedCornersRemoved;
    int expandedOffset;
    private boolean fitToContents;
    int fitToContentsOffset;
    private int gestureInsetBottom;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    float halfExpandedRatio;
    private float hideFriction;
    boolean hideable;
    private boolean ignoreEvents;
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialY;
    private int insetBottom;
    private int insetTop;
    private ValueAnimator interpolatorAnimator;
    private int lastNestedScrollDy;
    int lastStableState;
    private boolean marginLeftSystemWindowInsets;
    private boolean marginRightSystemWindowInsets;
    private boolean marginTopSystemWindowInsets;
    private i materialShapeDrawable;
    private int maxHeight;
    private int maxWidth;
    private float maximumVelocity;
    private boolean nestedScrolled;
    WeakReference<View> nestedScrollingChildRef;
    private boolean paddingBottomSystemWindowInsets;
    private boolean paddingLeftSystemWindowInsets;
    private boolean paddingRightSystemWindowInsets;
    private boolean paddingTopSystemWindowInsets;
    int parentHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightGestureInsetBuffer;
    private int peekHeightMin;
    private int saveFlags;
    private n shapeAppearanceModelDefault;
    private boolean shouldRemoveExpandedCorners;
    private int significantVelocityThreshold;
    private boolean skipCollapsed;
    int state;
    private final BottomSheetBehavior<V>.h stateSettlingTracker;
    boolean touchingScrollingChild;
    private boolean updateImportantForAccessibilityOnSiblings;
    private VelocityTracker velocityTracker;
    a5.c viewDragHelper;
    WeakReference<V> viewRef;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int b;

        a(View view, int i) {
            this.a = view;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.h1(this.a, this.b, false);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.a1(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.viewRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.viewRef.get().requestLayout();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.materialShapeDrawable != null) {
                BottomSheetBehavior.this.materialShapeDrawable.j0(fFloatValue);
            }
        }
    }

    class d implements o.c {
        final /* synthetic */ boolean a;

        d(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.o.c
        public k1 a(View view, k1 k1Var, o.d dVar) {
            boolean z;
            i4.e eVarG = k1Var.g(k1.r.i());
            i4.e eVarG2 = k1Var.g(k1.r.f());
            BottomSheetBehavior.this.insetTop = eVarG.b;
            boolean zH = o.h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.paddingBottomSystemWindowInsets) {
                BottomSheetBehavior.this.insetBottom = k1Var.j();
                paddingBottom = dVar.d + BottomSheetBehavior.this.insetBottom;
            }
            if (BottomSheetBehavior.this.paddingLeftSystemWindowInsets) {
                paddingLeft = (zH ? dVar.c : dVar.a) + eVarG.a;
            }
            if (BottomSheetBehavior.this.paddingRightSystemWindowInsets) {
                paddingRight = (zH ? dVar.a : dVar.c) + eVarG.c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z2 = true;
            if (BottomSheetBehavior.this.marginLeftSystemWindowInsets) {
                int i = marginLayoutParams.leftMargin;
                int i2 = eVarG.a;
                if (i != i2) {
                    marginLayoutParams.leftMargin = i2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (BottomSheetBehavior.this.marginRightSystemWindowInsets) {
                int i3 = marginLayoutParams.rightMargin;
                int i4 = eVarG.c;
                if (i3 != i4) {
                    marginLayoutParams.rightMargin = i4;
                    z = true;
                }
            }
            if (BottomSheetBehavior.this.marginTopSystemWindowInsets) {
                int i5 = marginLayoutParams.topMargin;
                int i6 = eVarG.b;
                if (i5 != i6) {
                    marginLayoutParams.topMargin = i6;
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
                BottomSheetBehavior.this.gestureInsetBottom = eVarG2.d;
            }
            if (!BottomSheetBehavior.this.paddingBottomSystemWindowInsets && !this.a) {
                return k1Var;
            }
            BottomSheetBehavior.this.m1(false);
            return k1Var;
        }
    }

    class e extends a5.c.c {
        private long a;

        e() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.parentHeight + bottomSheetBehavior.s0()) / 2;
        }

        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        public int b(View view, int i, int i2) {
            return n4.a.c(i, BottomSheetBehavior.this.s0(), e(view));
        }

        public int e(View view) {
            return BottomSheetBehavior.this.j0() ? BottomSheetBehavior.this.parentHeight : BottomSheetBehavior.this.collapsedOffset;
        }

        public void j(int i) {
            if (i == 1 && BottomSheetBehavior.this.draggable) {
                BottomSheetBehavior.this.a1(1);
            }
        }

        public void k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.o0(i2);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        public void l(View view, float f, float f2) {
            int i = 6;
            if (f2 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.hideable && bottomSheetBehavior.e1(view, f2)) {
                    if ((Math.abs(f) < Math.abs(f2) && f2 > BottomSheetBehavior.this.significantVelocityThreshold) || n(view)) {
                        i = 5;
                    } else if (BottomSheetBehavior.this.fitToContents || Math.abs(view.getTop() - BottomSheetBehavior.this.s0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.halfExpandedOffset)) {
                        i = 3;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.fitToContents) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i2 = bottomSheetBehavior2.halfExpandedOffset;
                        if (top < i2) {
                            if (top < Math.abs(top - bottomSheetBehavior2.collapsedOffset)) {
                                i = 3;
                            } else if (BottomSheetBehavior.this.f1()) {
                                i = 4;
                            }
                        } else if (Math.abs(top - i2) >= Math.abs(top - BottomSheetBehavior.this.collapsedOffset) || BottomSheetBehavior.this.f1()) {
                            i = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.fitToContentsOffset) < Math.abs(top - BottomSheetBehavior.this.collapsedOffset)) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                } else if (BottomSheetBehavior.this.fitToContents) {
                    i = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.halfExpandedOffset) >= Math.abs(top2 - BottomSheetBehavior.this.collapsedOffset) || BottomSheetBehavior.this.f1()) {
                        i = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.fitToContents) {
                i = 3;
            } else {
                int top3 = view.getTop();
                long jUptimeMillis = SystemClock.uptimeMillis() - this.a;
                if (BottomSheetBehavior.this.f1()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.c1(jUptimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.parentHeight)) {
                        i = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.halfExpandedOffset) {
                }
                i = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.h1(view, i, bottomSheetBehavior4.g1());
        }

        public boolean m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.state;
            if (i2 == 1 || bottomSheetBehavior.touchingScrollingChild) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.activePointerId == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.nestedScrollingChildRef;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.a = SystemClock.uptimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.viewRef;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class f implements m {
        final /* synthetic */ int a;

        f(int i) {
            this.a = i;
        }

        public boolean a(View view, m.a aVar) {
            BottomSheetBehavior.this.Z0(this.a);
            return true;
        }
    }

    public static abstract class g {
        void onLayout(View view) {
        }

        public abstract void onSlide(View view, float f);

        public abstract void onStateChanged(View view, int i);
    }

    public BottomSheetBehavior() {
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.maxWidth = -1;
        this.maxHeight = -1;
        this.stateSettlingTracker = new h(this, null);
        this.halfExpandedRatio = 0.5f;
        this.elevation = -1.0f;
        this.draggable = true;
        this.draggableOnNestedScroll = true;
        this.state = 4;
        this.lastStableState = 4;
        this.hideFriction = 0.1f;
        this.callbacks = new ArrayList<>();
        this.initialY = -1;
        this.expandHalfwayActionIds = new SparseIntArray();
        this.dragCallback = new e();
    }

    private boolean C0(V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && v.isAttachedToWindow();
    }

    private boolean E0(CoordinatorLayout coordinatorLayout, int i, int i2) {
        WeakReference<View> weakReference = this.dragHandleViewRef;
        View view = weakReference != null ? weakReference.get() : null;
        return view != null && coordinatorLayout.B(view, i, i2);
    }

    private boolean F0(CoordinatorLayout coordinatorLayout, int i, int i2) {
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        View view = weakReference != null ? weakReference.get() : null;
        return view != null && coordinatorLayout.B(view, i, i2);
    }

    private void H0(View view, j.a aVar, int i) {
        q0.h0(view, aVar, (CharSequence) null, l0(i));
    }

    private void I0() {
        this.activePointerId = -1;
        this.initialY = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private void J0(SavedState savedState) {
        int i = this.saveFlags;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.peekHeight = savedState.d;
        }
        if (i == -1 || (i & 2) == 2) {
            this.fitToContents = savedState.e;
        }
        if (i == -1 || (i & 4) == 4) {
            this.hideable = savedState.f;
        }
        if (i == -1 || (i & 8) == 8) {
            this.skipCollapsed = savedState.g;
        }
    }

    private void K0(V v, Runnable runnable) {
        if (C0(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    private int b0(View view, int i, int i2) {
        return q0.c(view, view.getResources().getString(i), l0(i2));
    }

    private void b1(View view) {
        boolean z = (z0() || this.peekHeightAuto) ? false : true;
        if (this.paddingBottomSystemWindowInsets || this.paddingLeftSystemWindowInsets || this.paddingRightSystemWindowInsets || this.marginLeftSystemWindowInsets || this.marginRightSystemWindowInsets || this.marginTopSystemWindowInsets || z) {
            o.b(view, new d(z));
        }
    }

    private void d0() {
        int iH0 = h0();
        if (this.fitToContents) {
            this.collapsedOffset = Math.max(this.parentHeight - iH0, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = this.parentHeight - iH0;
        }
    }

    private boolean d1() {
        if (this.viewDragHelper != null) {
            return this.draggable || this.state == 1;
        }
        return false;
    }

    private float e0(float f2, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f2 > 0.0f) {
                return radius / f2;
            }
        }
        return 0.0f;
    }

    private void f0() {
        this.halfExpandedOffset = (int) (this.parentHeight * (1.0f - this.halfExpandedRatio));
    }

    private float g0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.materialShapeDrawable == null || (weakReference = this.viewRef) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v = this.viewRef.get();
        if (!x0() || (rootWindowInsets = v.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(e0(this.materialShapeDrawable.P(), rootWindowInsets.getRoundedCorner(0)), e0(this.materialShapeDrawable.Q(), rootWindowInsets.getRoundedCorner(1)));
    }

    private int h0() {
        int iMin;
        int i;
        int i2;
        if (this.peekHeightAuto) {
            iMin = Math.min(Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16)), this.childHeight);
            i = this.insetBottom;
        } else {
            if (!this.gestureInsetBottomIgnored && !this.paddingBottomSystemWindowInsets && (i2 = this.gestureInsetBottom) > 0) {
                return Math.max(this.peekHeight, i2 + this.peekHeightGestureInsetBuffer);
            }
            iMin = this.peekHeight;
            i = this.insetBottom;
        }
        return iMin + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(View view, int i, boolean z) {
        int iV0 = v0(i);
        a5.c cVar = this.viewDragHelper;
        if (cVar == null || (!z ? cVar.H(view, view.getLeft(), iV0) : cVar.F(view.getLeft(), iV0))) {
            a1(i);
            return;
        }
        a1(2);
        k1(i, true);
        this.stateSettlingTracker.c(i);
    }

    private float i0(int i) {
        float f2;
        float fS0;
        int i2 = this.collapsedOffset;
        if (i > i2 || i2 == s0()) {
            int i3 = this.collapsedOffset;
            f2 = i3 - i;
            fS0 = this.parentHeight - i3;
        } else {
            int i4 = this.collapsedOffset;
            f2 = i4 - i;
            fS0 = i4 - s0();
        }
        return f2 / fS0;
    }

    private void i1() {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null) {
            j1(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.accessibilityDelegateViewRef;
        if (weakReference2 != null) {
            j1(weakReference2.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j0() {
        return A0() && B0();
    }

    private void j1(View view, int i) {
        if (view == null) {
            return;
        }
        k0(view, i);
        if (!this.fitToContents && this.state != 6) {
            this.expandHalfwayActionIds.put(i, b0(view, k.a, 6));
        }
        if (this.hideable && B0() && this.state != 5) {
            H0(view, j.a.y, 5);
        }
        int i2 = this.state;
        if (i2 == 3) {
            H0(view, j.a.x, this.fitToContents ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            H0(view, j.a.w, this.fitToContents ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            H0(view, j.a.x, 4);
            H0(view, j.a.w, 3);
        }
    }

    private void k0(View view, int i) {
        if (view == null) {
            return;
        }
        q0.f0(view, 524288);
        q0.f0(view, 262144);
        q0.f0(view, 1048576);
        int i2 = this.expandHalfwayActionIds.get(i, -1);
        if (i2 != -1) {
            q0.f0(view, i2);
            this.expandHalfwayActionIds.delete(i);
        }
    }

    private void k1(int i, boolean z) {
        boolean zY0;
        ValueAnimator valueAnimator;
        if (i == 2 || this.expandedCornersRemoved == (zY0 = y0()) || this.materialShapeDrawable == null) {
            return;
        }
        this.expandedCornersRemoved = zY0;
        if (!z || (valueAnimator = this.interpolatorAnimator) == null) {
            ValueAnimator valueAnimator2 = this.interpolatorAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.interpolatorAnimator.cancel();
            }
            this.materialShapeDrawable.j0(this.expandedCornersRemoved ? g0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.interpolatorAnimator.reverse();
        } else {
            this.interpolatorAnimator.setFloatValues(this.materialShapeDrawable.E(), zY0 ? g0() : 1.0f);
            this.interpolatorAnimator.start();
        }
    }

    private m l0(int i) {
        return new f(i);
    }

    private void l1(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null) {
            return;
        }
        CoordinatorLayout parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.importantForAccessibilityMap != null) {
                    return;
                } else {
                    this.importantForAccessibilityMap = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.viewRef.get()) {
                    if (z) {
                        this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.updateImportantForAccessibilityOnSiblings) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(this.importantForAccessibilityMap.get(childAt).intValue());
                    }
                }
            }
            if (!z) {
                this.importantForAccessibilityMap = null;
            } else if (this.updateImportantForAccessibilityOnSiblings) {
                this.viewRef.get().sendAccessibilityEvent(8);
            }
        }
    }

    private void m0(Context context) {
        if (this.shapeAppearanceModelDefault == null) {
            return;
        }
        i iVar = new i(this.shapeAppearanceModelDefault);
        this.materialShapeDrawable = iVar;
        iVar.W(context);
        ColorStateList colorStateList = this.backgroundTint;
        if (colorStateList != null) {
            this.materialShapeDrawable.i0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.materialShapeDrawable.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m1(boolean z) {
        V v;
        if (this.viewRef != null) {
            d0();
            if (this.state != 4 || (v = this.viewRef.get()) == null) {
                return;
            }
            if (z) {
                Z0(4);
            } else {
                v.requestLayout();
            }
        }
    }

    private void n0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(g0(), 1.0f);
        this.interpolatorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.interpolatorAnimator.addUpdateListener(new c());
    }

    public static <V extends View> BottomSheetBehavior<V> q0(V v) {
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

    private int r0(int i, int i2, int i3, int i4) {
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

    private int v0(int i) {
        if (i == 3) {
            return s0();
        }
        if (i == 4) {
            return this.collapsedOffset;
        }
        if (i == 5) {
            return this.parentHeight;
        }
        if (i == 6) {
            return this.halfExpandedOffset;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i);
    }

    private float w0() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    private boolean x0() {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.viewRef.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean y0() {
        if (this.state == 3) {
            return this.shouldRemoveExpandedCorners || x0();
        }
        return false;
    }

    public boolean A0() {
        return this.hideable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void B(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.B(coordinatorLayout, v, savedState.a());
        J0(savedState);
        int i = savedState.c;
        if (i == 1 || i == 2) {
            this.state = 4;
            this.lastStableState = 4;
        } else {
            this.state = i;
            this.lastStableState = i;
        }
    }

    public boolean B0() {
        return true;
    }

    public Parcelable C(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.C(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    public boolean D0() {
        return true;
    }

    public boolean E(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    public void G(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        WeakReference<View> weakReference;
        int i2 = 3;
        if (v.getTop() == s0()) {
            a1(3);
            return;
        }
        if (!D0() || ((weakReference = this.nestedScrollingChildRef) != null && view == weakReference.get() && this.nestedScrolled)) {
            if (this.lastNestedScrollDy > 0) {
                if (!this.fitToContents && v.getTop() > this.halfExpandedOffset) {
                    i2 = 6;
                }
            } else if (this.hideable && e1(v, w0())) {
                i2 = 5;
            } else if (this.lastNestedScrollDy == 0) {
                int top = v.getTop();
                if (!this.fitToContents) {
                    int i3 = this.halfExpandedOffset;
                    if (top < i3) {
                        if (top >= Math.abs(top - this.collapsedOffset)) {
                            if (f1()) {
                                i2 = 4;
                            } else {
                                i2 = 6;
                            }
                        }
                    } else if (Math.abs(top - i3) < Math.abs(top - this.collapsedOffset)) {
                        i2 = 6;
                    } else {
                        i2 = 4;
                    }
                } else if (Math.abs(top - this.fitToContentsOffset) >= Math.abs(top - this.collapsedOffset)) {
                    i2 = 4;
                }
            } else {
                if (!this.fitToContents) {
                    int top2 = v.getTop();
                    if (Math.abs(top2 - this.halfExpandedOffset) < Math.abs(top2 - this.collapsedOffset)) {
                        i2 = 6;
                    }
                }
                i2 = 4;
            }
            h1(v, i2, false);
            this.nestedScrolled = false;
        }
    }

    public void G0(g gVar) {
        this.callbacks.remove(gVar);
    }

    public boolean H(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        if (d1()) {
            this.viewDragHelper.z(motionEvent);
        }
        if (actionMasked == 0) {
            I0();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (d1() && actionMasked == 2 && !this.ignoreEvents && Math.abs(this.initialY - motionEvent.getY()) > this.viewDragHelper.u()) {
            this.viewDragHelper.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.ignoreEvents;
    }

    public void L0(boolean z) {
        this.draggable = z;
    }

    public void M0(boolean z) {
        this.draggableOnNestedScroll = z;
    }

    public void N0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.expandedOffset = i;
        k1(this.state, true);
    }

    public void O0(boolean z) {
        if (this.fitToContents == z) {
            return;
        }
        this.fitToContents = z;
        if (this.viewRef != null) {
            d0();
        }
        a1((this.fitToContents && this.state == 6) ? 3 : this.state);
        k1(this.state, true);
        i1();
    }

    public void P0(boolean z) {
        this.gestureInsetBottomIgnored = z;
    }

    public void Q0(float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.halfExpandedRatio = f2;
        if (this.viewRef != null) {
            f0();
        }
    }

    public void R0(boolean z) {
        if (this.hideable != z) {
            this.hideable = z;
            if (!z && this.state == 5) {
                Z0(4);
            }
            i1();
        }
    }

    public void S0(int i) {
        this.maxHeight = i;
    }

    public void T0(int i) {
        this.maxWidth = i;
    }

    public void U0(int i) {
        V0(i, false);
    }

    public final void V0(int i, boolean z) {
        if (i == -1) {
            if (this.peekHeightAuto) {
                return;
            } else {
                this.peekHeightAuto = true;
            }
        } else {
            if (!this.peekHeightAuto && this.peekHeight == i) {
                return;
            }
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i);
        }
        m1(z);
    }

    public void W0(int i) {
        this.saveFlags = i;
    }

    public void X0(int i) {
        this.significantVelocityThreshold = i;
    }

    public void Y0(boolean z) {
        this.skipCollapsed = z;
    }

    public void Z0(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.hideable && i == 5) {
            LogInstrumentation.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.fitToContents && v0(i) <= this.fitToContentsOffset) ? 3 : i;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || weakReference.get() == null) {
            a1(i);
        } else {
            V v = this.viewRef.get();
            K0(v, new a(v, i2));
        }
    }

    @Override // ka0.b
    public void a(androidx.activity.e eVar) {
        ka0.e eVar2 = this.bottomContainerBackHelper;
        if (eVar2 == null) {
            return;
        }
        eVar2.j(eVar);
    }

    void a1(int i) {
        V v;
        if (this.state == i) {
            return;
        }
        this.state = i;
        if (i == 4 || i == 3 || i == 6 || (this.hideable && i == 5)) {
            this.lastStableState = i;
        }
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            l1(true);
        } else if (i == 6 || i == 5 || i == 4) {
            l1(false);
        }
        k1(i, true);
        for (int i2 = 0; i2 < this.callbacks.size(); i2++) {
            this.callbacks.get(i2).onStateChanged(v, i);
        }
        i1();
    }

    @Override // ka0.b
    public void b(androidx.activity.e eVar) {
        ka0.e eVar2 = this.bottomContainerBackHelper;
        if (eVar2 == null) {
            return;
        }
        eVar2.l(eVar);
    }

    @Override // ka0.b
    public void c() {
        ka0.e eVar = this.bottomContainerBackHelper;
        if (eVar == null) {
            return;
        }
        androidx.activity.e eVarC = eVar.c();
        if (eVarC == null || Build.VERSION.SDK_INT < 34) {
            Z0(this.hideable ? 5 : 4);
        } else if (this.hideable) {
            this.bottomContainerBackHelper.h(eVarC, new b());
        } else {
            this.bottomContainerBackHelper.i(eVarC, null);
            Z0(4);
        }
    }

    public void c0(g gVar) {
        if (this.callbacks.contains(gVar)) {
            return;
        }
        this.callbacks.add(gVar);
    }

    public boolean c1(long j, float f2) {
        return false;
    }

    @Override // ka0.b
    public void d() {
        ka0.e eVar = this.bottomContainerBackHelper;
        if (eVar == null) {
            return;
        }
        eVar.f();
    }

    boolean e1(View view, float f2) {
        if (this.skipCollapsed) {
            return true;
        }
        if (B0() && view.getTop() >= this.collapsedOffset) {
            return Math.abs((((float) view.getTop()) + (f2 * this.hideFriction)) - ((float) this.collapsedOffset)) / ((float) h0()) > 0.5f;
        }
        return false;
    }

    public boolean f1() {
        return false;
    }

    public boolean g1() {
        return true;
    }

    public void k(CoordinatorLayout.f fVar) {
        super.k(fVar);
        this.viewRef = null;
        this.viewDragHelper = null;
        this.bottomContainerBackHelper = null;
    }

    public void n() {
        super.n();
        this.viewRef = null;
        this.viewDragHelper = null;
        this.bottomContainerBackHelper = null;
    }

    public boolean o(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int i;
        a5.c cVar;
        if (!v.isShown() || !this.draggable) {
            this.ignoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            I0();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.initialY = y;
            if (this.state != 2 && F0(coordinatorLayout, x, y)) {
                this.activePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!E0(coordinatorLayout, x, this.initialY)) {
                    this.touchingScrollingChild = true;
                }
            }
            this.ignoreEvents = this.activePointerId == -1 && !coordinatorLayout.B(v, x, this.initialY);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (!this.ignoreEvents && (cVar = this.viewDragHelper) != null && cVar.G(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        View view = weakReference != null ? weakReference.get() : null;
        return (actionMasked != 2 || view == null || this.ignoreEvents || this.state == 1 || coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.viewDragHelper == null || (i = this.initialY) == -1 || Math.abs(((float) i) - motionEvent.getY()) <= ((float) this.viewDragHelper.u())) ? false : true;
    }

    void o0(int i) {
        V v = this.viewRef.get();
        if (v == null || this.callbacks.isEmpty()) {
            return;
        }
        float fI0 = i0(i);
        for (int i2 = 0; i2 < this.callbacks.size(); i2++) {
            this.callbacks.get(i2).onSlide(v, fI0);
        }
    }

    public boolean p(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(z90.e.b);
            b1(v);
            q0.G0(v, new com.google.android.material.bottomsheet.c(v));
            this.viewRef = new WeakReference<>(v);
            this.bottomContainerBackHelper = new ka0.e(v);
            i iVar = this.materialShapeDrawable;
            if (iVar != null) {
                v.setBackground(iVar);
                i iVar2 = this.materialShapeDrawable;
                float elevation = this.elevation;
                if (elevation == -1.0f) {
                    elevation = v.getElevation();
                }
                iVar2.h0(elevation);
            } else {
                ColorStateList colorStateList = this.backgroundTint;
                if (colorStateList != null) {
                    q0.q0(v, colorStateList);
                }
            }
            i1();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = a5.c.m(coordinatorLayout, this.dragCallback);
        }
        int top = v.getTop();
        coordinatorLayout.I(v, i);
        this.parentWidth = coordinatorLayout.getWidth();
        this.parentHeight = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.childHeight = height;
        int iMin = this.parentHeight;
        int i2 = iMin - height;
        int i3 = this.insetTop;
        if (i2 < i3) {
            if (this.paddingTopSystemWindowInsets) {
                int i4 = this.maxHeight;
                if (i4 != -1) {
                    iMin = Math.min(iMin, i4);
                }
                this.childHeight = iMin;
            } else {
                int iMin2 = iMin - i3;
                int i5 = this.maxHeight;
                if (i5 != -1) {
                    iMin2 = Math.min(iMin2, i5);
                }
                this.childHeight = iMin2;
            }
        }
        this.fitToContentsOffset = Math.max(0, this.parentHeight - this.childHeight);
        f0();
        d0();
        int i6 = this.state;
        if (i6 == 3) {
            q0.W(v, s0());
        } else if (i6 == 6) {
            q0.W(v, this.halfExpandedOffset);
        } else if (this.hideable && i6 == 5) {
            q0.W(v, this.parentHeight);
        } else if (i6 == 4) {
            q0.W(v, this.collapsedOffset);
        } else if (i6 == 1 || i6 == 2) {
            q0.W(v, top - v.getTop());
        }
        k1(this.state, false);
        this.nestedScrollingChildRef = new WeakReference<>(p0(v));
        for (int i7 = 0; i7 < this.callbacks.size(); i7++) {
            this.callbacks.get(i7).onLayout(v);
        }
        return true;
    }

    View p0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewP0 = p0(viewGroup.getChildAt(i));
                if (viewP0 != null) {
                    return viewP0;
                }
            }
        }
        return null;
    }

    public boolean q(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(r0(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.maxWidth, marginLayoutParams.width), r0(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, this.maxHeight, marginLayoutParams.height));
        return true;
    }

    public boolean s(CoordinatorLayout coordinatorLayout, V v, View view, float f2, float f3) {
        WeakReference<View> weakReference;
        return D0() && (weakReference = this.nestedScrollingChildRef) != null && view == weakReference.get() && (!(this.state == 3 || this.draggableOnNestedScrollLastDragIgnored) || super.s(coordinatorLayout, v, view, f2, f3));
    }

    public int s0() {
        if (this.fitToContents) {
            return this.fitToContentsOffset;
        }
        return Math.max(this.expandedOffset, this.paddingTopSystemWindowInsets ? 0 : this.insetTop);
    }

    i t0() {
        return this.materialShapeDrawable;
    }

    public void u(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!D0() || view == view2) {
            int top = v.getTop();
            int i4 = top - i2;
            if (i2 > 0) {
                if (!this.nestedScrolled && !this.draggableOnNestedScroll && view == view2 && view.canScrollVertically(1)) {
                    this.draggableOnNestedScrollLastDragIgnored = true;
                    return;
                }
                if (i4 < s0()) {
                    int iS0 = top - s0();
                    iArr[1] = iS0;
                    q0.W(v, -iS0);
                    a1(3);
                } else {
                    if (!this.draggable) {
                        return;
                    }
                    iArr[1] = i2;
                    q0.W(v, -i2);
                    a1(1);
                }
            } else if (i2 < 0) {
                boolean zCanScrollVertically = view.canScrollVertically(-1);
                if (!this.nestedScrolled && !this.draggableOnNestedScroll && view == view2 && zCanScrollVertically) {
                    this.draggableOnNestedScrollLastDragIgnored = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i4 > this.collapsedOffset && !j0()) {
                        int i5 = top - this.collapsedOffset;
                        iArr[1] = i5;
                        q0.W(v, -i5);
                        a1(4);
                    } else {
                        if (!this.draggable) {
                            return;
                        }
                        iArr[1] = i2;
                        q0.W(v, -i2);
                        a1(1);
                    }
                }
            }
            o0(v.getTop());
            this.lastNestedScrollDy = i2;
            this.nestedScrolled = true;
            this.draggableOnNestedScrollLastDragIgnored = false;
        }
    }

    public int u0() {
        return this.state;
    }

    public void x(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    public boolean z0() {
        return this.gestureInsetBottomIgnored;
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
                a5.c cVar = BottomSheetBehavior.this.viewDragHelper;
                if (cVar != null && cVar.k(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.state == 2) {
                    bottomSheetBehavior.a1(hVar2.a);
                }
            }
        }

        private h() {
            this.c = new a();
        }

        void c(int i) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.viewRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            BottomSheetBehavior.this.viewRef.get().postOnAnimation(this.c);
            this.b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final int c;
        int d;
        boolean e;
        boolean f;
        boolean g;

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

        public SavedState(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.c = bottomSheetBehavior.state;
            this.d = ((BottomSheetBehavior) bottomSheetBehavior).peekHeight;
            this.e = ((BottomSheetBehavior) bottomSheetBehavior).fitToContents;
            this.f = bottomSheetBehavior.hideable;
            this.g = ((BottomSheetBehavior) bottomSheetBehavior).skipCollapsed;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.maxWidth = -1;
        this.maxHeight = -1;
        this.stateSettlingTracker = new h(this, null);
        this.halfExpandedRatio = 0.5f;
        this.elevation = -1.0f;
        this.draggable = true;
        this.draggableOnNestedScroll = true;
        this.state = 4;
        this.lastStableState = 4;
        this.hideFriction = 0.1f;
        this.callbacks = new ArrayList<>();
        this.initialY = -1;
        this.expandHalfwayActionIds = new SparseIntArray();
        this.dragCallback = new e();
        this.peekHeightGestureInsetBuffer = context.getResources().getDimensionPixelSize(z90.e.q0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z90.m.k0);
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.o0)) {
            this.backgroundTint = ma0.c.a(context, typedArrayObtainStyledAttributes, z90.m.o0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.H0)) {
            this.shapeAppearanceModelDefault = n.e(context, attributeSet, z90.c.d, DEF_STYLE_RES).m();
        }
        m0(context);
        n0();
        this.elevation = typedArrayObtainStyledAttributes.getDimension(z90.m.n0, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.l0)) {
            T0(typedArrayObtainStyledAttributes.getDimensionPixelSize(z90.m.l0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(z90.m.m0)) {
            S0(typedArrayObtainStyledAttributes.getDimensionPixelSize(z90.m.m0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(z90.m.v0);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            U0(i);
        } else {
            U0(typedArrayObtainStyledAttributes.getDimensionPixelSize(z90.m.v0, -1));
        }
        R0(typedArrayObtainStyledAttributes.getBoolean(z90.m.u0, false));
        P0(typedArrayObtainStyledAttributes.getBoolean(z90.m.z0, false));
        O0(typedArrayObtainStyledAttributes.getBoolean(z90.m.s0, true));
        Y0(typedArrayObtainStyledAttributes.getBoolean(z90.m.y0, false));
        L0(typedArrayObtainStyledAttributes.getBoolean(z90.m.p0, true));
        M0(typedArrayObtainStyledAttributes.getBoolean(z90.m.q0, true));
        W0(typedArrayObtainStyledAttributes.getInt(z90.m.w0, 0));
        Q0(typedArrayObtainStyledAttributes.getFloat(z90.m.t0, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(z90.m.r0);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            N0(typedValuePeekValue2.data);
        } else {
            N0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(z90.m.r0, 0));
        }
        X0(typedArrayObtainStyledAttributes.getInt(z90.m.x0, 500));
        this.paddingBottomSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.D0, false);
        this.paddingLeftSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.E0, false);
        this.paddingRightSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.F0, false);
        this.paddingTopSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.G0, true);
        this.marginLeftSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.A0, false);
        this.marginRightSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.B0, false);
        this.marginTopSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(z90.m.C0, false);
        this.shouldRemoveExpandedCorners = typedArrayObtainStyledAttributes.getBoolean(z90.m.I0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.maximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
