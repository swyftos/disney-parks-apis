package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$integer;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import p159m0.B;
import p159m0.C4506a;
import p159m0.Q;
import p159m0.f0;
import p172n0.h;
import p172n0.k;
import p189o5.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f30443t = R$style.Widget_Design_AppBarLayout;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0 f30450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<b> f30451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f30452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f30453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f30454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private WeakReference<View> f30457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ValueAnimator f30458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<f> f30459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f30460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f30461r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Behavior f30462s;

    protected static class BaseBehavior<T extends AppBarLayout> extends com.google.android.material.appbar.a<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f30463k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f30464l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ValueAnimator f30465m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private e f30466n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private WeakReference<View> f30467o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f30468p;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f30469a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f30470b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f30469a = coordinatorLayout;
                this.f30470b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f30469a, this.f30470b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b extends C4506a {
            b() {
            }

            @Override // p159m0.C4506a
            public void g(View view, h hVar) {
                super.g(view, hVar);
                hVar.x0(BaseBehavior.this.f30468p);
                hVar.d0(ScrollView.class.getName());
            }
        }

        class c implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f30473a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f30474b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f30475c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f30476d;

            c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
                this.f30473a = coordinatorLayout;
                this.f30474b = appBarLayout;
                this.f30475c = view;
                this.f30476d = i10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // p172n0.k
            public boolean a(View view, k.a aVar) {
                BaseBehavior.this.q(this.f30473a, this.f30474b, this.f30475c, 0, this.f30476d, new int[]{0, 0}, 1);
                return true;
            }
        }

        class d implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f30478a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f30479b;

            d(AppBarLayout appBarLayout, boolean z10) {
                this.f30478a = appBarLayout;
                this.f30479b = z10;
            }

            @Override // p172n0.k
            public boolean a(View view, k.a aVar) {
                this.f30478a.setExpanded(this.f30479b);
                return true;
            }
        }

        public BaseBehavior() {
        }

        private boolean T(CoordinatorLayout coordinatorLayout, T t10, View view) {
            boolean z10 = false;
            if (M() != (-t10.getTotalScrollRange())) {
                U(coordinatorLayout, t10, h.a.f48711q, false);
                z10 = true;
            }
            if (M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    U(coordinatorLayout, t10, h.a.f48712r, true);
                    return true;
                }
                int i10 = -t10.getDownNestedPreScrollRange();
                if (i10 != 0) {
                    Q.g0(coordinatorLayout, h.a.f48712r, null, new c(coordinatorLayout, t10, view, i10));
                    return true;
                }
            }
            return z10;
        }

        private void U(CoordinatorLayout coordinatorLayout, T t10, h.a aVar, boolean z10) {
            Q.g0(coordinatorLayout, aVar, null, new d(t10, z10));
        }

        private void V(CoordinatorLayout coordinatorLayout, T t10, int i10, float f10) {
            int iAbs = Math.abs(M() - i10);
            float fAbs = Math.abs(f10);
            W(coordinatorLayout, t10, i10, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t10.getHeight()) + 1.0f) * 150.0f));
        }

        private void W(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11) {
            int iM = M();
            if (iM == i10) {
                ValueAnimator valueAnimator = this.f30465m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f30465m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f30465m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f30465m = valueAnimator3;
                valueAnimator3.setInterpolator(X4.a.f13145e);
                this.f30465m.addUpdateListener(new a(coordinatorLayout, t10));
            } else {
                valueAnimator2.cancel();
            }
            this.f30465m.setDuration(Math.min(i11, 600));
            this.f30465m.setIntValues(iM, i10);
            this.f30465m.start();
        }

        private int X(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        private boolean Z(CoordinatorLayout coordinatorLayout, T t10, View view) {
            return t10.j() && coordinatorLayout.getHeight() - view.getHeight() <= t10.getHeight();
        }

        private static boolean a0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        private boolean b0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((e) appBarLayout.getChildAt(i10).getLayoutParams()).f30490a != 0) {
                    return true;
                }
            }
            return false;
        }

        private View c0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof B) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View d0(AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int e0(T t10, int i10) {
            int childCount = t10.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                e eVar = (e) childAt.getLayoutParams();
                if (a0(eVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        private View f0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int i0(T t10, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = t10.getChildCount();
            int topInset = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                e eVar = (e) childAt.getLayoutParams();
                Interpolator interpolatorD = eVar.d();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorD == null) {
                        break;
                    }
                    int iC = eVar.c();
                    if ((iC & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                        if ((iC & 2) != 0) {
                            topInset -= Q.z(childAt);
                        }
                    }
                    if (Q.v(childAt)) {
                        topInset -= t10.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f10 = topInset;
                    return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * interpolatorD.getInterpolation((iAbs - childAt.getTop()) / f10)));
                }
            }
            return i10;
        }

        private boolean v0(CoordinatorLayout coordinatorLayout, T t10) {
            List<View> listU = coordinatorLayout.u(t10);
            int size = listU.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) listU.get(i10).getLayoutParams()).f();
                if (cVarF instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) cVarF).K() != 0;
                }
            }
            return false;
        }

        private void w0(CoordinatorLayout coordinatorLayout, T t10) {
            int topInset = t10.getTopInset() + t10.getPaddingTop();
            int iM = M() - topInset;
            int iE0 = e0(t10, iM);
            if (iE0 >= 0) {
                View childAt = t10.getChildAt(iE0);
                e eVar = (e) childAt.getLayoutParams();
                int iC = eVar.c();
                if ((iC & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iZ = -childAt.getBottom();
                    if (iE0 == 0 && Q.v(t10) && Q.v(childAt)) {
                        topInset2 -= t10.getTopInset();
                    }
                    if (a0(iC, 2)) {
                        iZ += Q.z(childAt);
                    } else if (a0(iC, 5)) {
                        int iZ2 = Q.z(childAt) + iZ;
                        if (iM < iZ2) {
                            topInset2 = iZ2;
                        } else {
                            iZ = iZ2;
                        }
                    }
                    if (a0(iC, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) eVar).topMargin;
                        iZ -= ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    }
                    V(coordinatorLayout, t10, p080g0.a.b(X(iM, iZ, topInset2) + topInset, -t10.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void x0(CoordinatorLayout coordinatorLayout, T t10) {
            View viewF0;
            Q.e0(coordinatorLayout, h.a.f48711q.b());
            Q.e0(coordinatorLayout, h.a.f48712r.b());
            if (t10.getTotalScrollRange() == 0 || (viewF0 = f0(coordinatorLayout)) == null || !b0(t10)) {
                return;
            }
            if (!Q.J(coordinatorLayout)) {
                Q.k0(coordinatorLayout, new b());
            }
            this.f30468p = T(coordinatorLayout, t10, viewF0);
        }

        private void y0(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, boolean z10) {
            View viewD0 = d0(t10, i10);
            boolean zU = false;
            if (viewD0 != null) {
                int iC = ((e) viewD0.getLayoutParams()).c();
                if ((iC & 1) != 0) {
                    int iZ = Q.z(viewD0);
                    if (i11 <= 0 || (iC & 12) == 0 ? !((iC & 2) == 0 || (-i10) < (viewD0.getBottom() - iZ) - t10.getTopInset()) : (-i10) >= (viewD0.getBottom() - iZ) - t10.getTopInset()) {
                        zU = true;
                    }
                }
            }
            if (t10.l()) {
                zU = t10.u(c0(coordinatorLayout));
            }
            boolean zR = t10.r(zU);
            if (z10 || (zR && v0(coordinatorLayout, t10))) {
                t10.jumpDrawablesToCurrentState();
            }
        }

        @Override // com.google.android.material.appbar.a
        int M() {
            return E() + this.f30463k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public boolean H(T t10) {
            WeakReference<View> weakReference = this.f30467o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public int K(T t10) {
            return -t10.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public int L(T t10) {
            return t10.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public void N(CoordinatorLayout coordinatorLayout, T t10) {
            w0(coordinatorLayout, t10);
            if (t10.l()) {
                t10.r(t10.u(c0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, T t10, int i10) {
            boolean zL = super.l(coordinatorLayout, t10, i10);
            int pendingAction = t10.getPendingAction();
            e eVar = this.f30466n;
            if (eVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -t10.getUpNestedPreScrollRange();
                        if (z10) {
                            V(coordinatorLayout, t10, i11, 0.0f);
                        } else {
                            P(coordinatorLayout, t10, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            V(coordinatorLayout, t10, 0, 0.0f);
                        } else {
                            P(coordinatorLayout, t10, 0);
                        }
                    }
                }
            } else if (eVar.f30481c) {
                P(coordinatorLayout, t10, -t10.getTotalScrollRange());
            } else if (eVar.f30482d) {
                P(coordinatorLayout, t10, 0);
            } else {
                View childAt = t10.getChildAt(eVar.f30483e);
                P(coordinatorLayout, t10, (-childAt.getBottom()) + (this.f30466n.f30485g ? Q.z(childAt) + t10.getTopInset() : Math.round(childAt.getHeight() * this.f30466n.f30484f)));
            }
            t10.n();
            this.f30466n = null;
            G(p080g0.a.b(E(), -t10.getTotalScrollRange(), 0));
            y0(coordinatorLayout, t10, E(), 0, true);
            t10.m(E());
            x0(coordinatorLayout, t10);
            return zL;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public boolean m(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t10.getLayoutParams())).height != -2) {
                return super.m(coordinatorLayout, t10, i10, i11, i12, i13);
            }
            coordinatorLayout.L(t10, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public void q(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int[] iArr, int i12) {
            T t11;
            int i13;
            int downNestedPreScrollRange;
            if (i11 == 0) {
                t11 = t10;
            } else {
                if (i11 < 0) {
                    i13 = -t10.getTotalScrollRange();
                    downNestedPreScrollRange = t10.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -t10.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i14 = i13;
                int i15 = downNestedPreScrollRange;
                if (i14 != i15) {
                    t11 = t10;
                    iArr[1] = O(coordinatorLayout, t11, i11, i14, i15);
                } else {
                    t11 = t10;
                }
            }
            if (t11.l()) {
                t11.r(t11.u(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void t(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            T t11;
            int i15;
            if (i13 < 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                i15 = i13;
                iArr[1] = baseBehavior.O(coordinatorLayout2, t11, i15, -t10.getDownNestedScrollRange(), 0);
            } else {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                i15 = i13;
            }
            if (i15 == 0) {
                baseBehavior.x0(coordinatorLayout2, t11);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public void x(CoordinatorLayout coordinatorLayout, T t10, Parcelable parcelable) {
            if (parcelable instanceof e) {
                s0((e) parcelable, true);
                super.x(coordinatorLayout, t10, this.f30466n.a());
            } else {
                super.x(coordinatorLayout, t10, parcelable);
                this.f30466n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public Parcelable y(CoordinatorLayout coordinatorLayout, T t10) {
            Parcelable parcelableY = super.y(coordinatorLayout, t10);
            e eVarT0 = t0(parcelableY, t10);
            return eVarT0 == null ? parcelableY : eVarT0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, T t10, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t10.l() || Z(coordinatorLayout, t10, view));
            if (z10 && (valueAnimator = this.f30465m) != null) {
                valueAnimator.cancel();
            }
            this.f30467o = null;
            this.f30464l = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void C(CoordinatorLayout coordinatorLayout, T t10, View view, int i10) {
            if (this.f30464l == 0 || i10 == 1) {
                w0(coordinatorLayout, t10);
                if (t10.l()) {
                    t10.r(t10.u(view));
                }
            }
            this.f30467o = new WeakReference<>(view);
        }

        void s0(e eVar, boolean z10) {
            if (this.f30466n == null || z10) {
                this.f30466n = eVar;
            }
        }

        e t0(Parcelable parcelable, T t10) {
            int iE = E();
            int childCount = t10.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + iE;
                if (childAt.getTop() + iE <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = p236s0.a.f51281b;
                    }
                    e eVar = new e(parcelable);
                    boolean z10 = iE == 0;
                    eVar.f30482d = z10;
                    eVar.f30481c = !z10 && (-iE) >= t10.getTotalScrollRange();
                    eVar.f30483e = i10;
                    eVar.f30485g = bottom == Q.z(childAt) + t10.getTopInset();
                    eVar.f30484f = bottom / childAt.getHeight();
                    return eVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public int Q(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12) {
            int iM = M();
            int i13 = 0;
            if (i11 == 0 || iM < i11 || iM > i12) {
                this.f30463k = 0;
            } else {
                int iB = p080g0.a.b(i10, i11, i12);
                if (iM != iB) {
                    int iI0 = t10.h() ? i0(t10, iB) : iB;
                    boolean zG = G(iI0);
                    int i14 = iM - iB;
                    this.f30463k = iB - iI0;
                    if (zG) {
                        while (i13 < t10.getChildCount()) {
                            e eVar = (e) t10.getChildAt(i13).getLayoutParams();
                            c cVarB = eVar.b();
                            if (cVarB != null && (eVar.c() & 1) != 0) {
                                cVarB.a(t10, t10.getChildAt(i13), E());
                            }
                            i13++;
                        }
                    }
                    if (!zG && t10.h()) {
                        coordinatorLayout.g(t10);
                    }
                    t10.m(E());
                    y0(coordinatorLayout, t10, iB, iB < iM ? -1 : 1, false);
                    i13 = i14;
                }
            }
            x0(coordinatorLayout, t10);
            return i13;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        protected static class e extends p236s0.a {
            public static final Parcelable.Creator<e> CREATOR = new a();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            boolean f30481c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f30482d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f30483e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            float f30484f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            boolean f30485g;

            class a implements Parcelable.ClassLoaderCreator<e> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public e createFromParcel(Parcel parcel) {
                    return new e(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new e(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public e[] newArray(int i10) {
                    return new e[i10];
                }
            }

            public e(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f30481c = parcel.readByte() != 0;
                this.f30482d = parcel.readByte() != 0;
                this.f30483e = parcel.readInt();
                this.f30484f = parcel.readFloat();
                this.f30485g = parcel.readByte() != 0;
            }

            @Override // p236s0.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f30481c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f30482d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f30483e);
                parcel.writeFloat(this.f30484f);
                parcel.writeByte(this.f30485g ? (byte) 1 : (byte) 0);
            }

            public e(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.a, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ boolean G(int i10) {
            return super.G(i10);
        }

        @Override // com.google.android.material.appbar.a, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: k0 */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.l(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: l0 */
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.m(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: m0 */
        public /* bridge */ /* synthetic */ void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.q(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: n0 */
        public /* bridge */ /* synthetic */ void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o0 */
        public /* bridge */ /* synthetic */ void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: p0 */
        public /* bridge */ /* synthetic */ Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: q0 */
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: r0 */
        public /* bridge */ /* synthetic */ void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.C(coordinatorLayout, appBarLayout, view, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends com.google.android.material.appbar.b {
        public ScrollingViewBehavior() {
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                return ((BaseBehavior) cVarF).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                Q.V(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVarF).f30463k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.l()) {
                    appBarLayout.r(appBarLayout.u(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.b
        float J(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iR = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iR > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iR / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.b
        int L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.b
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public AppBarLayout H(List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                Q.e0(coordinatorLayout, h.a.f48711q.b());
                Q.e0(coordinatorLayout, h.a.f48712r.b());
                Q.k0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.l(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.b, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.m(coordinatorLayout, view, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayoutH = H(coordinatorLayout.t(view));
            if (appBarLayoutH != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f30510d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutH.o(false, !z10);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingViewBehavior_Layout);
            O(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f30486a;

        a(g gVar) {
            this.f30486a = gVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f30486a.Y(fFloatValue);
            if (AppBarLayout.this.f30461r instanceof g) {
                ((g) AppBarLayout.this.f30461r).Y(fFloatValue);
            }
            Iterator it = AppBarLayout.this.f30459p.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(fFloatValue, this.f30486a.A());
            }
        }
    }

    public interface b<T extends AppBarLayout> {
        void a(T t10, int i10);
    }

    public static abstract class c {
        public abstract void a(AppBarLayout appBarLayout, View view, float f10);
    }

    public static class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f30488a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f30489b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void a(AppBarLayout appBarLayout, View view, float f10) {
            b(this.f30488a, appBarLayout, view);
            float fAbs = this.f30488a.top - Math.abs(f10);
            if (fAbs > 0.0f) {
                Q.r0(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float fA = 1.0f - p080g0.a.a(Math.abs(fAbs / this.f30488a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f30488a.height() * 0.3f) * (1.0f - (fA * fA)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f30489b);
            this.f30489b.offset(0, (int) (-fHeight));
            Q.r0(view, this.f30489b);
        }
    }

    public interface f {
        void a(float f10, int i10);
    }

    private void c() {
        WeakReference<View> weakReference = this.f30457n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f30457n = null;
    }

    private View d(View view) {
        int i10;
        if (this.f30457n == null && (i10 = this.f30456m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f30456m);
            }
            if (viewFindViewById != null) {
                this.f30457n = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f30457n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean i() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((e) getChildAt(i10).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void k() {
        Behavior behavior = this.f30462s;
        BaseBehavior.e eVarT0 = (behavior == null || this.f30445b == -1 || this.f30449f != 0) ? null : behavior.t0(p236s0.a.f51281b, this);
        this.f30445b = -1;
        this.f30446c = -1;
        this.f30447d = -1;
        if (eVarT0 != null) {
            this.f30462s.s0(eVarT0, false);
        }
    }

    private void p(boolean z10, boolean z11, boolean z12) {
        this.f30449f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    private boolean q(boolean z10) {
        if (this.f30453j == z10) {
            return false;
        }
        this.f30453j = z10;
        refreshDrawableState();
        return true;
    }

    private boolean t() {
        return this.f30461r != null && getTopInset() > 0;
    }

    private boolean v() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !Q.v(childAt)) {
                return true;
            }
        }
        return false;
    }

    private void w(g gVar, boolean z10) {
        float dimension = getResources().getDimension(R$dimen.design_appbar_elevation);
        float f10 = z10 ? 0.0f : dimension;
        if (!z10) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f30458o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, dimension);
        this.f30458o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R$integer.app_bar_elevation_anim_duration));
        this.f30458o.setInterpolator(X4.a.f13141a);
        this.f30458o.addUpdateListener(new a(gVar));
        this.f30458o.start();
    }

    private void x() {
        setWillNotDraw(!t());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (t()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f30444a);
            this.f30461r.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f30461r;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new e((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f30462s = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int iMin;
        int iZ;
        int i10 = this.f30446c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            e eVar = (e) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i12 = eVar.f30490a;
            if ((i12 & 5) != 5) {
                if (i11 > 0) {
                    break;
                }
            } else {
                int i13 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                if ((i12 & 8) != 0) {
                    iZ = Q.z(childAt);
                } else {
                    if ((i12 & 2) != 0) {
                        iZ = measuredHeight - Q.z(childAt);
                    } else {
                        iMin = i13 + measuredHeight;
                    }
                    if (childCount == 0 && Q.v(childAt)) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i11 += iMin;
                }
                iMin = i13 + iZ;
                if (childCount == 0) {
                    iMin = Math.min(iMin, measuredHeight - getTopInset());
                }
                i11 += iMin;
            }
        }
        int iMax = Math.max(0, i11);
        this.f30446c = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i10 = this.f30447d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iZ = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
            int i12 = eVar.f30490a;
            if ((i12 & 1) == 0) {
                break;
            }
            iZ += measuredHeight;
            if ((i12 & 2) != 0) {
                iZ -= Q.z(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iZ);
        this.f30447d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f30456m;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iZ = Q.z(this);
        if (iZ == 0) {
            int childCount = getChildCount();
            iZ = childCount >= 1 ? Q.z(getChildAt(childCount - 1)) : 0;
            if (iZ == 0) {
                return getHeight() / 3;
            }
        }
        return (iZ * 2) + topInset;
    }

    int getPendingAction() {
        return this.f30449f;
    }

    public Drawable getStatusBarForeground() {
        return this.f30461r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        f0 f0Var = this.f30450g;
        if (f0Var != null) {
            return f0Var.k();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f30445b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iZ = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i12 = eVar.f30490a;
            if ((i12 & 1) == 0) {
                break;
            }
            iZ += measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
            if (i11 == 0 && Q.v(childAt)) {
                iZ -= getTopInset();
            }
            if ((i12 & 2) != 0) {
                iZ -= Q.z(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iZ);
        this.f30445b = iMax;
        return iMax;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean h() {
        return this.f30448e;
    }

    boolean j() {
        return getTotalScrollRange() != 0;
    }

    public boolean l() {
        return this.f30455l;
    }

    void m(int i10) {
        this.f30444a = i10;
        if (!willNotDraw()) {
            Q.b0(this);
        }
        List<b> list = this.f30451h;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f30451h.get(i11);
                if (bVar != null) {
                    bVar.a(this, i10);
                }
            }
        }
    }

    void n() {
        this.f30449f = 0;
    }

    public void o(boolean z10, boolean z11) {
        p(z10, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        p189o5.h.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        if (this.f30460q == null) {
            this.f30460q = new int[4];
        }
        int[] iArr = this.f30460q;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f30453j;
        int i11 = R$attr.state_liftable;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z10 && this.f30454k) ? R$attr.state_lifted : -R$attr.state_lifted;
        int i12 = R$attr.state_collapsible;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z10 && this.f30454k) ? R$attr.state_collapsed : -R$attr.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (Q.v(this) && v()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                Q.V(getChildAt(childCount), topInset);
            }
        }
        k();
        this.f30448e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((e) getChildAt(i14).getLayoutParams()).d() != null) {
                this.f30448e = true;
                break;
            }
        }
        Drawable drawable = this.f30461r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f30452i) {
            return;
        }
        if (!this.f30455l && !i()) {
            z11 = false;
        }
        q(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && Q.v(this) && v()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = p080g0.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        k();
    }

    boolean r(boolean z10) {
        return s(z10, !this.f30452i);
    }

    boolean s(boolean z10, boolean z11) {
        if (!z11 || this.f30454k == z10) {
            return false;
        }
        this.f30454k = z10;
        refreshDrawableState();
        if (!this.f30455l || !(getBackground() instanceof g)) {
            return true;
        }
        w((g) getBackground(), z10);
        return true;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        p189o5.h.d(this, f10);
    }

    public void setExpanded(boolean z10) {
        o(z10, Q.P(this));
    }

    public void setLiftOnScroll(boolean z10) {
        this.f30455l = z10;
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f30456m = i10;
        c();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f30452i = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f30461r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f30461r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f30461r.setState(getDrawableState());
                }
                p028c0.a.g(this.f30461r, Q.y(this));
                this.f30461r.setVisible(getVisibility() == 0, false);
                this.f30461r.setCallback(this);
            }
            x();
            Q.b0(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(p053e.a.b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        com.google.android.material.appbar.e.a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f30461r;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    boolean u(View view) {
        View viewD = d(view);
        if (viewD != null) {
            view = viewD;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f30461r;
    }

    public static class e extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f30491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Interpolator f30492c;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f30490a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AppBarLayout_Layout);
            this.f30490a = typedArrayObtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            f(a(typedArrayObtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollEffect, 0)));
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f30492c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        private c a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new d();
        }

        public c b() {
            return this.f30491b;
        }

        public int c() {
            return this.f30490a;
        }

        public Interpolator d() {
            return this.f30492c;
        }

        boolean e() {
            int i10 = this.f30490a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        public void f(c cVar) {
            this.f30491b = cVar;
        }

        public e(int i10, int i11) {
            super(i10, i11);
            this.f30490a = 1;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30490a = 1;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f30490a = 1;
        }

        public e(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30490a = 1;
        }
    }
}
