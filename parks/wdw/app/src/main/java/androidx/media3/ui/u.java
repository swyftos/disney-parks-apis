package androidx.media3.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class u {
    private boolean B;
    private boolean C;
    private final PlayerControlView a;
    private final View b;
    private final ViewGroup c;
    private final ViewGroup d;
    private final ViewGroup e;
    private final ViewGroup f;
    private final ViewGroup g;
    private final ViewGroup h;
    private final ViewGroup i;
    private final ViewGroup j;
    private final View k;
    private final View l;
    private final AnimatorSet m;
    private final AnimatorSet n;
    private final AnimatorSet o;
    private final AnimatorSet p;
    private final AnimatorSet q;
    private final ValueAnimator r;
    private final ValueAnimator s;
    private final Runnable t = new Runnable() { // from class: androidx.media3.ui.h
        @Override // java.lang.Runnable
        public final void run() {
            this.a.Z();
        }
    };
    private final Runnable u = new Runnable() { // from class: androidx.media3.ui.n
        @Override // java.lang.Runnable
        public final void run() {
            this.a.E();
        }
    };
    private final Runnable v = new Runnable() { // from class: androidx.media3.ui.o
        @Override // java.lang.Runnable
        public final void run() {
            this.a.I();
        }
    };
    private final Runnable w = new Runnable() { // from class: androidx.media3.ui.p
        @Override // java.lang.Runnable
        public final void run() {
            this.a.H();
        }
    };
    private final Runnable x = new Runnable() { // from class: androidx.media3.ui.q
        @Override // java.lang.Runnable
        public final void run() {
            this.a.F();
        }
    };
    private final View.OnLayoutChangeListener y = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.r
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13) {
            this.a.O(view, i2, i3, i4, i5, i10, i11, i12, i13);
        }
    };
    private boolean D = true;
    private int A = 0;
    private final List<View> z = new ArrayList();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (u.this.b != null) {
                u.this.b.setVisibility(4);
            }
            if (u.this.c != null) {
                u.this.c.setVisibility(4);
            }
            if (u.this.d != null) {
                u.this.d.setVisibility(4);
            }
            if (u.this.f != null) {
                u.this.f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(u.this.k instanceof DefaultTimeBar) || u.this.B) {
                return;
            }
            ((DefaultTimeBar) u.this.k).h(250L);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (u.this.b != null) {
                u.this.b.setVisibility(0);
            }
            if (u.this.c != null) {
                u.this.c.setVisibility(0);
            }
            if (u.this.d != null) {
                u.this.d.setVisibility(0);
            }
            if (u.this.f != null) {
                u.this.f.setVisibility(u.this.B ? 0 : 4);
            }
            if (!(u.this.k instanceof DefaultTimeBar) || u.this.B) {
                return;
            }
            ((DefaultTimeBar) u.this.k).q(250L);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ PlayerControlView a;

        c(PlayerControlView playerControlView) {
            this.a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.W(1);
            if (u.this.C) {
                this.a.post(u.this.t);
                u.this.C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            u.this.W(3);
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ PlayerControlView a;

        d(PlayerControlView playerControlView) {
            this.a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.W(2);
            if (u.this.C) {
                this.a.post(u.this.t);
                u.this.C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            u.this.W(3);
        }
    }

    class e extends AnimatorListenerAdapter {
        final /* synthetic */ PlayerControlView a;

        e(PlayerControlView playerControlView) {
            this.a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.W(2);
            if (u.this.C) {
                this.a.post(u.this.t);
                u.this.C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            u.this.W(3);
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.W(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            u.this.W(4);
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.W(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            u.this.W(4);
        }
    }

    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (u.this.g != null) {
                u.this.g.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (u.this.i != null) {
                u.this.i.setVisibility(0);
                u.this.i.setTranslationX(u.this.i.getWidth());
                u.this.i.scrollTo(u.this.i.getWidth(), 0);
            }
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (u.this.i != null) {
                u.this.i.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (u.this.g != null) {
                u.this.g.setVisibility(0);
            }
        }
    }

    public u(PlayerControlView playerControlView) {
        this.a = playerControlView;
        this.c = (ViewGroup) playerControlView.findViewById(t8.q.exo_top_controls);
        this.b = playerControlView.findViewById(t8.q.exo_controls_background);
        this.d = (ViewGroup) playerControlView.findViewById(t8.q.exo_center_controls);
        this.f = (ViewGroup) playerControlView.findViewById(t8.q.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) playerControlView.findViewById(t8.q.exo_bottom_bar);
        this.e = viewGroup;
        this.j = (ViewGroup) playerControlView.findViewById(t8.q.exo_time);
        View viewFindViewById = playerControlView.findViewById(t8.q.exo_progress);
        this.k = viewFindViewById;
        this.g = (ViewGroup) playerControlView.findViewById(t8.q.exo_basic_controls);
        this.h = (ViewGroup) playerControlView.findViewById(t8.q.exo_extra_controls);
        this.i = (ViewGroup) playerControlView.findViewById(t8.q.exo_extra_controls_scroll_view);
        View viewFindViewById2 = playerControlView.findViewById(t8.q.exo_overflow_show);
        this.l = viewFindViewById2;
        View viewFindViewById3 = playerControlView.findViewById(t8.q.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.Q(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.Q(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.d(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.f(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = playerControlView.getResources();
        float dimension = resources.getDimension(t8.n.exo_styled_bottom_bar_height) - resources.getDimension(t8.n.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(t8.n.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(playerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(K(0.0f, dimension, viewFindViewById)).with(K(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(playerControlView));
        animatorSet2.play(K(dimension, dimension2, viewFindViewById)).with(K(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.o = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(playerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(K(0.0f, dimension2, viewFindViewById)).with(K(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.p = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(K(dimension, 0.0f, viewFindViewById)).with(K(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.q = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(K(dimension2, 0.0f, viewFindViewById)).with(K(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.r = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.a(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.s = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.l(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    private static int A(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private static int C(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.o.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        W(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.m.start();
        R(this.v, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.n.start();
    }

    private static ObjectAnimator K(float f2, float f3, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f2, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(View view, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13) {
        boolean zB0 = b0();
        if (this.B != zB0) {
            this.B = zB0;
            view.post(new Runnable() { // from class: androidx.media3.ui.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a0();
                }
            });
        }
        boolean z = i4 - i2 != i12 - i10;
        if (this.B || !z) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        int i2;
        if (this.g == null || this.h == null) {
            return;
        }
        int width = (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        while (true) {
            if (this.h.getChildCount() <= 1) {
                break;
            }
            int childCount = this.h.getChildCount() - 2;
            View childAt = this.h.getChildAt(childCount);
            this.h.removeViewAt(childCount);
            this.g.addView(childAt, 0);
        }
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
        int iC = C(this.j);
        int childCount2 = this.g.getChildCount() - 1;
        for (int i3 = 0; i3 < childCount2; i3++) {
            iC += C(this.g.getChildAt(i3));
        }
        if (iC <= width) {
            ViewGroup viewGroup = this.i;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.s.isStarted()) {
                return;
            }
            this.r.cancel();
            this.s.start();
            return;
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(0);
            iC += C(this.l);
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < childCount2; i4++) {
            View childAt2 = this.g.getChildAt(i4);
            iC -= C(childAt2);
            arrayList.add(childAt2);
            if (iC <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.g.removeViews(0, arrayList.size());
        for (i2 = 0; i2 < arrayList.size(); i2++) {
            this.h.addView((View) arrayList.get(i2), this.h.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(View view) {
        T();
        if (view.getId() == t8.q.exo_overflow_show) {
            this.r.start();
        } else if (view.getId() == t8.q.exo_overflow_hide) {
            this.s.start();
        }
    }

    private void R(Runnable runnable, long j) {
        if (j >= 0) {
            this.a.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(int i2) {
        int i3 = this.A;
        this.A = i2;
        if (i2 == 2) {
            this.a.setVisibility(8);
        } else if (i3 == 2) {
            this.a.setVisibility(0);
        }
        if (i3 != i2) {
            this.a.o0();
        }
    }

    private boolean X(View view) {
        int id = view.getId();
        return id == t8.q.exo_bottom_bar || id == t8.q.exo_media_route_button_placeholder || id == t8.q.exo_prev || id == t8.q.exo_next || id == t8.q.exo_rew || id == t8.q.exo_rew_with_amount || id == t8.q.exo_ffwd || id == t8.q.exo_ffwd_with_amount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        if (!this.D) {
            W(0);
            T();
            return;
        }
        int i2 = this.A;
        if (i2 == 1) {
            this.p.start();
        } else if (i2 == 2) {
            this.q.start();
        } else if (i2 == 3) {
            this.C = true;
        } else if (i2 == 4) {
            return;
        }
        T();
    }

    public static /* synthetic */ void a(u uVar, ValueAnimator valueAnimator) {
        uVar.getClass();
        uVar.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.B ? 0 : 4);
        }
        if (this.k != null) {
            int dimensionPixelSize = this.a.getResources().getDimensionPixelSize(t8.n.exo_styled_progress_margin_bottom);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.B) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.k.setLayoutParams(marginLayoutParams);
            }
            View view = this.k;
            if (view instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                if (this.B) {
                    defaultTimeBar.i(true);
                } else {
                    int i2 = this.A;
                    if (i2 == 1) {
                        defaultTimeBar.i(false);
                    } else if (i2 != 3) {
                        defaultTimeBar.p();
                    }
                }
            }
        }
        for (View view2 : this.z) {
            view2.setVisibility((this.B && X(view2)) ? 4 : 0);
        }
    }

    private boolean b0() {
        int width = (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        int height = (this.a.getHeight() - this.a.getPaddingBottom()) - this.a.getPaddingTop();
        int iC = C(this.d);
        ViewGroup viewGroup = this.d;
        int paddingLeft = iC - (viewGroup != null ? viewGroup.getPaddingLeft() + this.d.getPaddingRight() : 0);
        int iA = A(this.d);
        ViewGroup viewGroup2 = this.d;
        return width <= Math.max(paddingLeft, C(this.j) + C(this.l)) || height <= (iA - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.d.getPaddingBottom() : 0)) + (A(this.e) * 2);
    }

    public static /* synthetic */ void d(u uVar, ValueAnimator valueAnimator) {
        uVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = uVar.b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = uVar.c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = uVar.d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = uVar.f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void f(u uVar, ValueAnimator valueAnimator) {
        uVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = uVar.b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = uVar.c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = uVar.d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = uVar.f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void l(u uVar, ValueAnimator valueAnimator) {
        uVar.getClass();
        uVar.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void z(float f2) {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            this.i.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f2)));
        }
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f2);
        }
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f2);
        }
    }

    public boolean B(View view) {
        return view != null && this.z.contains(view);
    }

    public void D() {
        int i2 = this.A;
        if (i2 == 3 || i2 == 2) {
            return;
        }
        S();
        if (!this.D) {
            F();
        } else if (this.A == 1) {
            I();
        } else {
            E();
        }
    }

    public void G() {
        int i2 = this.A;
        if (i2 == 3 || i2 == 2) {
            return;
        }
        S();
        F();
    }

    public boolean J() {
        return this.A == 0 && this.a.n0();
    }

    public void L() {
        this.a.addOnLayoutChangeListener(this.y);
    }

    public void M() {
        this.a.removeOnLayoutChangeListener(this.y);
    }

    public void N(boolean z, int i2, int i3, int i4, int i5) {
        View view = this.b;
        if (view != null) {
            view.layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    public void S() {
        this.a.removeCallbacks(this.x);
        this.a.removeCallbacks(this.u);
        this.a.removeCallbacks(this.w);
        this.a.removeCallbacks(this.v);
    }

    public void T() {
        if (this.A == 3) {
            return;
        }
        S();
        int showTimeoutMs = this.a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.D) {
                R(this.x, showTimeoutMs);
            } else if (this.A == 1) {
                R(this.v, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME);
            } else {
                R(this.w, showTimeoutMs);
            }
        }
    }

    public void U(boolean z) {
        this.D = z;
    }

    public void V(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setVisibility(8);
            this.z.remove(view);
            return;
        }
        if (this.B && X(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.z.add(view);
    }

    public void Y() {
        if (!this.a.n0()) {
            this.a.setVisibility(0);
            this.a.w0();
            this.a.t0();
        }
        Z();
    }
}
