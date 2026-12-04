package jp.tokyodisneyresort.portalapp.ui.behaviors;

import Ka.l;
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
import jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior;
import n0.J;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: ScrollOutTabBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 L*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001,B\u001b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010!\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"JO\u0010'\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010*R\u0016\u0010.\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u00106\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00100R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R.\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\b\u0002\u0010ER*\u0010K\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010-\u001a\u0004\bH\u00105\"\u0004\bI\u0010J¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "Landroid/view/View;", "V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "tab", "tabContent", "Lza/G;", "P", "(Landroid/view/View;Landroid/view/View;)V", "S", "", "translationY", "K", "(FLandroid/view/View;Landroid/view/View;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "", "layoutDirection", "", "l", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "coordinatorLayout", "directTargetChild", "target", "axes", "type", "A", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "s", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII)V", "O", "()V", "R", "a", "Z", "isAnimating", "b", "I", "scrollDirection", "value", "c", "M", "()Z", "isTabVisible", "d", "parentHeight", "Landroid/animation/ValueAnimator;", "e", "Landroid/animation/ValueAnimator;", "currentAnimator", "f", "Landroid/view/View;", "g", "Lkotlin/Function1;", "h", "LKa/l;", "L", "()LKa/l;", "(LKa/l;)V", "onScrolled", "i", "getHideTabAlways", "U", "(Z)V", "hideTabAlways", "j", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ScrollOutTabBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isAnimating;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int scrollDirection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isTabVisible;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int parentHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ValueAnimator currentAnimator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private View tab;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private View tabContent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private l<? super Integer, G> onScrolled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean hideTabAlways;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScrollOutTabBehavior.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior$a;", "", "<init>", "()V", "Landroid/view/View;", "V", "view", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "a", "(Landroid/view/View;)Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "", "SCROLL_UP", "I", "SCROLL_DOWN", "SCROLL_NONE", "", "ANIMATION_DURATION", "J", "POSITION_TAB", "POSITION_TAB_CONTENT", "SCROLL_THRESHOLD", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final <V extends View> ScrollOutTabBehavior<V> a(V view) {
            C1346t.f(view, "view");
            CoordinatorLayout.f layoutParams = view.getLayoutParams();
            CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
            if (fVar == null) {
                throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
            }
            CoordinatorLayout.c cVarF = fVar.f();
            ScrollOutTabBehavior<V> scrollOutTabBehavior = cVarF instanceof ScrollOutTabBehavior ? (ScrollOutTabBehavior) cVarF : null;
            if (scrollOutTabBehavior != null) {
                return scrollOutTabBehavior;
            }
            throw new IllegalArgumentException("The view is not associated with ScrollOutTabBehavior");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ ScrollOutTabBehavior c;
        final /* synthetic */ View d;

        public b(View view, View view2, ScrollOutTabBehavior scrollOutTabBehavior, View view3) {
            this.a = view;
            this.b = view2;
            this.c = scrollOutTabBehavior;
            this.d = view3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float f = -this.b.getHeight();
            ScrollOutTabBehavior scrollOutTabBehavior = this.c;
            C1346t.c(this.b);
            View view = this.b;
            C1346t.c(this.d);
            scrollOutTabBehavior.K(f, view, this.d);
        }
    }

    /* JADX INFO: compiled from: ScrollOutTabBehavior.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationEnd", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ ScrollOutTabBehavior<V> a;

        c(ScrollOutTabBehavior<V> scrollOutTabBehavior) {
            this.a = scrollOutTabBehavior;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C1346t.f(animation, "animation");
            ((ScrollOutTabBehavior) this.a).isAnimating = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            ((ScrollOutTabBehavior) this.a).isAnimating = false;
            ((ScrollOutTabBehavior) this.a).isTabVisible = true;
            this.a.L().invoke(1);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            ((ScrollOutTabBehavior) this.a).isAnimating = true;
        }
    }

    /* JADX INFO: compiled from: ScrollOutTabBehavior.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationEnd", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ ScrollOutTabBehavior<V> a;

        d(ScrollOutTabBehavior<V> scrollOutTabBehavior) {
            this.a = scrollOutTabBehavior;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C1346t.f(animation, "animation");
            ((ScrollOutTabBehavior) this.a).isAnimating = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            ((ScrollOutTabBehavior) this.a).isAnimating = false;
            ((ScrollOutTabBehavior) this.a).isTabVisible = false;
            this.a.L().invoke(-1);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            ((ScrollOutTabBehavior) this.a).isAnimating = true;
        }
    }

    public ScrollOutTabBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isTabVisible = true;
        this.onScrolled = new l() { // from class: J8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ScrollOutTabBehavior.N(((Integer) obj).intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(float translationY, View tab, View tabContent) {
        tab.setTranslationY(translationY);
        tabContent.setTranslationY(translationY);
        ViewGroup.LayoutParams layoutParams = tabContent.getLayoutParams();
        C1346t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = ((-((int) translationY)) + this.parentHeight) - layoutParams2.topMargin;
        tabContent.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(int i) {
        return G.a;
    }

    private final void P(final View tab, final View tabContent) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-tab.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: J8.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScrollOutTabBehavior.Q(this.a, tab, tabContent, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addListener(new c(this));
        this.currentAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(ScrollOutTabBehavior scrollOutTabBehavior, View view, View view2, ValueAnimator animation) {
        C1346t.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        scrollOutTabBehavior.K(((Float) animatedValue).floatValue(), view, view2);
    }

    private final void S(final View tab, final View tabContent) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -tab.getHeight());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: J8.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScrollOutTabBehavior.T(this.a, tab, tabContent, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addListener(new d(this));
        this.currentAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(ScrollOutTabBehavior scrollOutTabBehavior, View view, View view2, ValueAnimator animation) {
        C1346t.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        scrollOutTabBehavior.K(((Float) animatedValue).floatValue(), view, view2);
    }

    public boolean A(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int axes, int type) {
        C1346t.f(coordinatorLayout, "coordinatorLayout");
        C1346t.f(child, "child");
        C1346t.f(directTargetChild, "directTargetChild");
        C1346t.f(target, "target");
        return axes == 2;
    }

    public final l<Integer, G> L() {
        return this.onScrolled;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final boolean getIsTabVisible() {
        return this.isTabVisible;
    }

    public final void O() {
        View view;
        View view2 = this.tab;
        if (view2 == null || (view = this.tabContent) == null) {
            return;
        }
        P(view2, view);
    }

    public final void R() {
        View view;
        View view2 = this.tab;
        if (view2 == null || (view = this.tabContent) == null) {
            return;
        }
        S(view2, view);
    }

    public final void U(boolean z) {
        View view;
        if (this.hideTabAlways == z) {
            return;
        }
        this.hideTabAlways = z;
        View view2 = this.tab;
        if (view2 == null || (view = this.tabContent) == null) {
            return;
        }
        if (z && this.isTabVisible) {
            S(view2, view);
        } else {
            if (z || this.isTabVisible) {
                return;
            }
            P(view2, view);
        }
    }

    public final void V(l<? super Integer, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onScrolled = lVar;
    }

    public boolean l(CoordinatorLayout parent, V child, int layoutDirection) {
        C1346t.f(parent, "parent");
        C1346t.f(child, "child");
        this.parentHeight = parent.getHeight();
        ViewGroup viewGroup = (ViewGroup) child;
        View childAt = viewGroup.getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        C1346t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int i = ((FrameLayout.LayoutParams) layoutParams).topMargin;
        View childAt2 = viewGroup.getChildAt(1);
        ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
        C1346t.d(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        layoutParams3.setMargins(0, childAt.getHeight() + i, 0, 0);
        childAt2.setLayoutParams(layoutParams3);
        if ((this.tab == null || this.tabContent == null) && this.hideTabAlways) {
            this.isTabVisible = false;
            C1346t.c(childAt);
            J.a(childAt, new b(childAt, childAt, this, childAt2));
        }
        this.tab = childAt;
        this.tabContent = childAt2;
        return super.l(parent, child, layoutDirection);
    }

    public void s(CoordinatorLayout coordinatorLayout, V child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        int i;
        C1346t.f(coordinatorLayout, "coordinatorLayout");
        C1346t.f(child, "child");
        C1346t.f(target, "target");
        super.s(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type);
        ViewGroup viewGroup = (ViewGroup) child;
        View childAt = viewGroup.getChildAt(0);
        View childAt2 = viewGroup.getChildAt(1);
        if (this.hideTabAlways) {
            if (this.isTabVisible) {
                C1346t.c(childAt);
                C1346t.c(childAt2);
                S(childAt, childAt2);
                return;
            }
            return;
        }
        if (this.isAnimating) {
            return;
        }
        if (Math.abs(dyConsumed) > 25 || Math.abs(dyUnconsumed) > 25) {
            if (dyConsumed > 0 || dyUnconsumed > 0) {
                i = -1;
            } else if (dyConsumed >= 0 && dyUnconsumed >= 0) {
                return;
            } else {
                i = 1;
            }
            if (this.scrollDirection == i) {
                return;
            }
            if (i == -1 && this.isTabVisible) {
                C1346t.c(childAt);
                C1346t.c(childAt2);
                S(childAt, childAt2);
            } else if (i == 1 && !this.isTabVisible) {
                C1346t.c(childAt);
                C1346t.c(childAt2);
                P(childAt, childAt2);
            }
            this.scrollDirection = i;
        }
    }
}
