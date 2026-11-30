package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f7134a;

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        l1 f7137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7138b;

        public b(int i6) {
            this.f7138b = i6;
        }

        public final int b() {
            return this.f7138b;
        }

        public void c(g1 g1Var) {
        }

        public void d(g1 g1Var) {
        }

        public abstract l1 e(l1 l1Var, List<g1> list);

        public a f(g1 g1Var, a aVar) {
            return aVar;
        }
    }

    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f7139f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f7140g = new u5.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f7141h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f7142i = new AccelerateInterpolator(1.5f);

        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f7143a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private l1 f7144b;

            /* JADX INFO: renamed from: androidx.core.view.g1$c$a$a, reason: collision with other inner class name */
            class C0092a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g1 f7145a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ l1 f7146b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ l1 f7147c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f7148d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f7149e;

                C0092a(g1 g1Var, l1 l1Var, l1 l1Var2, int i6, View view) {
                    this.f7145a = g1Var;
                    this.f7146b = l1Var;
                    this.f7147c = l1Var2;
                    this.f7148d = i6;
                    this.f7149e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f7145a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.f7149e, c.p(this.f7146b, this.f7147c, this.f7145a.c(), this.f7148d), Collections.singletonList(this.f7145a));
                }
            }

            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g1 f7151a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f7152b;

                b(g1 g1Var, View view) {
                    this.f7151a = g1Var;
                    this.f7152b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f7151a.f(1.0f);
                    c.j(this.f7152b, this.f7151a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.g1$c$a$c, reason: collision with other inner class name */
            class RunnableC0093c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f7154a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ g1 f7155b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f7156c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f7157d;

                RunnableC0093c(View view, g1 g1Var, a aVar, ValueAnimator valueAnimator) {
                    this.f7154a = view;
                    this.f7155b = g1Var;
                    this.f7156c = aVar;
                    this.f7157d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.f7154a, this.f7155b, this.f7156c);
                    this.f7157d.start();
                }
            }

            a(View view, b bVar) {
                this.f7143a = bVar;
                l1 l1VarG = r0.G(view);
                this.f7144b = l1VarG != null ? new l1.a(l1VarG).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f7144b = l1.G(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                l1 l1VarG = l1.G(windowInsets, view);
                if (this.f7144b == null) {
                    this.f7144b = r0.G(view);
                }
                if (this.f7144b == null) {
                    this.f7144b = l1VarG;
                    return c.n(view, windowInsets);
                }
                b bVarO = c.o(view);
                if (bVarO != null && Objects.equals(bVarO.f7137a, l1VarG)) {
                    return c.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.f(l1VarG, this.f7144b, iArr, iArr2);
                int i6 = iArr[0];
                int i7 = iArr2[0];
                int i8 = i6 | i7;
                if (i8 == 0) {
                    this.f7144b = l1VarG;
                    return c.n(view, windowInsets);
                }
                l1 l1Var = this.f7144b;
                g1 g1Var = new g1(i8, c.h(i6, i7), (l1.r.d() & i8) != 0 ? 160L : 250L);
                g1Var.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(g1Var.b());
                a aVarG = c.g(l1VarG, l1Var, i8);
                c.k(view, g1Var, l1VarG, false);
                duration.addUpdateListener(new C0092a(g1Var, l1VarG, l1Var, i8, view));
                duration.addListener(new b(g1Var, view));
                g0.a(view, new RunnableC0093c(view, g1Var, aVarG, duration));
                this.f7144b = l1VarG;
                return c.n(view, windowInsets);
            }
        }

        c(int i6, Interpolator interpolator, long j6) {
            super(i6, interpolator, j6);
        }

        @SuppressLint({"WrongConstant"})
        static void f(l1 l1Var, l1 l1Var2, int[] iArr, int[] iArr2) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                m4.e eVarG = l1Var.g(i6);
                m4.e eVarG2 = l1Var2.g(i6);
                int i7 = eVarG.f18721a;
                int i8 = eVarG2.f18721a;
                boolean z5 = i7 > i8 || eVarG.f18722b > eVarG2.f18722b || eVarG.f18723c > eVarG2.f18723c || eVarG.f18724d > eVarG2.f18724d;
                if (z5 != (i7 < i8 || eVarG.f18722b < eVarG2.f18722b || eVarG.f18723c < eVarG2.f18723c || eVarG.f18724d < eVarG2.f18724d)) {
                    if (z5) {
                        iArr[0] = iArr[0] | i6;
                    } else {
                        iArr2[0] = iArr2[0] | i6;
                    }
                }
            }
        }

        static a g(l1 l1Var, l1 l1Var2, int i6) {
            m4.e eVarG = l1Var.g(i6);
            m4.e eVarG2 = l1Var2.g(i6);
            return new a(m4.e.c(Math.min(eVarG.f18721a, eVarG2.f18721a), Math.min(eVarG.f18722b, eVarG2.f18722b), Math.min(eVarG.f18723c, eVarG2.f18723c), Math.min(eVarG.f18724d, eVarG2.f18724d)), m4.e.c(Math.max(eVarG.f18721a, eVarG2.f18721a), Math.max(eVarG.f18722b, eVarG2.f18722b), Math.max(eVarG.f18723c, eVarG2.f18723c), Math.max(eVarG.f18724d, eVarG2.f18724d)));
        }

        static Interpolator h(int i6, int i7) {
            if ((l1.r.d() & i6) != 0) {
                return f7139f;
            }
            if ((l1.r.d() & i7) != 0) {
                return f7140g;
            }
            if ((i6 & l1.r.i()) != 0) {
                return f7141h;
            }
            if ((l1.r.i() & i7) != 0) {
                return f7142i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener i(View view, b bVar) {
            return new a(view, bVar);
        }

        static void j(View view, g1 g1Var) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.c(g1Var);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    j(viewGroup.getChildAt(i6), g1Var);
                }
            }
        }

        static void k(View view, g1 g1Var, l1 l1Var, boolean z5) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f7137a = l1Var;
                if (!z5) {
                    bVarO.d(g1Var);
                    z5 = bVarO.b() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    k(viewGroup.getChildAt(i6), g1Var, l1Var, z5);
                }
            }
        }

        static void l(View view, l1 l1Var, List<g1> list) {
            b bVarO = o(view);
            if (bVarO != null) {
                l1Var = bVarO.e(l1Var, list);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    l(viewGroup.getChildAt(i6), l1Var, list);
                }
            }
        }

        static void m(View view, g1 g1Var, a aVar) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f(g1Var, aVar);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    m(viewGroup.getChildAt(i6), g1Var, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(i4.e.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(i4.e.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f7143a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static l1 p(l1 l1Var, l1 l1Var2, float f6, int i6) {
            l1.a aVar = new l1.a(l1Var);
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) == 0) {
                    aVar.b(i7, l1Var.g(i7));
                } else {
                    m4.e eVarG = l1Var.g(i7);
                    m4.e eVarG2 = l1Var2.g(i7);
                    float f7 = 1.0f - f6;
                    aVar.b(i7, l1.s(eVarG, (int) (((double) ((eVarG.f18721a - eVarG2.f18721a) * f7)) + 0.5d), (int) (((double) ((eVarG.f18722b - eVarG2.f18722b) * f7)) + 0.5d), (int) (((double) ((eVarG.f18723c - eVarG2.f18723c) * f7)) + 0.5d), (int) (((double) ((eVarG.f18724d - eVarG2.f18724d) * f7)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = bVar != null ? i(view, bVar) : null;
            view.setTag(i4.e.tag_window_insets_animation_callback, onApplyWindowInsetsListenerI);
            if (view.getTag(i4.e.tag_compat_insets_dispatch) == null && view.getTag(i4.e.tag_on_apply_window_listener) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f7165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f7166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f7167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f7168e = 1.0f;

        e(int i6, Interpolator interpolator, long j6) {
            this.f7164a = i6;
            this.f7166c = interpolator;
            this.f7167d = j6;
        }

        public float a() {
            return this.f7168e;
        }

        public long b() {
            return this.f7167d;
        }

        public float c() {
            Interpolator interpolator = this.f7166c;
            return interpolator != null ? interpolator.getInterpolation(this.f7165b) : this.f7165b;
        }

        public int d() {
            return this.f7164a;
        }

        public void e(float f6) {
            this.f7165b = f6;
        }
    }

    public g1(int i6, Interpolator interpolator, long j6) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f7134a = new d(i6, interpolator, j6);
        } else {
            this.f7134a = new c(i6, interpolator, j6);
        }
    }

    static void e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.i(view, bVar);
        } else {
            c.q(view, bVar);
        }
    }

    static g1 g(WindowInsetsAnimation windowInsetsAnimation) {
        return new g1(windowInsetsAnimation);
    }

    public float a() {
        return this.f7134a.a();
    }

    public long b() {
        return this.f7134a.b();
    }

    public float c() {
        return this.f7134a.c();
    }

    public int d() {
        return this.f7134a.d();
    }

    public void f(float f6) {
        this.f7134a.e(f6);
    }

    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f7159f;

        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f7160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<g1> f7161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList<g1> f7162c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, g1> f7163d;

            a(b bVar) {
                super(bVar.b());
                this.f7163d = new HashMap<>();
                this.f7160a = bVar;
            }

            private g1 a(WindowInsetsAnimation windowInsetsAnimation) {
                g1 g1Var = this.f7163d.get(windowInsetsAnimation);
                if (g1Var != null) {
                    return g1Var;
                }
                g1 g1VarG = g1.g(windowInsetsAnimation);
                this.f7163d.put(windowInsetsAnimation, g1VarG);
                return g1VarG;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f7160a.c(a(windowInsetsAnimation));
                this.f7163d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f7160a.d(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<g1> arrayList = this.f7162c;
                if (arrayList == null) {
                    ArrayList<g1> arrayList2 = new ArrayList<>(list.size());
                    this.f7162c = arrayList2;
                    this.f7161b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = k1.a(list.get(size));
                    g1 g1VarA = a(windowInsetsAnimationA);
                    g1VarA.f(windowInsetsAnimationA.getFraction());
                    this.f7162c.add(g1VarA);
                }
                return this.f7160a.e(l1.F(windowInsets), this.f7161b).E();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f7160a.f(a(windowInsetsAnimation), a.e(bounds)).d();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f7159f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(a aVar) {
            j1.a();
            return i1.a(aVar.a().f(), aVar.b().f());
        }

        public static m4.e g(WindowInsetsAnimation.Bounds bounds) {
            return m4.e.e(bounds.getUpperBound());
        }

        public static m4.e h(WindowInsetsAnimation.Bounds bounds) {
            return m4.e.e(bounds.getLowerBound());
        }

        public static void i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.g1.e
        public float a() {
            return this.f7159f.getAlpha();
        }

        @Override // androidx.core.view.g1.e
        public long b() {
            return this.f7159f.getDurationMillis();
        }

        @Override // androidx.core.view.g1.e
        public float c() {
            return this.f7159f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.g1.e
        public int d() {
            return this.f7159f.getTypeMask();
        }

        @Override // androidx.core.view.g1.e
        public void e(float f6) {
            this.f7159f.setFraction(f6);
        }

        d(int i6, Interpolator interpolator, long j6) {
            this(h1.a(i6, interpolator, j6));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m4.e f7135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m4.e f7136b;

        public a(m4.e eVar, m4.e eVar2) {
            this.f7135a = eVar;
            this.f7136b = eVar2;
        }

        public static a e(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public m4.e a() {
            return this.f7135a;
        }

        public m4.e b() {
            return this.f7136b;
        }

        public a c(m4.e eVar) {
            return new a(l1.s(this.f7135a, eVar.f18721a, eVar.f18722b, eVar.f18723c, eVar.f18724d), l1.s(this.f7136b, eVar.f18721a, eVar.f18722b, eVar.f18723c, eVar.f18724d));
        }

        public WindowInsetsAnimation.Bounds d() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f7135a + " upper=" + this.f7136b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f7135a = d.h(bounds);
            this.f7136b = d.g(bounds);
        }
    }

    private g1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        this.f7134a = new d(windowInsetsAnimation);
    }
}
