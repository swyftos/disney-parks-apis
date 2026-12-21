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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f21169A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f21170B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2382d f21172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f21173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewGroup f21174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f21175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f21176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f21177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f21178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f21179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewGroup f21180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f21181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f21182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AnimatorSet f21183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f21184m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f21185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f21186o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f21187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ValueAnimator f21188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f21189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f21190s = new Runnable() { // from class: androidx.media3.ui.j
        @Override // java.lang.Runnable
        public final void run() {
            this.f21156a.Y();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f21191t = new Runnable() { // from class: androidx.media3.ui.p
        @Override // java.lang.Runnable
        public final void run() {
            this.f21162a.D();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f21192u = new Runnable() { // from class: androidx.media3.ui.q
        @Override // java.lang.Runnable
        public final void run() {
            this.f21163a.H();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f21193v = new Runnable() { // from class: androidx.media3.ui.r
        @Override // java.lang.Runnable
        public final void run() {
            this.f21164a.G();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f21194w = new Runnable() { // from class: androidx.media3.ui.s
        @Override // java.lang.Runnable
        public final void run() {
            this.f21165a.E();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View.OnLayoutChangeListener f21195x = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.t
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f21166a.N(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f21171C = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f21197z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List<View> f21196y = new ArrayList();

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f21173b != null) {
                w.this.f21173b.setVisibility(4);
            }
            if (w.this.f21174c != null) {
                w.this.f21174c.setVisibility(4);
            }
            if (w.this.f21176e != null) {
                w.this.f21176e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(w.this.f21181j instanceof C2380b) || w.this.f21169A) {
                return;
            }
            ((C2380b) w.this.f21181j).h(250L);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f21173b != null) {
                w.this.f21173b.setVisibility(0);
            }
            if (w.this.f21174c != null) {
                w.this.f21174c.setVisibility(0);
            }
            if (w.this.f21176e != null) {
                w.this.f21176e.setVisibility(w.this.f21169A ? 0 : 4);
            }
            if (!(w.this.f21181j instanceof C2380b) || w.this.f21169A) {
                return;
            }
            ((C2380b) w.this.f21181j).s(250L);
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2382d f21200a;

        c(C2382d c2382d) {
            this.f21200a = c2382d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(1);
            if (w.this.f21170B) {
                this.f21200a.post(w.this.f21190s);
                w.this.f21170B = false;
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
        final /* synthetic */ C2382d f21202a;

        d(C2382d c2382d) {
            this.f21202a = c2382d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(2);
            if (w.this.f21170B) {
                this.f21202a.post(w.this.f21190s);
                w.this.f21170B = false;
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
        final /* synthetic */ C2382d f21204a;

        e(C2382d c2382d) {
            this.f21204a = c2382d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(2);
            if (w.this.f21170B) {
                this.f21204a.post(w.this.f21190s);
                w.this.f21170B = false;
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
            if (w.this.f21177f != null) {
                w.this.f21177f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f21179h != null) {
                w.this.f21179h.setVisibility(0);
                w.this.f21179h.setTranslationX(w.this.f21179h.getWidth());
                w.this.f21179h.scrollTo(w.this.f21179h.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: PlayerControlViewLayoutManager.java */
    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f21179h != null) {
                w.this.f21179h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f21177f != null) {
                w.this.f21177f.setVisibility(0);
            }
        }
    }

    public w(C2382d c2382d) {
        this.f21172a = c2382d;
        this.f21173b = c2382d.findViewById(R$id.exo_controls_background);
        this.f21174c = (ViewGroup) c2382d.findViewById(R$id.exo_center_controls);
        this.f21176e = (ViewGroup) c2382d.findViewById(R$id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) c2382d.findViewById(R$id.exo_bottom_bar);
        this.f21175d = viewGroup;
        this.f21180i = (ViewGroup) c2382d.findViewById(R$id.exo_time);
        View viewFindViewById = c2382d.findViewById(R$id.exo_progress);
        this.f21181j = viewFindViewById;
        this.f21177f = (ViewGroup) c2382d.findViewById(R$id.exo_basic_controls);
        this.f21178g = (ViewGroup) c2382d.findViewById(R$id.exo_extra_controls);
        this.f21179h = (ViewGroup) c2382d.findViewById(R$id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = c2382d.findViewById(R$id.exo_overflow_show);
        this.f21182k = viewFindViewById2;
        View viewFindViewById3 = c2382d.findViewById(R$id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f21167a.P(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f21167a.P(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.d(this.f21168a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.f(this.f21157a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = c2382d.getResources();
        float dimension = resources.getDimension(R$dimen.exo_styled_bottom_bar_height) - resources.getDimension(R$dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R$dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f21183l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(c2382d));
        animatorSet.play(valueAnimatorOfFloat).with(J(0.0f, dimension, viewFindViewById)).with(J(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f21184m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(c2382d));
        animatorSet2.play(J(dimension, dimension2, viewFindViewById)).with(J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f21185n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(c2382d));
        animatorSet3.play(valueAnimatorOfFloat).with(J(0.0f, dimension2, viewFindViewById)).with(J(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f21186o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(J(dimension, 0.0f, viewFindViewById)).with(J(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f21187p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(J(dimension2, 0.0f, viewFindViewById)).with(J(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f21188q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.a(this.f21160a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f21189r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.l(this.f21161a, valueAnimator);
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
        this.f21185n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        V(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f21183l.start();
        Q(this.f21192u, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.f21184m.start();
    }

    private static ObjectAnimator J(float f10, float f11, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean zA0 = a0();
        if (this.f21169A != zA0) {
            this.f21169A = zA0;
            view.post(new Runnable() { // from class: androidx.media3.ui.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21158a.Z();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.f21169A || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f21159a.O();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        int i10;
        if (this.f21177f == null || this.f21178g == null) {
            return;
        }
        int width = (this.f21172a.getWidth() - this.f21172a.getPaddingLeft()) - this.f21172a.getPaddingRight();
        while (true) {
            if (this.f21178g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f21178g.getChildCount() - 2;
            View childAt = this.f21178g.getChildAt(childCount);
            this.f21178g.removeViewAt(childCount);
            this.f21177f.addView(childAt, 0);
        }
        View view = this.f21182k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iB = B(this.f21180i);
        int childCount2 = this.f21177f.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iB += B(this.f21177f.getChildAt(i11));
        }
        if (iB <= width) {
            ViewGroup viewGroup = this.f21179h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f21189r.isStarted()) {
                return;
            }
            this.f21188q.cancel();
            this.f21189r.start();
            return;
        }
        View view2 = this.f21182k;
        if (view2 != null) {
            view2.setVisibility(0);
            iB += B(this.f21182k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.f21177f.getChildAt(i12);
            iB -= B(childAt2);
            arrayList.add(childAt2);
            if (iB <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f21177f.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.f21178g.addView((View) arrayList.get(i10), this.f21178g.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(View view) {
        S();
        if (view.getId() == R$id.exo_overflow_show) {
            this.f21188q.start();
        } else if (view.getId() == R$id.exo_overflow_hide) {
            this.f21189r.start();
        }
    }

    private void Q(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.f21172a.postDelayed(runnable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(int i10) {
        int i11 = this.f21197z;
        this.f21197z = i10;
        if (i10 == 2) {
            this.f21172a.setVisibility(8);
        } else if (i11 == 2) {
            this.f21172a.setVisibility(0);
        }
        if (i11 != i10) {
            this.f21172a.f0();
        }
    }

    private boolean W(View view) {
        int id = view.getId();
        return id == R$id.exo_bottom_bar || id == R$id.exo_prev || id == R$id.exo_next || id == R$id.exo_rew || id == R$id.exo_rew_with_amount || id == R$id.exo_ffwd || id == R$id.exo_ffwd_with_amount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (!this.f21171C) {
            V(0);
            S();
            return;
        }
        int i10 = this.f21197z;
        if (i10 == 1) {
            this.f21186o.start();
        } else if (i10 == 2) {
            this.f21187p.start();
        } else if (i10 == 3) {
            this.f21170B = true;
        } else if (i10 == 4) {
            return;
        }
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        ViewGroup viewGroup = this.f21176e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f21169A ? 0 : 4);
        }
        if (this.f21181j != null) {
            int dimensionPixelSize = this.f21172a.getResources().getDimensionPixelSize(R$dimen.exo_styled_progress_margin_bottom);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f21181j.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.f21169A) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f21181j.setLayoutParams(marginLayoutParams);
            }
            View view = this.f21181j;
            if (view instanceof C2380b) {
                C2380b c2380b = (C2380b) view;
                if (this.f21169A) {
                    c2380b.i(true);
                } else {
                    int i10 = this.f21197z;
                    if (i10 == 1) {
                        c2380b.i(false);
                    } else if (i10 != 3) {
                        c2380b.r();
                    }
                }
            }
        }
        for (View view2 : this.f21196y) {
            view2.setVisibility((this.f21169A && W(view2)) ? 4 : 0);
        }
    }

    public static /* synthetic */ void a(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private boolean a0() {
        int width = (this.f21172a.getWidth() - this.f21172a.getPaddingLeft()) - this.f21172a.getPaddingRight();
        int height = (this.f21172a.getHeight() - this.f21172a.getPaddingBottom()) - this.f21172a.getPaddingTop();
        int iB = B(this.f21174c);
        ViewGroup viewGroup = this.f21174c;
        int paddingLeft = iB - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f21174c.getPaddingRight() : 0);
        int iZ = z(this.f21174c);
        ViewGroup viewGroup2 = this.f21174c;
        return width <= Math.max(paddingLeft, B(this.f21180i) + B(this.f21182k)) || height <= (iZ - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f21174c.getPaddingBottom() : 0)) + (z(this.f21175d) * 2);
    }

    public static /* synthetic */ void d(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = wVar.f21173b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = wVar.f21174c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = wVar.f21176e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void f(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = wVar.f21173b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = wVar.f21174c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = wVar.f21176e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void l(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void y(float f10) {
        ViewGroup viewGroup = this.f21179h;
        if (viewGroup != null) {
            this.f21179h.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f10)));
        }
        ViewGroup viewGroup2 = this.f21180i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup3 = this.f21177f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f10);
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
        return view != null && this.f21196y.contains(view);
    }

    public void C() {
        int i10 = this.f21197z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        R();
        if (!this.f21171C) {
            E();
        } else if (this.f21197z == 1) {
            H();
        } else {
            D();
        }
    }

    public void F() {
        int i10 = this.f21197z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        R();
        E();
    }

    public boolean I() {
        return this.f21197z == 0 && this.f21172a.e0();
    }

    public void K() {
        this.f21172a.addOnLayoutChangeListener(this.f21195x);
    }

    public void L() {
        this.f21172a.removeOnLayoutChangeListener(this.f21195x);
    }

    public void M(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.f21173b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public void R() {
        this.f21172a.removeCallbacks(this.f21194w);
        this.f21172a.removeCallbacks(this.f21191t);
        this.f21172a.removeCallbacks(this.f21193v);
        this.f21172a.removeCallbacks(this.f21192u);
    }

    public void S() {
        if (this.f21197z == 3) {
            return;
        }
        R();
        int showTimeoutMs = this.f21172a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f21171C) {
                Q(this.f21194w, showTimeoutMs);
            } else if (this.f21197z == 1) {
                Q(this.f21192u, 2000L);
            } else {
                Q(this.f21193v, showTimeoutMs);
            }
        }
    }

    public void T(boolean z10) {
        this.f21171C = z10;
    }

    public void U(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.f21196y.remove(view);
            return;
        }
        if (this.f21169A && W(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f21196y.add(view);
    }

    public void X() {
        if (!this.f21172a.e0()) {
            this.f21172a.setVisibility(0);
            this.f21172a.o0();
            this.f21172a.k0();
        }
        Y();
    }
}
