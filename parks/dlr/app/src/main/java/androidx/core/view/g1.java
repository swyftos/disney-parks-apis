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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f7317a;

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        l1 f7320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7321b;

        public b(int i6) {
            this.f7321b = i6;
        }

        public final int b() {
            return this.f7321b;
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
        private static final Interpolator f7322f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f7323g = new u5.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f7324h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f7325i = new AccelerateInterpolator(1.5f);

        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f7326a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private l1 f7327b;

            /* JADX INFO: renamed from: androidx.core.view.g1$c$a$a, reason: collision with other inner class name */
            class C0092a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g1 f7328a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ l1 f7329b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ l1 f7330c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f7331d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f7332e;

                C0092a(g1 g1Var, l1 l1Var, l1 l1Var2, int i6, View view) {
                    this.f7328a = g1Var;
                    this.f7329b = l1Var;
                    this.f7330c = l1Var2;
                    this.f7331d = i6;
                    this.f7332e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f7328a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.f7332e, c.p(this.f7329b, this.f7330c, this.f7328a.c(), this.f7331d), Collections.singletonList(this.f7328a));
                }
            }

            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g1 f7334a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f7335b;

                b(g1 g1Var, View view) {
                    this.f7334a = g1Var;
                    this.f7335b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f7334a.f(1.0f);
                    c.j(this.f7335b, this.f7334a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.g1$c$a$c, reason: collision with other inner class name */
            class RunnableC0093c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f7337a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ g1 f7338b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f7339c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f7340d;

                RunnableC0093c(View view, g1 g1Var, a aVar, ValueAnimator valueAnimator) {
                    this.f7337a = view;
                    this.f7338b = g1Var;
                    this.f7339c = aVar;
                    this.f7340d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.f7337a, this.f7338b, this.f7339c);
                    this.f7340d.start();
                }
            }

            a(View view, b bVar) {
                this.f7326a = bVar;
                l1 l1VarG = r0.G(view);
                this.f7327b = l1VarG != null ? new l1.a(l1VarG).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f7327b = l1.G(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                l1 l1VarG = l1.G(windowInsets, view);
                if (this.f7327b == null) {
                    this.f7327b = r0.G(view);
                }
                if (this.f7327b == null) {
                    this.f7327b = l1VarG;
                    return c.n(view, windowInsets);
                }
                b bVarO = c.o(view);
                if (bVarO != null && Objects.equals(bVarO.f7320a, l1VarG)) {
                    return c.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.f(l1VarG, this.f7327b, iArr, iArr2);
                int i6 = iArr[0];
                int i7 = iArr2[0];
                int i8 = i6 | i7;
                if (i8 == 0) {
                    this.f7327b = l1VarG;
                    return c.n(view, windowInsets);
                }
                l1 l1Var = this.f7327b;
                g1 g1Var = new g1(i8, c.h(i6, i7), (l1.r.d() & i8) != 0 ? 160L : 250L);
                g1Var.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(g1Var.b());
                a aVarG = c.g(l1VarG, l1Var, i8);
                c.k(view, g1Var, l1VarG, false);
                duration.addUpdateListener(new C0092a(g1Var, l1VarG, l1Var, i8, view));
                duration.addListener(new b(g1Var, view));
                g0.a(view, new RunnableC0093c(view, g1Var, aVarG, duration));
                this.f7327b = l1VarG;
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
                int i7 = eVarG.f19367a;
                int i8 = eVarG2.f19367a;
                boolean z5 = i7 > i8 || eVarG.f19368b > eVarG2.f19368b || eVarG.f19369c > eVarG2.f19369c || eVarG.f19370d > eVarG2.f19370d;
                if (z5 != (i7 < i8 || eVarG.f19368b < eVarG2.f19368b || eVarG.f19369c < eVarG2.f19369c || eVarG.f19370d < eVarG2.f19370d)) {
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
            return new a(m4.e.c(Math.min(eVarG.f19367a, eVarG2.f19367a), Math.min(eVarG.f19368b, eVarG2.f19368b), Math.min(eVarG.f19369c, eVarG2.f19369c), Math.min(eVarG.f19370d, eVarG2.f19370d)), m4.e.c(Math.max(eVarG.f19367a, eVarG2.f19367a), Math.max(eVarG.f19368b, eVarG2.f19368b), Math.max(eVarG.f19369c, eVarG2.f19369c), Math.max(eVarG.f19370d, eVarG2.f19370d)));
        }

        static Interpolator h(int i6, int i7) {
            if ((l1.r.d() & i6) != 0) {
                return f7322f;
            }
            if ((l1.r.d() & i7) != 0) {
                return f7323g;
            }
            if ((i6 & l1.r.i()) != 0) {
                return f7324h;
            }
            if ((l1.r.i() & i7) != 0) {
                return f7325i;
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
                bVarO.f7320a = l1Var;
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
            return view.getTag(i4.e.f16135a0) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(i4.e.f16147g0);
            if (tag instanceof a) {
                return ((a) tag).f7326a;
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
                    aVar.b(i7, l1.s(eVarG, (int) (((double) ((eVarG.f19367a - eVarG2.f19367a) * f7)) + 0.5d), (int) (((double) ((eVarG.f19368b - eVarG2.f19368b) * f7)) + 0.5d), (int) (((double) ((eVarG.f19369c - eVarG2.f19369c) * f7)) + 0.5d), (int) (((double) ((eVarG.f19370d - eVarG2.f19370d) * f7)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = bVar != null ? i(view, bVar) : null;
            view.setTag(i4.e.f16147g0, onApplyWindowInsetsListenerI);
            if (view.getTag(i4.e.Z) == null && view.getTag(i4.e.f16135a0) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f7348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f7349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f7350d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f7351e = 1.0f;

        e(int i6, Interpolator interpolator, long j6) {
            this.f7347a = i6;
            this.f7349c = interpolator;
            this.f7350d = j6;
        }

        public float a() {
            return this.f7351e;
        }

        public long b() {
            return this.f7350d;
        }

        public float c() {
            Interpolator interpolator = this.f7349c;
            return interpolator != null ? interpolator.getInterpolation(this.f7348b) : this.f7348b;
        }

        public int d() {
            return this.f7347a;
        }

        public void e(float f6) {
            this.f7348b = f6;
        }
    }

    public g1(int i6, Interpolator interpolator, long j6) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f7317a = new d(i6, interpolator, j6);
        } else {
            this.f7317a = new c(i6, interpolator, j6);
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
        return this.f7317a.a();
    }

    public long b() {
        return this.f7317a.b();
    }

    public float c() {
        return this.f7317a.c();
    }

    public int d() {
        return this.f7317a.d();
    }

    public void f(float f6) {
        this.f7317a.e(f6);
    }

    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f7342f;

        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f7343a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<g1> f7344b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList<g1> f7345c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, g1> f7346d;

            a(b bVar) {
                super(bVar.b());
                this.f7346d = new HashMap<>();
                this.f7343a = bVar;
            }

            private g1 a(WindowInsetsAnimation windowInsetsAnimation) {
                g1 g1Var = this.f7346d.get(windowInsetsAnimation);
                if (g1Var != null) {
                    return g1Var;
                }
                g1 g1VarG = g1.g(windowInsetsAnimation);
                this.f7346d.put(windowInsetsAnimation, g1VarG);
                return g1VarG;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f7343a.c(a(windowInsetsAnimation));
                this.f7346d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f7343a.d(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<g1> arrayList = this.f7345c;
                if (arrayList == null) {
                    ArrayList<g1> arrayList2 = new ArrayList<>(list.size());
                    this.f7345c = arrayList2;
                    this.f7344b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = k1.a(list.get(size));
                    g1 g1VarA = a(windowInsetsAnimationA);
                    g1VarA.f(windowInsetsAnimationA.getFraction());
                    this.f7345c.add(g1VarA);
                }
                return this.f7343a.e(l1.F(windowInsets), this.f7344b).E();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f7343a.f(a(windowInsetsAnimation), a.e(bounds)).d();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f7342f = windowInsetsAnimation;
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
            return this.f7342f.getAlpha();
        }

        @Override // androidx.core.view.g1.e
        public long b() {
            return this.f7342f.getDurationMillis();
        }

        @Override // androidx.core.view.g1.e
        public float c() {
            return this.f7342f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.g1.e
        public int d() {
            return this.f7342f.getTypeMask();
        }

        @Override // androidx.core.view.g1.e
        public void e(float f6) {
            this.f7342f.setFraction(f6);
        }

        d(int i6, Interpolator interpolator, long j6) {
            this(h1.a(i6, interpolator, j6));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m4.e f7318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m4.e f7319b;

        public a(m4.e eVar, m4.e eVar2) {
            this.f7318a = eVar;
            this.f7319b = eVar2;
        }

        public static a e(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public m4.e a() {
            return this.f7318a;
        }

        public m4.e b() {
            return this.f7319b;
        }

        public a c(m4.e eVar) {
            return new a(l1.s(this.f7318a, eVar.f19367a, eVar.f19368b, eVar.f19369c, eVar.f19370d), l1.s(this.f7319b, eVar.f19367a, eVar.f19368b, eVar.f19369c, eVar.f19370d));
        }

        public WindowInsetsAnimation.Bounds d() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f7318a + " upper=" + this.f7319b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f7318a = d.h(bounds);
            this.f7319b = d.g(bounds);
        }
    }

    private g1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        this.f7317a = new d(windowInsetsAnimation);
    }
}
