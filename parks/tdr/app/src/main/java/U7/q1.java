package U7;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import java.util.List;
import jp.tokyodisneyresort.portalapp.utils.J0;
import n0.Q;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\r\u001a\u0019\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0013\u001aO\u0010\u001b\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010\"\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010!\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010&\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010(\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b(\u0010)\u001a\u0011\u0010*\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b*\u0010)\u001a+\u0010-\u001a\u00020\u0003*\u00020\u00002\u0006\u0010,\u001a\u00020+2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0019\u00100\u001a\u00020/*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b0\u00101\u001a9\u00106\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u00102\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u00062\b\b\u0002\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u00107\u001a9\u00108\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u00102\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u00062\b\b\u0002\u00105\u001a\u00020\u0006¢\u0006\u0004\b8\u00107\u001a\u0019\u0010:\u001a\u00020\u0003*\u00020\u00002\u0006\u00109\u001a\u00020\u001d¢\u0006\u0004\b:\u0010;\u001a#\u0010=\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010<\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>\u001a#\u0010?\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010<\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b?\u0010>\"\u0015\u0010B\u001a\u00020$*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0015\u0010D\u001a\u00020$*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bC\u0010A\"\u0015\u0010H\u001a\u00020E*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Landroid/view/View;", "Landroid/content/Intent;", "intent", "Lza/G;", "v", "(Landroid/view/View;Landroid/content/Intent;)V", "", "requestCode", "w", "(Landroid/view/View;Landroid/content/Intent;I)V", "Landroidx/core/app/b;", "options", "x", "(Landroid/view/View;Landroid/content/Intent;ILandroidx/core/app/b;)V", "z", "(Landroid/view/View;Landroid/content/Intent;Landroidx/core/app/b;)V", "y", "exit", "t", "(Landroid/view/View;Landroid/view/View;)V", "u", "animRes", "startVisibility", "endVisibility", "Lkotlin/Function0;", "onAnimationStart", "onAnimationEnd", "G", "(Landroid/view/View;IIILKa/a;LKa/a;)V", "", "fromX", "toX", "fromY", "toY", "E", "(Landroid/view/View;FFFF)V", "", "duration", "A", "(Landroid/view/View;J)V", "k", "(Landroid/view/View;)V", "j", "Landroid/view/animation/AlphaAnimation;", "animation", "g", "(Landroid/view/View;Landroid/view/animation/AlphaAnimation;LKa/a;)V", "", "p", "(Landroid/view/View;I)Z", "left", "top", "right", "bottom", "q", "(Landroid/view/View;IIII)V", "e", "widthPercent", "s", "(Landroid/view/View;F)V", "delay", "D", "(Landroid/view/View;II)V", "C", "n", "(Landroid/view/View;)J", "TRANSITION_TIME", "o", "WAIT_TIME", "Landroid/graphics/Point;", "m", "(Landroid/view/View;)Landroid/graphics/Point;", "pointOnScreen", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q1 {

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"ya/q1$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ View b;

        b(View view, View view2) {
            this.a = view;
            this.b = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            this.b.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            this.a.setVisibility(0);
            this.b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"ya/q1$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ View b;

        c(View view, View view2) {
            this.a = view;
            this.b = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            this.b.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            this.a.setVisibility(0);
            this.b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"ya/q1$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ Ka.a<G> c;
        final /* synthetic */ int d;
        final /* synthetic */ Ka.a<G> e;

        d(View view, int i, Ka.a<G> aVar, int i2, Ka.a<G> aVar2) {
            this.a = view;
            this.b = i;
            this.c = aVar;
            this.d = i2;
            this.e = aVar2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            super.onAnimationEnd(animation);
            this.a.setVisibility(this.d);
            this.e.invoke();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            super.onAnimationStart(animation);
            this.a.setVisibility(this.b);
            this.c.invoke();
        }
    }

    public static final void A(View view, long j) {
        C1346t.f(view, "<this>");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        view.startAnimation(alphaAnimation);
    }

    public static /* synthetic */ void B(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1200;
        }
        A(view, j);
    }

    public static final void C(View view, int i, int i2) {
        C1346t.f(view, "<this>");
        view.setAlpha(0.0f);
        Q.e(view).b(1.0f).g(i2).k(i).m();
    }

    public static final void D(View view, int i, int i2) {
        C1346t.f(view, "<this>");
        view.setAlpha(1.0f);
        Q.e(view).b(0.0f).g(i2).k(i).m();
    }

    public static final void E(View view, float f, float f2, float f3, float f4) {
        C1346t.f(view, "<this>");
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f3, f4, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(600L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        view.startAnimation(scaleAnimation);
    }

    public static /* synthetic */ void F(View view, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        E(view, f, f2, f3, f4);
    }

    public static final void G(View view, int i, int i2, int i3, Ka.a<G> onAnimationStart, Ka.a<G> onAnimationEnd) {
        C1346t.f(view, "<this>");
        C1346t.f(onAnimationStart, "onAnimationStart");
        C1346t.f(onAnimationEnd, "onAnimationEnd");
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), i);
        animatorLoadAnimator.addListener(new d(view, i2, onAnimationStart, i3, onAnimationEnd));
        view.clearAnimation();
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.start();
    }

    public static /* synthetic */ void H(View view, int i, int i2, int i3, Ka.a aVar, Ka.a aVar2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = view.getVisibility();
        }
        int i5 = i2;
        int i6 = (i4 & 4) != 0 ? i5 : i3;
        if ((i4 & 8) != 0) {
            aVar = new Ka.a() { // from class: ya.m1
                @Override // Ka.a
                public final Object invoke() {
                    return q1.I();
                }
            };
        }
        Ka.a aVar3 = aVar;
        if ((i4 & 16) != 0) {
            aVar2 = new Ka.a() { // from class: ya.n1
                @Override // Ka.a
                public final Object invoke() {
                    return q1.J();
                }
            };
        }
        G(view, i, i5, i6, aVar3, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J() {
        return G.a;
    }

    public static final void e(View view, int i, int i2, int i3, int i4) {
        C1346t.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1346t.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin + i, marginLayoutParams.topMargin + i2, marginLayoutParams.rightMargin + i3, marginLayoutParams.bottomMargin + i4);
        view.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void f(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        e(view, i, i2, i3, i4);
    }

    private static final void g(View view, AlphaAnimation alphaAnimation, Ka.a<G> aVar) {
        view.setVisibility(0);
        alphaAnimation.setDuration(400L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new a(aVar));
        view.startAnimation(alphaAnimation);
    }

    static /* synthetic */ void h(View view, AlphaAnimation alphaAnimation, Ka.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = new Ka.a() { // from class: ya.p1
                @Override // Ka.a
                public final Object invoke() {
                    return q1.i();
                }
            };
        }
        g(view, alphaAnimation, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i() {
        return G.a;
    }

    public static final void j(View view) {
        C1346t.f(view, "<this>");
        h(view, new AlphaAnimation(0.0f, 1.0f), null, 2, null);
    }

    public static final void k(final View view) {
        C1346t.f(view, "<this>");
        g(view, new AlphaAnimation(1.0f, 0.0f), new Ka.a() { // from class: ya.o1
            @Override // Ka.a
            public final Object invoke() {
                return q1.l(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(View view) {
        view.setVisibility(8);
        return G.a;
    }

    public static final Point m(View view) {
        C1346t.f(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    public static final long n(View view) {
        C1346t.f(view, "<this>");
        return view.getContext().getResources().getInteger(R.integer.config_longAnimTime);
    }

    public static final long o(View view) {
        C1346t.f(view, "<this>");
        return view.getContext().getResources().getInteger(R.integer.config_longAnimTime);
    }

    public static final boolean p(View view, int i) {
        C1346t.f(view, "<this>");
        return i <= view.getRight() && view.getLeft() <= i;
    }

    public static final void q(View view, int i, int i2, int i3, int i4) {
        C1346t.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1346t.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i, i2, i3, i4);
        view.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void r(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        q(view, i, i2, i3, i4);
    }

    public static final void s(View view, float f) {
        C1346t.f(view, "<this>");
        if (f < 0.0f) {
            throw new IllegalArgumentException("not support Negative Number");
        }
        if (f == 0.0f) {
            view.setVisibility(8);
            return;
        }
        Context context = view.getContext();
        C1346t.e(context, "getContext(...)");
        view.getLayoutParams().width = (int) ((J0.a(context).c().intValue() * f) / 100);
    }

    public static final void t(View view, View exit) {
        C1346t.f(view, "<this>");
        C1346t.f(exit, "exit");
        Object parent = view.getParent();
        C1346t.d(parent, "null cannot be cast to non-null type android.view.View");
        float width = ((View) parent).getWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", width, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(exit, "translationX", 0.0f, -width);
        AnimatorSet animatorSet = new AnimatorSet();
        List listN = C1321q.n(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(n(view));
        animatorSet.addListener(new b(view, exit));
        animatorSet.playTogether(listN);
        animatorSet.start();
    }

    public static final void u(View view, View exit) {
        C1346t.f(view, "<this>");
        C1346t.f(exit, "exit");
        Object parent = view.getParent();
        C1346t.d(parent, "null cannot be cast to non-null type android.view.View");
        float width = ((View) parent).getWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -width, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(exit, "translationX", 0.0f, width);
        AnimatorSet animatorSet = new AnimatorSet();
        List listN = C1321q.n(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(n(view));
        animatorSet.addListener(new c(view, exit));
        animatorSet.playTogether(listN);
        animatorSet.start();
    }

    public static final void v(View view, Intent intent) {
        C1346t.f(view, "<this>");
        C1346t.f(intent, "intent");
        view.getContext().startActivity(intent);
    }

    public static final void w(View view, Intent intent, int i) {
        C1346t.f(view, "<this>");
        C1346t.f(intent, "intent");
        androidx.appcompat.app.c context = view.getContext();
        C1346t.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        context.startActivityForResult(intent, i);
    }

    @SuppressLint({"RestrictedApi"})
    public static final void x(View view, Intent intent, int i, androidx.core.app.b options) {
        C1346t.f(view, "<this>");
        C1346t.f(intent, "intent");
        C1346t.f(options, "options");
        androidx.appcompat.app.c context = view.getContext();
        C1346t.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        context.startActivityForResult(intent, i, options.b());
    }

    @SuppressLint({"RestrictedApi"})
    public static final void y(View view, Intent intent, int i, androidx.core.app.b options) {
        C1346t.f(view, "<this>");
        C1346t.f(intent, "intent");
        C1346t.f(options, "options");
        androidx.appcompat.app.c context = view.getContext();
        C1346t.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        context.startActivityForResult(intent, i, options.b());
    }

    public static final void z(View view, Intent intent, androidx.core.app.b options) {
        C1346t.f(view, "<this>");
        C1346t.f(intent, "intent");
        C1346t.f(options, "options");
        view.getContext().startActivity(intent, options.b());
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"ya/q1$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lza/G;", "onAnimationRepeat", "(Landroid/view/animation/Animation;)V", "onAnimationStart", "onAnimationEnd", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements Animation.AnimationListener {
        final /* synthetic */ Ka.a<G> a;

        a(Ka.a<G> aVar) {
            this.a = aVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.a.invoke();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
