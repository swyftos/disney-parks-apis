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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f11817A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f11818B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0909d f11820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f11821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewGroup f11822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f11823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f11824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f11825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f11826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f11827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewGroup f11828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f11829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f11830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AnimatorSet f11831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f11832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f11833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f11834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f11835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ValueAnimator f11836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f11837r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f11838s = new Runnable() { // from class: androidx.media3.ui.j
        @Override // java.lang.Runnable
        public final void run() {
            this.f11804a.Y();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f11839t = new Runnable() { // from class: androidx.media3.ui.p
        @Override // java.lang.Runnable
        public final void run() {
            this.f11810a.D();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f11840u = new Runnable() { // from class: androidx.media3.ui.q
        @Override // java.lang.Runnable
        public final void run() {
            this.f11811a.H();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f11841v = new Runnable() { // from class: androidx.media3.ui.r
        @Override // java.lang.Runnable
        public final void run() {
            this.f11812a.G();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f11842w = new Runnable() { // from class: androidx.media3.ui.s
        @Override // java.lang.Runnable
        public final void run() {
            this.f11813a.E();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View.OnLayoutChangeListener f11843x = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.t
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            this.f11814a.N(view, i5, i6, i7, i8, i9, i10, i11, i12);
        }
    };

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f11819C = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11845z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List<View> f11844y = new ArrayList();

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f11821b != null) {
                w.this.f11821b.setVisibility(4);
            }
            if (w.this.f11822c != null) {
                w.this.f11822c.setVisibility(4);
            }
            if (w.this.f11824e != null) {
                w.this.f11824e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(w.this.f11829j instanceof C0907b) || w.this.f11817A) {
                return;
            }
            ((C0907b) w.this.f11829j).h(250L);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f11821b != null) {
                w.this.f11821b.setVisibility(0);
            }
            if (w.this.f11822c != null) {
                w.this.f11822c.setVisibility(0);
            }
            if (w.this.f11824e != null) {
                w.this.f11824e.setVisibility(w.this.f11817A ? 0 : 4);
            }
            if (!(w.this.f11829j instanceof C0907b) || w.this.f11817A) {
                return;
            }
            ((C0907b) w.this.f11829j).s(250L);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0909d f11848a;

        c(C0909d c0909d) {
            this.f11848a = c0909d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(1);
            if (w.this.f11818B) {
                this.f11848a.post(w.this.f11838s);
                w.this.f11818B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(3);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0909d f11850a;

        d(C0909d c0909d) {
            this.f11850a = c0909d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(2);
            if (w.this.f11818B) {
                this.f11850a.post(w.this.f11838s);
                w.this.f11818B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(3);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0909d f11852a;

        e(C0909d c0909d) {
            this.f11852a = c0909d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(2);
            if (w.this.f11818B) {
                this.f11852a.post(w.this.f11838s);
                w.this.f11818B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(3);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(4);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(4);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f11825f != null) {
                w.this.f11825f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f11827h != null) {
                w.this.f11827h.setVisibility(0);
                w.this.f11827h.setTranslationX(w.this.f11827h.getWidth());
                w.this.f11827h.scrollTo(w.this.f11827h.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f11827h != null) {
                w.this.f11827h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f11825f != null) {
                w.this.f11825f.setVisibility(0);
            }
        }
    }

    public w(C0909d c0909d) {
        this.f11820a = c0909d;
        this.f11821b = c0909d.findViewById(R$id.exo_controls_background);
        this.f11822c = (ViewGroup) c0909d.findViewById(R$id.exo_center_controls);
        this.f11824e = (ViewGroup) c0909d.findViewById(R$id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) c0909d.findViewById(R$id.exo_bottom_bar);
        this.f11823d = viewGroup;
        this.f11828i = (ViewGroup) c0909d.findViewById(R$id.exo_time);
        View viewFindViewById = c0909d.findViewById(R$id.exo_progress);
        this.f11829j = viewFindViewById;
        this.f11825f = (ViewGroup) c0909d.findViewById(R$id.exo_basic_controls);
        this.f11826g = (ViewGroup) c0909d.findViewById(R$id.exo_extra_controls);
        this.f11827h = (ViewGroup) c0909d.findViewById(R$id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = c0909d.findViewById(R$id.exo_overflow_show);
        this.f11830k = viewFindViewById2;
        View viewFindViewById3 = c0909d.findViewById(R$id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f11815a.P(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f11815a.P(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.d(this.f11816a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.f(this.f11805a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = c0909d.getResources();
        float dimension = resources.getDimension(R$dimen.exo_styled_bottom_bar_height) - resources.getDimension(R$dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R$dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f11831l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(c0909d));
        animatorSet.play(valueAnimatorOfFloat).with(J(0.0f, dimension, viewFindViewById)).with(J(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f11832m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(c0909d));
        animatorSet2.play(J(dimension, dimension2, viewFindViewById)).with(J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f11833n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(c0909d));
        animatorSet3.play(valueAnimatorOfFloat).with(J(0.0f, dimension2, viewFindViewById)).with(J(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f11834o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(J(dimension, 0.0f, viewFindViewById)).with(J(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f11835p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(J(dimension2, 0.0f, viewFindViewById)).with(J(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f11836q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.a(this.f11808a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f11837r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.l(this.f11809a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    private static int B(View view) {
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
    public void D() {
        this.f11833n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        V(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f11831l.start();
        Q(this.f11840u, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.f11832m.start();
    }

    private static ObjectAnimator J(float f5, float f6, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f5, f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        boolean zA0 = a0();
        if (this.f11817A != zA0) {
            this.f11817A = zA0;
            view.post(new Runnable() { // from class: androidx.media3.ui.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f11806a.Z();
                }
            });
        }
        boolean z4 = i7 - i5 != i11 - i9;
        if (this.f11817A || !z4) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f11807a.O();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        int i5;
        if (this.f11825f == null || this.f11826g == null) {
            return;
        }
        int width = (this.f11820a.getWidth() - this.f11820a.getPaddingLeft()) - this.f11820a.getPaddingRight();
        while (true) {
            if (this.f11826g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f11826g.getChildCount() - 2;
            View childAt = this.f11826g.getChildAt(childCount);
            this.f11826g.removeViewAt(childCount);
            this.f11825f.addView(childAt, 0);
        }
        View view = this.f11830k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iB = B(this.f11828i);
        int childCount2 = this.f11825f.getChildCount() - 1;
        for (int i6 = 0; i6 < childCount2; i6++) {
            iB += B(this.f11825f.getChildAt(i6));
        }
        if (iB <= width) {
            ViewGroup viewGroup = this.f11827h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f11837r.isStarted()) {
                return;
            }
            this.f11836q.cancel();
            this.f11837r.start();
            return;
        }
        View view2 = this.f11830k;
        if (view2 != null) {
            view2.setVisibility(0);
            iB += B(this.f11830k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < childCount2; i7++) {
            View childAt2 = this.f11825f.getChildAt(i7);
            iB -= B(childAt2);
            arrayList.add(childAt2);
            if (iB <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f11825f.removeViews(0, arrayList.size());
        for (i5 = 0; i5 < arrayList.size(); i5++) {
            this.f11826g.addView((View) arrayList.get(i5), this.f11826g.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(View view) {
        S();
        if (view.getId() == R$id.exo_overflow_show) {
            this.f11836q.start();
        } else if (view.getId() == R$id.exo_overflow_hide) {
            this.f11837r.start();
        }
    }

    private void Q(Runnable runnable, long j5) {
        if (j5 >= 0) {
            this.f11820a.postDelayed(runnable, j5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(int i5) {
        int i6 = this.f11845z;
        this.f11845z = i5;
        if (i5 == 2) {
            this.f11820a.setVisibility(8);
        } else if (i6 == 2) {
            this.f11820a.setVisibility(0);
        }
        if (i6 != i5) {
            this.f11820a.f0();
        }
    }

    private boolean W(View view) {
        int id = view.getId();
        return id == R$id.exo_bottom_bar || id == R$id.exo_prev || id == R$id.exo_next || id == R$id.exo_rew || id == R$id.exo_rew_with_amount || id == R$id.exo_ffwd || id == R$id.exo_ffwd_with_amount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (!this.f11819C) {
            V(0);
            S();
            return;
        }
        int i5 = this.f11845z;
        if (i5 == 1) {
            this.f11834o.start();
        } else if (i5 == 2) {
            this.f11835p.start();
        } else if (i5 == 3) {
            this.f11818B = true;
        } else if (i5 == 4) {
            return;
        }
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        ViewGroup viewGroup = this.f11824e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f11817A ? 0 : 4);
        }
        if (this.f11829j != null) {
            int dimensionPixelSize = this.f11820a.getResources().getDimensionPixelSize(R$dimen.exo_styled_progress_margin_bottom);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11829j.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.f11817A) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f11829j.setLayoutParams(marginLayoutParams);
            }
            View view = this.f11829j;
            if (view instanceof C0907b) {
                C0907b c0907b = (C0907b) view;
                if (this.f11817A) {
                    c0907b.i(true);
                } else {
                    int i5 = this.f11845z;
                    if (i5 == 1) {
                        c0907b.i(false);
                    } else if (i5 != 3) {
                        c0907b.r();
                    }
                }
            }
        }
        for (View view2 : this.f11844y) {
            view2.setVisibility((this.f11817A && W(view2)) ? 4 : 0);
        }
    }

    public static /* synthetic */ void a(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private boolean a0() {
        int width = (this.f11820a.getWidth() - this.f11820a.getPaddingLeft()) - this.f11820a.getPaddingRight();
        int height = (this.f11820a.getHeight() - this.f11820a.getPaddingBottom()) - this.f11820a.getPaddingTop();
        int iB = B(this.f11822c);
        ViewGroup viewGroup = this.f11822c;
        int paddingLeft = iB - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f11822c.getPaddingRight() : 0);
        int iZ = z(this.f11822c);
        ViewGroup viewGroup2 = this.f11822c;
        return width <= Math.max(paddingLeft, B(this.f11828i) + B(this.f11830k)) || height <= (iZ - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f11822c.getPaddingBottom() : 0)) + (z(this.f11823d) * 2);
    }

    public static /* synthetic */ void d(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = wVar.f11821b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = wVar.f11822c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = wVar.f11824e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void f(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = wVar.f11821b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = wVar.f11822c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = wVar.f11824e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void l(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void y(float f5) {
        ViewGroup viewGroup = this.f11827h;
        if (viewGroup != null) {
            this.f11827h.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f5)));
        }
        ViewGroup viewGroup2 = this.f11828i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f5);
        }
        ViewGroup viewGroup3 = this.f11825f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f5);
        }
    }

    private static int z(View view) {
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

    public boolean A(View view) {
        return view != null && this.f11844y.contains(view);
    }

    public void C() {
        int i5 = this.f11845z;
        if (i5 == 3 || i5 == 2) {
            return;
        }
        R();
        if (!this.f11819C) {
            E();
        } else if (this.f11845z == 1) {
            H();
        } else {
            D();
        }
    }

    public void F() {
        int i5 = this.f11845z;
        if (i5 == 3 || i5 == 2) {
            return;
        }
        R();
        E();
    }

    public boolean I() {
        return this.f11845z == 0 && this.f11820a.e0();
    }

    public void K() {
        this.f11820a.addOnLayoutChangeListener(this.f11843x);
    }

    public void L() {
        this.f11820a.removeOnLayoutChangeListener(this.f11843x);
    }

    public void M(boolean z4, int i5, int i6, int i7, int i8) {
        View view = this.f11821b;
        if (view != null) {
            view.layout(0, 0, i7 - i5, i8 - i6);
        }
    }

    public void R() {
        this.f11820a.removeCallbacks(this.f11842w);
        this.f11820a.removeCallbacks(this.f11839t);
        this.f11820a.removeCallbacks(this.f11841v);
        this.f11820a.removeCallbacks(this.f11840u);
    }

    public void S() {
        if (this.f11845z == 3) {
            return;
        }
        R();
        int showTimeoutMs = this.f11820a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f11819C) {
                Q(this.f11842w, showTimeoutMs);
            } else if (this.f11845z == 1) {
                Q(this.f11840u, 2000L);
            } else {
                Q(this.f11841v, showTimeoutMs);
            }
        }
    }

    public void T(boolean z4) {
        this.f11819C = z4;
    }

    public void U(View view, boolean z4) {
        if (view == null) {
            return;
        }
        if (!z4) {
            view.setVisibility(8);
            this.f11844y.remove(view);
            return;
        }
        if (this.f11817A && W(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f11844y.add(view);
    }

    public void X() {
        if (!this.f11820a.e0()) {
            this.f11820a.setVisibility(0);
            this.f11820a.o0();
            this.f11820a.k0();
        }
        Y();
    }
}
