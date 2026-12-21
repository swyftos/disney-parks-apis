package p311xa;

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
import jp.tokyodisneyresort.portalapp.utils.L0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p159m0.Q;
import p337za.G;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\r\u001a\u0019\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0013\u001aO\u0010\u001b\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010\"\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010!\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010&\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010(\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b(\u0010)\u001a\u0011\u0010*\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b*\u0010)\u001a+\u0010-\u001a\u00020\u0003*\u00020\u00002\u0006\u0010,\u001a\u00020+2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0019\u00100\u001a\u00020/*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b0\u00101\u001a9\u00106\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u00102\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u00062\b\b\u0002\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u00107\u001a9\u00108\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u00102\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u00062\b\b\u0002\u00105\u001a\u00020\u0006¢\u0006\u0004\b8\u00107\u001a\u0019\u0010:\u001a\u00020\u0003*\u00020\u00002\u0006\u00109\u001a\u00020\u001d¢\u0006\u0004\b:\u0010;\u001a#\u0010=\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010<\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>\u001a#\u0010?\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010<\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b?\u0010>\"\u0015\u0010B\u001a\u00020$*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0015\u0010D\u001a\u00020$*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bC\u0010A\"\u0015\u0010H\u001a\u00020E*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Landroid/view/View;", "Landroid/content/Intent;", "intent", "Lza/G;", "v", "(Landroid/view/View;Landroid/content/Intent;)V", "", "requestCode", "w", "(Landroid/view/View;Landroid/content/Intent;I)V", "Landroidx/core/app/b;", "options", "x", "(Landroid/view/View;Landroid/content/Intent;ILandroidx/core/app/b;)V", "z", "(Landroid/view/View;Landroid/content/Intent;Landroidx/core/app/b;)V", "y", "exit", "t", "(Landroid/view/View;Landroid/view/View;)V", "u", "animRes", "startVisibility", "endVisibility", "Lkotlin/Function0;", "onAnimationStart", "onAnimationEnd", "G", "(Landroid/view/View;IIILKa/a;LKa/a;)V", "", "fromX", "toX", "fromY", "toY", "E", "(Landroid/view/View;FFFF)V", "", "duration", "A", "(Landroid/view/View;J)V", "k", "(Landroid/view/View;)V", "j", "Landroid/view/animation/AlphaAnimation;", "animation", "g", "(Landroid/view/View;Landroid/view/animation/AlphaAnimation;LKa/a;)V", "", "p", "(Landroid/view/View;I)Z", "left", "top", "right", "bottom", "q", "(Landroid/view/View;IIII)V", "e", "widthPercent", "s", "(Landroid/view/View;F)V", "delay", "D", "(Landroid/view/View;II)V", "C", "n", "(Landroid/view/View;)J", "TRANSITION_TIME", "o", "WAIT_TIME", "Landroid/graphics/Point;", "m", "(Landroid/view/View;)Landroid/graphics/Point;", "pointOnScreen", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s1 {

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"xa/s1$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f60661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f60662b;

        b(View view, View view2) {
            this.f60661a = view;
            this.f60662b = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            this.f60662b.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            this.f60661a.setVisibility(0);
            this.f60662b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"xa/s1$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f60663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f60664b;

        c(View view, View view2) {
            this.f60663a = view;
            this.f60664b = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            this.f60664b.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            this.f60663a.setVisibility(0);
            this.f60664b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"xa/s1$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f60665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f60666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ka.a<G> f60667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f60668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ka.a<G> f60669e;

        d(View view, int i10, Ka.a<G> aVar, int i11, Ka.a<G> aVar2) {
            this.f60665a = view;
            this.f60666b = i10;
            this.f60667c = aVar;
            this.f60668d = i11;
            this.f60669e = aVar2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C4448t.f(animation, "animation");
            super.onAnimationEnd(animation);
            this.f60665a.setVisibility(this.f60668d);
            this.f60669e.invoke();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C4448t.f(animation, "animation");
            super.onAnimationStart(animation);
            this.f60665a.setVisibility(this.f60666b);
            this.f60667c.invoke();
        }
    }

    public static final void A(View view, long j10) {
        C4448t.f(view, "<this>");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(j10);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        view.startAnimation(alphaAnimation);
    }

    public static /* synthetic */ void B(View view, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 1200;
        }
        A(view, j10);
    }

    public static final void C(View view, int i10, int i11) {
        C4448t.f(view, "<this>");
        view.setAlpha(0.0f);
        Q.e(view).b(1.0f).g(i11).k(i10).m();
    }

    public static final void D(View view, int i10, int i11) {
        C4448t.f(view, "<this>");
        view.setAlpha(1.0f);
        Q.e(view).b(0.0f).g(i11).k(i10).m();
    }

    public static final void E(View view, float f10, float f11, float f12, float f13) {
        C4448t.f(view, "<this>");
        ScaleAnimation scaleAnimation = new ScaleAnimation(f10, f11, f12, f13, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(600L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        view.startAnimation(scaleAnimation);
    }

    public static /* synthetic */ void F(View view, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        E(view, f10, f11, f12, f13);
    }

    public static final void G(View view, int i10, int i11, int i12, Ka.a<G> onAnimationStart, Ka.a<G> onAnimationEnd) {
        C4448t.f(view, "<this>");
        C4448t.f(onAnimationStart, "onAnimationStart");
        C4448t.f(onAnimationEnd, "onAnimationEnd");
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), i10);
        animatorLoadAnimator.addListener(new d(view, i11, onAnimationStart, i12, onAnimationEnd));
        view.clearAnimation();
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.start();
    }

    public static /* synthetic */ void H(View view, int i10, int i11, int i12, Ka.a aVar, Ka.a aVar2, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = view.getVisibility();
        }
        int i14 = i11;
        int i15 = (i13 & 4) != 0 ? i14 : i12;
        if ((i13 & 8) != 0) {
            aVar = new Ka.a() { // from class: xa.o1
                @Override // Ka.a
                public final Object invoke() {
                    return s1.I();
                }
            };
        }
        Ka.a aVar3 = aVar;
        if ((i13 & 16) != 0) {
            aVar2 = new Ka.a() { // from class: xa.p1
                @Override // Ka.a
                public final Object invoke() {
                    return s1.J();
                }
            };
        }
        G(view, i10, i14, i15, aVar3, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J() {
        return G.f62060a;
    }

    public static final void e(View view, int i10, int i11, int i12, int i13) {
        C4448t.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin + i10, marginLayoutParams.topMargin + i11, marginLayoutParams.rightMargin + i12, marginLayoutParams.bottomMargin + i13);
        view.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void f(View view, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        e(view, i10, i11, i12, i13);
    }

    private static final void g(View view, AlphaAnimation alphaAnimation, Ka.a<G> aVar) {
        view.setVisibility(0);
        alphaAnimation.setDuration(400L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new a(aVar));
        view.startAnimation(alphaAnimation);
    }

    static /* synthetic */ void h(View view, AlphaAnimation alphaAnimation, Ka.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = new Ka.a() { // from class: xa.r1
                @Override // Ka.a
                public final Object invoke() {
                    return s1.i();
                }
            };
        }
        g(view, alphaAnimation, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i() {
        return G.f62060a;
    }

    public static final void j(View view) {
        C4448t.f(view, "<this>");
        h(view, new AlphaAnimation(0.0f, 1.0f), null, 2, null);
    }

    public static final void k(final View view) {
        C4448t.f(view, "<this>");
        g(view, new AlphaAnimation(1.0f, 0.0f), new Ka.a() { // from class: xa.q1
            @Override // Ka.a
            public final Object invoke() {
                return s1.l(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(View view) {
        view.setVisibility(8);
        return G.f62060a;
    }

    public static final Point m(View view) {
        C4448t.f(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    public static final long n(View view) {
        C4448t.f(view, "<this>");
        return view.getContext().getResources().getInteger(R.integer.config_longAnimTime);
    }

    public static final long o(View view) {
        C4448t.f(view, "<this>");
        return view.getContext().getResources().getInteger(R.integer.config_longAnimTime);
    }

    public static final boolean p(View view, int i10) {
        C4448t.f(view, "<this>");
        return i10 <= view.getRight() && view.getLeft() <= i10;
    }

    public static final void q(View view, int i10, int i11, int i12, int i13) {
        C4448t.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i10, i11, i12, i13);
        view.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void r(View view, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        q(view, i10, i11, i12, i13);
    }

    public static final void s(View view, float f10) {
        C4448t.f(view, "<this>");
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("not support Negative Number");
        }
        if (f10 == 0.0f) {
            view.setVisibility(8);
            return;
        }
        Context context = view.getContext();
        C4448t.e(context, "getContext(...)");
        view.getLayoutParams().width = (int) ((L0.a(context).c().intValue() * f10) / 100);
    }

    public static final void t(View view, View exit) {
        C4448t.f(view, "<this>");
        C4448t.f(exit, "exit");
        Object parent = view.getParent();
        C4448t.d(parent, "null cannot be cast to non-null type android.view.View");
        float width = ((View) parent).getWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", width, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(exit, "translationX", 0.0f, -width);
        AnimatorSet animatorSet = new AnimatorSet();
        List listN = C4423q.n(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(n(view));
        animatorSet.addListener(new b(view, exit));
        animatorSet.playTogether(listN);
        animatorSet.start();
    }

    public static final void u(View view, View exit) {
        C4448t.f(view, "<this>");
        C4448t.f(exit, "exit");
        Object parent = view.getParent();
        C4448t.d(parent, "null cannot be cast to non-null type android.view.View");
        float width = ((View) parent).getWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -width, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(exit, "translationX", 0.0f, width);
        AnimatorSet animatorSet = new AnimatorSet();
        List listN = C4423q.n(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(n(view));
        animatorSet.addListener(new c(view, exit));
        animatorSet.playTogether(listN);
        animatorSet.start();
    }

    public static final void v(View view, Intent intent) {
        C4448t.f(view, "<this>");
        C4448t.f(intent, "intent");
        view.getContext().startActivity(intent);
    }

    public static final void w(View view, Intent intent, int i10) {
        C4448t.f(view, "<this>");
        C4448t.f(intent, "intent");
        Context context = view.getContext();
        C4448t.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((androidx.appcompat.app.c) context).startActivityForResult(intent, i10);
    }

    @SuppressLint({"RestrictedApi"})
    public static final void x(View view, Intent intent, int i10, androidx.core.app.b options) {
        C4448t.f(view, "<this>");
        C4448t.f(intent, "intent");
        C4448t.f(options, "options");
        Context context = view.getContext();
        C4448t.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((androidx.appcompat.app.c) context).startActivityForResult(intent, i10, options.b());
    }

    @SuppressLint({"RestrictedApi"})
    public static final void y(View view, Intent intent, int i10, androidx.core.app.b options) {
        C4448t.f(view, "<this>");
        C4448t.f(intent, "intent");
        C4448t.f(options, "options");
        Context context = view.getContext();
        C4448t.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((androidx.appcompat.app.c) context).startActivityForResult(intent, i10, options.b());
    }

    public static final void z(View view, Intent intent, androidx.core.app.b options) {
        C4448t.f(view, "<this>");
        C4448t.f(intent, "intent");
        C4448t.f(options, "options");
        view.getContext().startActivity(intent, options.b());
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"xa/s1$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lza/G;", "onAnimationRepeat", "(Landroid/view/animation/Animation;)V", "onAnimationStart", "onAnimationEnd", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ka.a<G> f60660a;

        a(Ka.a<G> aVar) {
            this.f60660a = aVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f60660a.invoke();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
