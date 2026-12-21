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
import com.google.android.material.R$animator;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private static final int f30547I0 = R$style.Widget_MaterialComponents_BottomAppBar;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f30548A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private boolean f30549B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f30550C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private Behavior f30551D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f30552E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f30553F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private int f30554G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    AnimatorListenerAdapter f30555H0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Integer f30556q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final int f30557r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final p189o5.g f30558s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Animator f30559t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Animator f30560u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f30561v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f30562w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f30563x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f30564y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ArrayList<g> f30565z0;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.o0();
            BottomAppBar.this.f30559t0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.p0();
        }
    }

    class b extends FloatingActionButton.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f30572a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.o0();
            }
        }

        b(int i10) {
            this.f30572a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.t0(this.f30572a));
            floatingActionButton.s(new a());
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.o0();
            BottomAppBar.this.f30549B0 = false;
            BottomAppBar.this.f30560u0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.p0();
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f30577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f30578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f30579d;

        d(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f30577b = actionMenuView;
            this.f30578c = i10;
            this.f30579d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f30576a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f30576a) {
                return;
            }
            boolean z10 = BottomAppBar.this.f30548A0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.y0(bottomAppBar.f30548A0);
            BottomAppBar.this.E0(this.f30577b, this.f30578c, this.f30579d, z10);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f30581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f30582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f30583c;

        e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f30581a = actionMenuView;
            this.f30582b = i10;
            this.f30583c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f30581a;
            actionMenuView.setTranslationX(BottomAppBar.this.s0(actionMenuView, this.f30582b, this.f30583c));
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f30555H0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonQ0 = BottomAppBar.this.q0();
            if (floatingActionButtonQ0 != null) {
                floatingActionButtonQ0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    static class h extends p236s0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f30586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f30587d;

        class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f30586c);
            parcel.writeInt(this.f30587d ? 1 : 0);
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f30586c = parcel.readInt();
            this.f30587d = parcel.readInt() != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        getTopEdgeTreatment().r(getFabTranslationX());
        View viewR0 = r0();
        this.f30558s0.a0((this.f30550C0 && u0()) ? 1.0f : 0.0f);
        if (viewR0 != null) {
            viewR0.setTranslationY(getFabTranslationY());
            viewR0.setTranslationX(getFabTranslationX());
        }
    }

    private void D0(ActionMenuView actionMenuView, int i10, boolean z10) {
        E0(actionMenuView, i10, z10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        e eVar = new e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f30552E0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return t0(this.f30561v0);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f30554G0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f30553F0;
    }

    private com.google.android.material.bottomappbar.a getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.a) this.f30558s0.E().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.f30555H0);
        floatingActionButton.f(new f());
        floatingActionButton.g(null);
    }

    private void k0() {
        Animator animator = this.f30560u0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f30559t0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void m0(int i10, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(q0(), "translationX", t0(i10));
        objectAnimatorOfFloat.setDuration(300L);
        list.add(objectAnimatorOfFloat);
    }

    private void n0(int i10, boolean z10, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - s0(actionMenuView, i10, z10)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.addListener(new d(actionMenuView, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(150L);
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        ArrayList<g> arrayList;
        int i10 = this.f30564y0 - 1;
        this.f30564y0 = i10;
        if (i10 != 0 || (arrayList = this.f30565z0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0() {
        ArrayList<g> arrayList;
        int i10 = this.f30564y0;
        this.f30564y0 = i10 + 1;
        if (i10 != 0 || (arrayList = this.f30565z0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton q0() {
        View viewR0 = r0();
        if (viewR0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewR0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View r0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).u(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float t0(int i10) {
        boolean zE = o.e(this);
        if (i10 == 1) {
            return ((getMeasuredWidth() / 2) - (this.f30557r0 + (zE ? this.f30554G0 : this.f30553F0))) * (zE ? -1 : 1);
        }
        return 0.0f;
    }

    private boolean u0() {
        FloatingActionButton floatingActionButtonQ0 = q0();
        return floatingActionButtonQ0 != null && floatingActionButtonQ0.o();
    }

    private void v0(int i10, boolean z10) {
        if (!Q.P(this)) {
            this.f30549B0 = false;
            y0(this.f30548A0);
            return;
        }
        Animator animator = this.f30560u0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!u0()) {
            i10 = 0;
            z10 = false;
        }
        n0(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f30560u0 = animatorSet;
        animatorSet.addListener(new c());
        this.f30560u0.start();
    }

    private void w0(int i10) {
        if (this.f30561v0 == i10 || !Q.P(this)) {
            return;
        }
        Animator animator = this.f30559t0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f30562w0 == 1) {
            m0(i10, arrayList);
        } else {
            l0(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f30559t0 = animatorSet;
        animatorSet.addListener(new a());
        this.f30559t0.start();
    }

    private Drawable x0(Drawable drawable) {
        if (drawable == null || this.f30556q0 == null) {
            return drawable;
        }
        Drawable drawableL = p028c0.a.l(drawable.mutate());
        p028c0.a.h(drawableL, this.f30556q0.intValue());
        return drawableL;
    }

    private void z0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f30560u0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (u0()) {
            D0(actionMenuView, this.f30561v0, this.f30550C0);
        } else {
            D0(actionMenuView, 0, false);
        }
    }

    public void B0(int i10, int i11) {
        this.f30548A0 = i11;
        this.f30549B0 = true;
        v0(i10, this.f30550C0);
        w0(i10);
        this.f30561v0 = i10;
    }

    boolean C0(int i10) {
        float f10 = i10;
        if (f10 == getTopEdgeTreatment().l()) {
            return false;
        }
        getTopEdgeTreatment().q(f10);
        this.f30558s0.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.f30558s0.G();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().e();
    }

    public int getFabAlignmentMode() {
        return this.f30561v0;
    }

    public int getFabAnimationMode() {
        return this.f30562w0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().g();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().j();
    }

    public boolean getHideOnScroll() {
        return this.f30563x0;
    }

    protected void l0(int i10, List<Animator> list) {
        FloatingActionButton floatingActionButtonQ0 = q0();
        if (floatingActionButtonQ0 == null || floatingActionButtonQ0.n()) {
            return;
        }
        p0();
        floatingActionButtonQ0.l(new b(i10));
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        p189o5.h.f(this, this.f30558s0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            k0();
            A0();
        }
        z0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        this.f30561v0 = hVar.f30586c;
        this.f30550C0 = hVar.f30587d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f30586c = this.f30561v0;
        hVar.f30587d = this.f30550C0;
        return hVar;
    }

    protected int s0(ActionMenuView actionMenuView, int i10, boolean z10) {
        if (i10 != 1 || !z10) {
            return 0;
        }
        boolean zE = o.e(this);
        int measuredWidth = zE ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f15336a & 8388615) == 8388611) {
                measuredWidth = zE ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zE ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zE ? this.f30553F0 : -this.f30554G0));
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        p028c0.a.i(this.f30558s0, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m(f10);
            this.f30558s0.invalidateSelf();
            A0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.f30558s0.Y(f10);
        getBehavior().I(this, this.f30558s0.D() - this.f30558s0.C());
    }

    public void setFabAlignmentMode(int i10) {
        B0(i10, 0);
    }

    public void setFabAnimationMode(int i10) {
        this.f30562w0 = i10;
    }

    void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().f()) {
            getTopEdgeTreatment().n(f10);
            this.f30558s0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().o(f10);
            this.f30558s0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().p(f10);
            this.f30558s0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f30563x0 = z10;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(x0(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f30556q0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void y0(int i10) {
        if (i10 != 0) {
            this.f30548A0 = 0;
            getMenu().clear();
            x(i10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f30551D0 == null) {
            this.f30551D0 = new Behavior();
        }
        return this.f30551D0;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Rect f30566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<BottomAppBar> f30567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f30568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final View.OnLayoutChangeListener f30569h;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f30567f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.j(Behavior.this.f30566e);
                int iHeight = Behavior.this.f30566e.height();
                bottomAppBar.C0(iHeight);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f30566e)));
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (Behavior.this.f30568g == 0) {
                    ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (o.e(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f30557r0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f30557r0;
                    }
                }
            }
        }

        public Behavior() {
            this.f30569h = new a();
            this.f30566e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f30567f = new WeakReference<>(bottomAppBar);
            View viewR0 = bottomAppBar.r0();
            if (viewR0 != null && !Q.P(viewR0)) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) viewR0.getLayoutParams();
                fVar.f17684d = 49;
                this.f30568g = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                if (viewR0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewR0;
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R$animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R$animator.mtrl_fab_hide_motion_spec);
                    }
                    floatingActionButton.addOnLayoutChangeListener(this.f30569h);
                    bottomAppBar.j0(floatingActionButton);
                }
                bottomAppBar.A0();
            }
            coordinatorLayout.K(bottomAppBar, i10);
            return super.l(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.A(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f30569h = new a();
            this.f30566e = new Rect();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
