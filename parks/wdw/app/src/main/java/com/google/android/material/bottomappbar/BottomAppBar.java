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
import bb0.h;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.o;
import gb0.i;
import gb0.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qa0.l;

/* JADX INFO: loaded from: classes30.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    private static final int G0 = l.Widget_MaterialComponents_BottomAppBar;
    private static final int H0 = qa0.c.motionDurationLong2;
    private static final int I0 = qa0.c.motionEasingEmphasizedInterpolator;
    private boolean A0;
    private Behavior B0;
    private int C0;
    private int D0;
    private int E0;
    AnimatorListenerAdapter F0;
    private Integer W;
    private final i h0;
    private Animator m0;
    private Animator n0;
    private int o0;
    private int p0;
    private int q0;
    private final int r0;
    private int s0;
    private int t0;
    private final boolean u0;
    private boolean v0;
    private int w0;
    private ArrayList<g> x0;
    private int y0;
    private boolean z0;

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
            BottomAppBar.this.s0();
            BottomAppBar.this.m0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.t0();
        }
    }

    class b extends FloatingActionButton.b {
        final /* synthetic */ int a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.s0();
            }
        }

        b(int i) {
            this.a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.x0(this.a));
            floatingActionButton.p(new a());
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.s0();
            BottomAppBar.this.z0 = false;
            BottomAppBar.this.n0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.t0();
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
            boolean z = BottomAppBar.this.y0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.C0(bottomAppBar.y0);
            BottomAppBar.this.I0(this.b, this.c, this.d, z);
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
            actionMenuView.setTranslationX(BottomAppBar.this.w0(actionMenuView, this.b, this.c));
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.F0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonU0 = BottomAppBar.this.u0();
            if (floatingActionButtonU0 != null) {
                floatingActionButtonU0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A0(int i) {
        if (this.o0 == i || !isLaidOut()) {
            return;
        }
        Animator animator = this.m0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.p0 == 1) {
            q0(i, arrayList);
        } else {
            p0(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(h.g(getContext(), I0, ra0.a.a));
        this.m0 = animatorSet;
        animatorSet.addListener(new a());
        this.m0.start();
    }

    private Drawable B0(Drawable drawable) {
        if (drawable == null || this.W == null) {
            return drawable;
        }
        Drawable drawableR = n4.a.r(drawable.mutate());
        drawableR.setTint(this.W.intValue());
        return drawableR;
    }

    private void D0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.n0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (y0()) {
            H0(actionMenuView, this.o0, this.A0);
        } else {
            H0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        getTopEdgeTreatment().n(getFabTranslationX());
        this.h0.j0((this.A0 && y0() && this.q0 == 1) ? 1.0f : BitmapDescriptorFactory.HUE_RED);
        View viewV0 = v0();
        if (viewV0 != null) {
            viewV0.setTranslationY(getFabTranslationY());
            viewV0.setTranslationX(getFabTranslationX());
        }
    }

    private void H0(ActionMenuView actionMenuView, int i, boolean z) {
        I0(actionMenuView, i, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        e eVar = new e(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f layoutParams = view.getLayoutParams();
        layoutParams.d = 17;
        int i = bottomAppBar.q0;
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
        return this.C0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getFabAlignmentAnimationDuration() {
        return h.f(getContext(), H0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return x0(this.o0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float getFabTranslationY() {
        if (this.q0 == 1) {
            return -getTopEdgeTreatment().c();
        }
        View viewV0 = v0();
        return viewV0 != null ? (-((getMeasuredHeight() + getBottomInset()) - viewV0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.E0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.D0;
    }

    private com.google.android.material.bottomappbar.b getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.b) this.h0.K().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(FloatingActionButton floatingActionButton) {
        floatingActionButton.d(this.F0);
        floatingActionButton.e(new f());
        floatingActionButton.f(null);
    }

    private void o0() {
        Animator animator = this.n0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.m0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void q0(int i, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(u0(), "translationX", x0(i));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    private void r0(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - w0(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", BitmapDescriptorFactory.HUE_RED);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new d(actionMenuView, i, z));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        ArrayList<g> arrayList;
        int i = this.w0 - 1;
        this.w0 = i;
        if (i != 0 || (arrayList = this.x0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        ArrayList<g> arrayList;
        int i = this.w0;
        this.w0 = i + 1;
        if (i != 0 || (arrayList = this.x0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton u0() {
        View viewV0 = v0();
        if (viewV0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewV0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public View v0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : getParent().getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public float x0(int i) {
        boolean zI = o.i(this);
        if (i != 1) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        View viewV0 = v0();
        return ((getMeasuredWidth() / 2) - ((zI ? this.E0 : this.D0) + ((this.s0 == -1 || viewV0 == null) ? this.r0 : (viewV0.getMeasuredWidth() / 2) + this.s0))) * (zI ? -1 : 1);
    }

    private boolean y0() {
        FloatingActionButton floatingActionButtonU0 = u0();
        return floatingActionButtonU0 != null && floatingActionButtonU0.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void z0(int i, boolean z) {
        if (!isLaidOut()) {
            this.z0 = false;
            C0(this.y0);
            return;
        }
        Animator animator = this.n0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!y0()) {
            i = 0;
            z = false;
        }
        r0(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.n0 = animatorSet;
        animatorSet.addListener(new c());
        this.n0.start();
    }

    public void C0(int i) {
        if (i != 0) {
            this.y0 = 0;
            getMenu().clear();
            x(i);
        }
    }

    public void F0(int i, int i2) {
        this.y0 = i2;
        this.z0 = true;
        z0(i, this.A0);
        A0(i);
        this.o0 = i;
    }

    boolean G0(int i) {
        float f2 = i;
        if (f2 == getTopEdgeTreatment().g()) {
            return false;
        }
        getTopEdgeTreatment().m(f2);
        this.h0.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.h0.O();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public int getFabAlignmentMode() {
        return this.o0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.s0;
    }

    public int getFabAnchorMode() {
        return this.q0;
    }

    public int getFabAnimationMode() {
        return this.p0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().e();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f();
    }

    public boolean getHideOnScroll() {
        return this.v0;
    }

    public int getMenuAlignmentMode() {
        return this.t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.h0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            o0();
            E0();
            final View viewV0 = v0();
            if (viewV0 != null && viewV0.isLaidOut()) {
                viewV0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewV0.requestLayout();
                    }
                });
            }
        }
        D0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.o0 = savedState.c;
        this.A0 = savedState.d;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.bottomappbar.BottomAppBar$SavedState] */
    protected Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        savedState.c = this.o0;
        savedState.d = this.A0;
        return savedState;
    }

    protected void p0(int i, List<Animator> list) {
        FloatingActionButton floatingActionButtonU0 = u0();
        if (floatingActionButtonU0 == null || floatingActionButtonU0.l()) {
            return;
        }
        t0();
        floatingActionButtonU0.j(new b(i));
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.h0.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().h(f2);
            this.h0.invalidateSelf();
            E0();
        }
    }

    public void setElevation(float f2) {
        this.h0.h0(f2);
        getBehavior().j(this, this.h0.J() - this.h0.I());
    }

    public void setFabAlignmentMode(int i) {
        F0(i, 0);
    }

    public void setFabAlignmentModeEndMargin(int i) {
        if (this.s0 != i) {
            this.s0 = i;
            E0();
        }
    }

    public void setFabAnchorMode(int i) {
        this.q0 = i;
        E0();
        View viewV0 = v0();
        if (viewV0 != null) {
            J0(this, viewV0);
            viewV0.requestLayout();
            this.h0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i) {
        this.p0 = i;
    }

    void setFabCornerSize(float f2) {
        if (f2 != getTopEdgeTreatment().d()) {
            getTopEdgeTreatment().i(f2);
            this.h0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().j(f2);
            this.h0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().k(f2);
            this.h0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.v0 = z;
    }

    public void setMenuAlignmentMode(int i) {
        if (this.t0 != i) {
            this.t0 = i;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                H0(actionMenuView, this.o0, y0());
            }
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(B0(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.W = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int w0(ActionMenuView actionMenuView, int i, boolean z) {
        int i2 = 0;
        if (this.t0 != 1 && (i != 1 || !z)) {
            return 0;
        }
        boolean zI = o.i(this);
        int measuredWidth = zI ? getMeasuredWidth() : 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((androidx.appcompat.app.a.a) childAt.getLayoutParams()).a & 8388615) == 8388611) {
                measuredWidth = zI ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zI ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i4 = zI ? this.D0 : -this.E0;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(qa0.e.m3_bottomappbar_horizontal_padding);
            if (!zI) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i2 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i4) + i2);
    }

    public Behavior getBehavior() {
        if (this.B0 == null) {
            this.B0 = new Behavior();
        }
        return this.B0;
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
                    floatingActionButton.g(Behavior.this.p);
                    int iHeight = Behavior.this.p.height();
                    r2.G0(iHeight);
                    r2.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.p)));
                    height = iHeight;
                }
                CoordinatorLayout.f layoutParams = view.getLayoutParams();
                if (Behavior.this.r == 0) {
                    if (((BottomAppBar) r2).q0 == 1) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = r2.getBottomInset() + (r2.getResources().getDimensionPixelOffset(qa0.e.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = r2.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = r2.getRightInset();
                    if (o.i(view)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += ((BottomAppBar) r2).r0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += ((BottomAppBar) r2).r0;
                    }
                }
                r2.E0();
            }
        }

        public Behavior() {
            this.s = new a();
            this.p = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.q = new WeakReference<>(bottomAppBar);
            View viewV0 = bottomAppBar.v0();
            if (viewV0 != null && !viewV0.isLaidOut()) {
                BottomAppBar.J0(bottomAppBar, viewV0);
                this.r = ((ViewGroup.MarginLayoutParams) viewV0.getLayoutParams()).bottomMargin;
                if (viewV0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewV0;
                    if (bottomAppBar.q0 == 0 && bottomAppBar.u0) {
                        floatingActionButton.setElevation(BitmapDescriptorFactory.HUE_RED);
                        floatingActionButton.setCompatElevation(BitmapDescriptorFactory.HUE_RED);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(qa0.b.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(qa0.b.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.n0(floatingActionButton);
                }
                viewV0.addOnLayoutChangeListener(this.s);
                bottomAppBar.E0();
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.s = new a();
            this.p = new Rect();
        }
    }
}
