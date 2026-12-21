package jp.tokyodisneyresort.portalapp.ui.behaviors;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import jp.tokyodisneyresort.portalapp.ui.behaviors.OlcPortalBottomSheetBehavior;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OlcPortalBottomSheetBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 4*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00015B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JO\u0010 \u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u0010/\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/OlcPortalBottomSheetBehavior;", "Landroid/view/View;", "V", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "tab", "tabContent", "Lza/G;", "p0", "(Landroid/view/View;Landroid/view/View;)V", "r0", "o0", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "", "layoutDirection", "", "l", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "coordinatorLayout", "target", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "type", "s", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII)V", "", "state", "d0", "(J)V", "x", "Z", "isAnimating", "y", "I", "scrollDirection", "z", "isTabVisible", "A", "parentHeight", "Landroid/animation/ValueAnimator;", "B", "Landroid/animation/ValueAnimator;", "currentAnimator", "C", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcPortalBottomSheetBehavior<V extends View> extends CustomBottomSheetBehavior<V> {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private int parentHeight;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator currentAnimator;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimating;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int scrollDirection;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isTabVisible;

    /* JADX INFO: compiled from: OlcPortalBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/OlcPortalBottomSheetBehavior$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ OlcPortalBottomSheetBehavior<V> f43224a;

        b(OlcPortalBottomSheetBehavior<V> olcPortalBottomSheetBehavior) {
            this.f43224a = olcPortalBottomSheetBehavior;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C4448t.f(animation, "animation");
            ((OlcPortalBottomSheetBehavior) this.f43224a).isAnimating = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            ((OlcPortalBottomSheetBehavior) this.f43224a).isAnimating = false;
            ((OlcPortalBottomSheetBehavior) this.f43224a).isTabVisible = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            ((OlcPortalBottomSheetBehavior) this.f43224a).isAnimating = true;
        }
    }

    /* JADX INFO: compiled from: OlcPortalBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/OlcPortalBottomSheetBehavior$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ OlcPortalBottomSheetBehavior<V> f43225a;

        c(OlcPortalBottomSheetBehavior<V> olcPortalBottomSheetBehavior) {
            this.f43225a = olcPortalBottomSheetBehavior;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C4448t.f(animation, "animation");
            ((OlcPortalBottomSheetBehavior) this.f43225a).isAnimating = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            ((OlcPortalBottomSheetBehavior) this.f43225a).isAnimating = false;
            ((OlcPortalBottomSheetBehavior) this.f43225a).isTabVisible = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            ((OlcPortalBottomSheetBehavior) this.f43225a).isAnimating = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcPortalBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        this.isTabVisible = true;
    }

    private final void o0(View tab, View tabContent) {
        tab.setTranslationY(0.0f);
        tabContent.setTranslationY(0.0f);
        ViewGroup.LayoutParams layoutParams = tabContent.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = this.parentHeight - tab.getHeight();
        tabContent.setLayoutParams(layoutParams2);
        this.isTabVisible = true;
        this.scrollDirection = 0;
        this.currentAnimator = null;
    }

    private final void p0(final View tab, final View tabContent) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-tab.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: I8.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                OlcPortalBottomSheetBehavior.q0(tab, tabContent, this, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addListener(new b(this));
        this.currentAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(View view, View view2, OlcPortalBottomSheetBehavior olcPortalBottomSheetBehavior, ValueAnimator animation) {
        C4448t.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        view.setTranslationY(fFloatValue);
        view2.setTranslationY(fFloatValue);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = (olcPortalBottomSheetBehavior.parentHeight - view.getHeight()) - ((int) fFloatValue);
        view2.setLayoutParams(layoutParams2);
    }

    private final void r0(final View tab, final View tabContent) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -tab.getHeight());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: I8.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                OlcPortalBottomSheetBehavior.s0(tab, tabContent, this, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addListener(new c(this));
        this.currentAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(View view, View view2, OlcPortalBottomSheetBehavior olcPortalBottomSheetBehavior, ValueAnimator animation) {
        C4448t.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        view.setTranslationY(fFloatValue);
        view2.setTranslationY(fFloatValue);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = (olcPortalBottomSheetBehavior.parentHeight - view.getHeight()) - ((int) fFloatValue);
        view2.setLayoutParams(layoutParams2);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior
    protected void d0(long state) {
        super.d0(state);
        if (this.isAnimating || state == 4) {
            return;
        }
        WeakReference<View> weakReferenceV = V();
        View view = weakReferenceV != null ? weakReferenceV.get() : null;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            View childAt = viewGroup.getChildAt(0);
            View childAt2 = viewGroup.getChildAt(1);
            C4448t.c(childAt);
            C4448t.c(childAt2);
            o0(childAt, childAt2);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout parent, V child, int layoutDirection) {
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        this.parentHeight = parent.getHeight();
        ViewGroup viewGroup = (ViewGroup) child;
        View childAt = viewGroup.getChildAt(0);
        View childAt2 = viewGroup.getChildAt(1);
        ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(0, childAt.getHeight(), 0, 0);
        childAt2.setLayoutParams(layoutParams2);
        return super.l(parent, child, layoutDirection);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void s(CoordinatorLayout coordinatorLayout, V child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(target, "target");
        super.s(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type);
        if (getState() != 4 || this.isAnimating || Math.abs(dyConsumed) <= 25) {
            return;
        }
        int i10 = dyConsumed > 0 ? -1 : 1;
        if (this.scrollDirection == i10) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) child;
        View childAt = viewGroup.getChildAt(0);
        View childAt2 = viewGroup.getChildAt(1);
        if (i10 == -1 && this.isTabVisible) {
            C4448t.c(childAt);
            C4448t.c(childAt2);
            r0(childAt, childAt2);
        } else if (i10 == 1 && !this.isTabVisible) {
            C4448t.c(childAt);
            C4448t.c(childAt2);
            p0(childAt, childAt2);
        }
        this.scrollDirection = i10;
    }
}
