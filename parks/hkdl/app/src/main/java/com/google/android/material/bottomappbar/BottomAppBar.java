package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka0.h;
import pa0.i;
import pa0.j;
import z90.l;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    private static final int w = l.t;
    private static final int x = z90.c.I;
    private static final int y = z90.c.S;
    private Integer a;
    private final i b;
    private Animator c;
    private Animator d;
    private int e;
    private int f;
    private int g;
    private final int h;
    private int i;
    private int j;
    private final boolean k;
    private boolean l;
    private int m;
    private ArrayList<g> n;
    private int o;
    private boolean p;
    private boolean q;
    private Behavior r;
    private int s;
    private int t;
    private int u;
    AnimatorListenerAdapter v;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int c;
        boolean d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt();
            this.d = parcel.readInt() != 0;
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.A();
            BottomAppBar.this.c = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.B();
        }
    }

    class b extends FloatingActionButton.b {
        final /* synthetic */ int a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.A();
            }
        }

        b(int i) {
            this.a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.F(this.a));
            floatingActionButton.q(new a());
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.A();
            BottomAppBar.this.p = false;
            BottomAppBar.this.d = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.B();
        }
    }

    class d extends AnimatorListenerAdapter {
        public boolean a;
        final /* synthetic */ ActionMenuView b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        d(ActionMenuView actionMenuView, int i, boolean z) {
            this.b = actionMenuView;
            this.c = i;
            this.d = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            boolean z = BottomAppBar.this.o != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.K(bottomAppBar.o);
            BottomAppBar.this.Q(this.b, this.c, this.d, z);
        }
    }

    class e implements Runnable {
        final /* synthetic */ ActionMenuView a;
        final /* synthetic */ int b;
        final /* synthetic */ boolean c;

        e(ActionMenuView actionMenuView, int i, boolean z) {
            this.a = actionMenuView;
            this.b = i;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.a;
            actionMenuView.setTranslationX(BottomAppBar.this.E(actionMenuView, this.b, this.c));
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.v.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonC = BottomAppBar.this.C();
            if (floatingActionButtonC != null) {
                floatingActionButtonC.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        ArrayList<g> arrayList;
        int i = this.m - 1;
        this.m = i;
        if (i != 0 || (arrayList = this.n) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        ArrayList<g> arrayList;
        int i = this.m;
        this.m = i + 1;
        if (i != 0 || (arrayList = this.n) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton C() {
        View viewD = D();
        if (viewD instanceof FloatingActionButton) {
            return (FloatingActionButton) viewD;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public View D() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : getParent().s(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public float F(int i) {
        boolean zH = o.h(this);
        if (i != 1) {
            return 0.0f;
        }
        View viewD = D();
        return ((getMeasuredWidth() / 2) - ((zH ? this.u : this.t) + ((this.i == -1 || viewD == null) ? this.h : (viewD.getMeasuredWidth() / 2) + this.i))) * (zH ? -1 : 1);
    }

    private boolean G() {
        FloatingActionButton floatingActionButtonC = C();
        return floatingActionButtonC != null && floatingActionButtonC.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H(int i, boolean z) {
        if (!isLaidOut()) {
            this.p = false;
            K(this.o);
            return;
        }
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!G()) {
            i = 0;
            z = false;
        }
        z(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.d = animatorSet;
        animatorSet.addListener(new c());
        this.d.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void I(int i) {
        if (this.e == i || !isLaidOut()) {
            return;
        }
        Animator animator = this.c;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f == 1) {
            y(i, arrayList);
        } else {
            x(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(h.g(getContext(), y, aa0.a.a));
        this.c = animatorSet;
        animatorSet.addListener(new a());
        this.c.start();
    }

    private Drawable J(Drawable drawable) {
        if (drawable == null || this.a == null) {
            return drawable;
        }
        Drawable drawableR = j4.a.r(drawable.mutate());
        drawableR.setTint(this.a.intValue());
        return drawableR;
    }

    private void L() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.d != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (G()) {
            P(actionMenuView, this.e, this.q);
        } else {
            P(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        getTopEdgeTreatment().o(getFabTranslationX());
        this.b.j0((this.q && G() && this.g == 1) ? 1.0f : 0.0f);
        View viewD = D();
        if (viewD != null) {
            viewD.setTranslationY(getFabTranslationY());
            viewD.setTranslationX(getFabTranslationX());
        }
    }

    private void P(ActionMenuView actionMenuView, int i, boolean z) {
        Q(actionMenuView, i, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        e eVar = new e(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void R(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f layoutParams = view.getLayoutParams();
        layoutParams.d = 17;
        int i = bottomAppBar.g;
        if (i == 1) {
            layoutParams.d = 17 | 48;
        }
        if (i == 0) {
            layoutParams.d |= 80;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            ActionMenuView childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getFabAlignmentAnimationDuration() {
        return h.f(getContext(), x, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return F(this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float getFabTranslationY() {
        if (this.g == 1) {
            return -getTopEdgeTreatment().c();
        }
        View viewD = D();
        return viewD != null ? (-((getMeasuredHeight() + getBottomInset()) - viewD.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.t;
    }

    private com.google.android.material.bottomappbar.b getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.b) this.b.K().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.v);
        floatingActionButton.f(new f());
        floatingActionButton.g(null);
    }

    private void w() {
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.c;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void y(int i, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(C(), "translationX", F(i));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    private void z(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - E(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new d(actionMenuView, i, z));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int E(ActionMenuView actionMenuView, int i, boolean z) {
        int i2 = 0;
        if (this.j != 1 && (i != 1 || !z)) {
            return 0;
        }
        boolean zH = o.h(this);
        int measuredWidth = zH ? getMeasuredWidth() : 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((androidx.appcompat.app.a.a) childAt.getLayoutParams()).a & 8388615) == 8388611) {
                measuredWidth = zH ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zH ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i4 = zH ? this.t : -this.u;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(z90.e.s);
            if (!zH) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i2 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i4) + i2);
    }

    public void K(int i) {
        if (i != 0) {
            this.o = 0;
            getMenu().clear();
            inflateMenu(i);
        }
    }

    public void N(int i, int i2) {
        this.o = i2;
        this.p = true;
        H(i, this.q);
        I(i);
        this.e = i;
    }

    boolean O(int i) {
        float f2 = i;
        if (f2 == getTopEdgeTreatment().h()) {
            return false;
        }
        getTopEdgeTreatment().n(f2);
        this.b.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.b.O();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public int getFabAlignmentMode() {
        return this.e;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.i;
    }

    public int getFabAnchorMode() {
        return this.g;
    }

    public int getFabAnimationMode() {
        return this.f;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().e();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().g();
    }

    public boolean getHideOnScroll() {
        return this.l;
    }

    public int getMenuAlignmentMode() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.b);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            w();
            M();
            final View viewD = D();
            if (viewD != null && viewD.isLaidOut()) {
                viewD.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewD.requestLayout();
                    }
                });
            }
        }
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.e = savedState.c;
        this.q = savedState.d;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.bottomappbar.BottomAppBar$SavedState] */
    protected Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        savedState.c = this.e;
        savedState.d = this.q;
        return savedState;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.b.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().j(f2);
            this.b.invalidateSelf();
            M();
        }
    }

    public void setElevation(float f2) {
        this.b.h0(f2);
        getBehavior().R(this, this.b.J() - this.b.I());
    }

    public void setFabAlignmentMode(int i) {
        N(i, 0);
    }

    public void setFabAlignmentModeEndMargin(int i) {
        if (this.i != i) {
            this.i = i;
            M();
        }
    }

    public void setFabAnchorMode(int i) {
        this.g = i;
        M();
        View viewD = D();
        if (viewD != null) {
            R(this, viewD);
            viewD.requestLayout();
            this.b.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i) {
        this.f = i;
    }

    void setFabCornerSize(float f2) {
        if (f2 != getTopEdgeTreatment().d()) {
            getTopEdgeTreatment().k(f2);
            this.b.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().l(f2);
            this.b.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m(f2);
            this.b.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.l = z;
    }

    public void setMenuAlignmentMode(int i) {
        if (this.j != i) {
            this.j = i;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                P(actionMenuView, this.e, G());
            }
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(J(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.a = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    protected void x(int i, List<Animator> list) {
        FloatingActionButton floatingActionButtonC = C();
        if (floatingActionButtonC == null || floatingActionButtonC.m()) {
            return;
        }
        B();
        floatingActionButtonC.k(new b(i));
    }

    public Behavior getBehavior() {
        if (this.r == null) {
            this.r = new Behavior();
        }
        return this.r;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        private final Rect p;
        private WeakReference<BottomAppBar> q;
        private int r;
        private final View.OnLayoutChangeListener s;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View, com.google.android.material.bottomappbar.BottomAppBar] */
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ?? r2 = (BottomAppBar) Behavior.this.q.get();
                if (r2 == 0 || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.h(Behavior.this.p);
                    int iHeight = Behavior.this.p.height();
                    r2.O(iHeight);
                    r2.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.p)));
                    height = iHeight;
                }
                CoordinatorLayout.f layoutParams = view.getLayoutParams();
                if (Behavior.this.r == 0) {
                    if (((BottomAppBar) r2).g == 1) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = r2.getBottomInset() + (r2.getResources().getDimensionPixelOffset(z90.e.b0) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = r2.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = r2.getRightInset();
                    if (o.h(view)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += ((BottomAppBar) r2).h;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += ((BottomAppBar) r2).h;
                    }
                }
                r2.M();
            }
        }

        public Behavior() {
            this.s = new a();
            this.p = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean p(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.q = new WeakReference<>(bottomAppBar);
            View viewD = bottomAppBar.D();
            if (viewD != null && !viewD.isLaidOut()) {
                BottomAppBar.R(bottomAppBar, viewD);
                this.r = ((ViewGroup.MarginLayoutParams) viewD.getLayoutParams()).bottomMargin;
                if (viewD instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewD;
                    if (bottomAppBar.g == 0 && bottomAppBar.k) {
                        floatingActionButton.setElevation(0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(z90.b.f);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(z90.b.e);
                    }
                    bottomAppBar.v(floatingActionButton);
                }
                viewD.addOnLayoutChangeListener(this.s);
                bottomAppBar.M();
            }
            coordinatorLayout.I(bottomAppBar, i);
            return super.p(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public boolean E(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.E(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.s = new a();
            this.p = new Rect();
        }
    }
}
