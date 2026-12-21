package jp.tokyodisneyresort.portalapp.ui.behaviors;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ReloadButtonBehavior;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: ReloadButtonBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001)B\u001b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 JO\u0010%\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0010R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010*R\u0016\u00105\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u0001068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior;", "Landroid/view/View;", "V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "child", "Lza/G;", "K", "(Landroid/view/View;)V", "view", "M", "I", "L", "()V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "", "layoutDirection", "", "l", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "coordinatorLayout", "directTargetChild", "target", "axes", "type", "A", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "s", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII)V", "O", "()Lza/G;", "a", "Z", "isAnimating", "b", "scrollDirection", "", "c", "F", "translationY", "d", "isInitialized", "e", "isVisible", "Ljava/lang/ref/WeakReference;", "f", "Ljava/lang/ref/WeakReference;", "viewRef", "g", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReloadButtonBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimating;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int scrollDirection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isInitialized;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isVisible;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private WeakReference<View> viewRef;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.behaviors.ReloadButtonBehavior$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReloadButtonBehavior.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior$a;", "", "<init>", "()V", "Landroid/view/View;", "V", "view", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior;", "a", "(Landroid/view/View;)Ljp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior;", "", "SCROLL_UP", "I", "SCROLL_DOWN", "SCROLL_NONE", "", "ANIMATION_DURATION", "J", "SCROLL_THRESHOLD", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final <V extends View> ReloadButtonBehavior<V> a(V view) {
            C4448t.f(view, "view");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof CoordinatorLayout.f)) {
                throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
            }
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) layoutParams).f();
            if (cVarF instanceof ReloadButtonBehavior) {
                return (ReloadButtonBehavior) cVarF;
            }
            throw new IllegalArgumentException("The view is not associated with ReloadButtonBehavior");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ReloadButtonBehavior.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReloadButtonBehavior<V> f43233a;

        b(ReloadButtonBehavior<V> reloadButtonBehavior) {
            this.f43233a = reloadButtonBehavior;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C4448t.f(animation, "animation");
            ((ReloadButtonBehavior) this.f43233a).isAnimating = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            ((ReloadButtonBehavior) this.f43233a).isAnimating = false;
            ((ReloadButtonBehavior) this.f43233a).isVisible = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            ((ReloadButtonBehavior) this.f43233a).isAnimating = true;
        }
    }

    /* JADX INFO: compiled from: ReloadButtonBehavior.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/ReloadButtonBehavior$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReloadButtonBehavior<V> f43234a;

        c(ReloadButtonBehavior<V> reloadButtonBehavior) {
            this.f43234a = reloadButtonBehavior;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C4448t.f(animation, "animation");
            ((ReloadButtonBehavior) this.f43234a).isAnimating = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            ((ReloadButtonBehavior) this.f43234a).isAnimating = false;
            ((ReloadButtonBehavior) this.f43234a).isVisible = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            ((ReloadButtonBehavior) this.f43234a).isAnimating = true;
        }
    }

    public ReloadButtonBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.translationY = 400.0f;
    }

    private final void I(final View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.translationY);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: I8.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ReloadButtonBehavior.J(view, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addListener(new b(this));
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(View view, ValueAnimator animation) {
        C4448t.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(((Float) animatedValue).floatValue());
    }

    private final void K(View child) {
        this.isInitialized = true;
        child.setTranslationY(this.translationY);
        this.isVisible = false;
    }

    private final void M(final View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.translationY, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: I8.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ReloadButtonBehavior.N(view, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addListener(new c(this));
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(View view, ValueAnimator animation) {
        C4448t.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(((Float) animatedValue).floatValue());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int axes, int type) {
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(directTargetChild, "directTargetChild");
        C4448t.f(target, "target");
        return axes == 2;
    }

    public final void L() {
        if (!this.isVisible || this.isAnimating) {
            return;
        }
        WeakReference<View> weakReference = this.viewRef;
        if (weakReference == null) {
            C4448t.w("viewRef");
            weakReference = null;
        }
        View view = weakReference.get();
        if (view != null) {
            I(view);
            this.scrollDirection = 0;
        }
    }

    public final G O() {
        WeakReference<View> weakReference = this.viewRef;
        if (weakReference == null) {
            C4448t.w("viewRef");
            weakReference = null;
        }
        View view = weakReference.get();
        if (view == null) {
            return null;
        }
        M(view);
        return G.f62060a;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout parent, V child, int layoutDirection) {
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        if (!this.isInitialized) {
            K(child);
        }
        this.viewRef = new WeakReference<>(child);
        return super.l(parent, child, layoutDirection);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void s(CoordinatorLayout coordinatorLayout, V child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        int i10;
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(target, "target");
        super.s(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type);
        if (this.isAnimating) {
            return;
        }
        if (Math.abs(dyConsumed) > 25 || dyUnconsumed > 25) {
            if (dyConsumed > 0 || dyUnconsumed > 0) {
                i10 = -1;
            } else if (dyConsumed >= 0) {
                return;
            } else {
                i10 = 1;
            }
            if (this.scrollDirection == i10) {
                return;
            }
            if ((i10 == 1 || dyUnconsumed > 0) && this.isVisible) {
                I(child);
            } else if (i10 == -1 && !this.isVisible) {
                M(child);
            }
            this.scrollDirection = i10;
        }
    }
}
