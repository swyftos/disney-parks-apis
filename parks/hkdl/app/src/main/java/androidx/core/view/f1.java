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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f7429a;

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k1 f7432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7433b;

        public b(int i6) {
            this.f7433b = i6;
        }

        public final int a() {
            return this.f7433b;
        }

        public void c(f1 f1Var) {
        }

        public void d(f1 f1Var) {
        }

        public abstract k1 e(k1 k1Var, List<f1> list);

        public a f(f1 f1Var, a aVar) {
            return aVar;
        }
    }

    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f7434f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f7435g = new o5.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f7436h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f7437i = new AccelerateInterpolator(1.5f);

        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f7438a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private k1 f7439b;

            /* JADX INFO: renamed from: androidx.core.view.f1$c$a$a, reason: collision with other inner class name */
            class C0098a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ f1 f7440a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ k1 f7441b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ k1 f7442c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f7443d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f7444e;

                C0098a(f1 f1Var, k1 k1Var, k1 k1Var2, int i6, View view) {
                    this.f7440a = f1Var;
                    this.f7441b = k1Var;
                    this.f7442c = k1Var2;
                    this.f7443d = i6;
                    this.f7444e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f7440a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.f7444e, c.p(this.f7441b, this.f7442c, this.f7440a.c(), this.f7443d), Collections.singletonList(this.f7440a));
                }
            }

            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ f1 f7446a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f7447b;

                b(f1 f1Var, View view) {
                    this.f7446a = f1Var;
                    this.f7447b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f7446a.f(1.0f);
                    c.j(this.f7447b, this.f7446a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.f1$c$a$c, reason: collision with other inner class name */
            class RunnableC0099c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f7449a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ f1 f7450b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f7451c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f7452d;

                RunnableC0099c(View view, f1 f1Var, a aVar, ValueAnimator valueAnimator) {
                    this.f7449a = view;
                    this.f7450b = f1Var;
                    this.f7451c = aVar;
                    this.f7452d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.f7449a, this.f7450b, this.f7451c);
                    this.f7452d.start();
                }
            }

            a(View view, b bVar) {
                this.f7438a = bVar;
                k1 k1VarE = q0.E(view);
                this.f7439b = k1VarE != null ? new k1.a(k1VarE).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f7439b = k1.F(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                k1 k1VarF = k1.F(windowInsets, view);
                if (this.f7439b == null) {
                    this.f7439b = q0.E(view);
                }
                if (this.f7439b == null) {
                    this.f7439b = k1VarF;
                    return c.n(view, windowInsets);
                }
                b bVarO = c.o(view);
                if (bVarO != null && Objects.equals(bVarO.f7432a, k1VarF)) {
                    return c.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.f(k1VarF, this.f7439b, iArr, iArr2);
                int i6 = iArr[0];
                int i7 = iArr2[0];
                int i8 = i6 | i7;
                if (i8 == 0) {
                    this.f7439b = k1VarF;
                    return c.n(view, windowInsets);
                }
                k1 k1Var = this.f7439b;
                f1 f1Var = new f1(i8, c.h(i6, i7), (k1.r.d() & i8) != 0 ? 160L : 250L);
                f1Var.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(f1Var.b());
                a aVarG = c.g(k1VarF, k1Var, i8);
                c.k(view, f1Var, k1VarF, false);
                duration.addUpdateListener(new C0098a(f1Var, k1VarF, k1Var, i8, view));
                duration.addListener(new b(f1Var, view));
                f0.a(view, new RunnableC0099c(view, f1Var, aVarG, duration));
                this.f7439b = k1VarF;
                return c.n(view, windowInsets);
            }
        }

        c(int i6, Interpolator interpolator, long j6) {
            super(i6, interpolator, j6);
        }

        @SuppressLint({"WrongConstant"})
        static void f(k1 k1Var, k1 k1Var2, int[] iArr, int[] iArr2) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                i4.e eVarG = k1Var.g(i6);
                i4.e eVarG2 = k1Var2.g(i6);
                int i7 = eVarG.f17353a;
                int i8 = eVarG2.f17353a;
                boolean z6 = i7 > i8 || eVarG.f17354b > eVarG2.f17354b || eVarG.f17355c > eVarG2.f17355c || eVarG.f17356d > eVarG2.f17356d;
                if (z6 != (i7 < i8 || eVarG.f17354b < eVarG2.f17354b || eVarG.f17355c < eVarG2.f17355c || eVarG.f17356d < eVarG2.f17356d)) {
                    if (z6) {
                        iArr[0] = iArr[0] | i6;
                    } else {
                        iArr2[0] = iArr2[0] | i6;
                    }
                }
            }
        }

        static a g(k1 k1Var, k1 k1Var2, int i6) {
            i4.e eVarG = k1Var.g(i6);
            i4.e eVarG2 = k1Var2.g(i6);
            return new a(i4.e.c(Math.min(eVarG.f17353a, eVarG2.f17353a), Math.min(eVarG.f17354b, eVarG2.f17354b), Math.min(eVarG.f17355c, eVarG2.f17355c), Math.min(eVarG.f17356d, eVarG2.f17356d)), i4.e.c(Math.max(eVarG.f17353a, eVarG2.f17353a), Math.max(eVarG.f17354b, eVarG2.f17354b), Math.max(eVarG.f17355c, eVarG2.f17355c), Math.max(eVarG.f17356d, eVarG2.f17356d)));
        }

        static Interpolator h(int i6, int i7) {
            if ((k1.r.d() & i6) != 0) {
                return f7434f;
            }
            if ((k1.r.d() & i7) != 0) {
                return f7435g;
            }
            if ((i6 & k1.r.i()) != 0) {
                return f7436h;
            }
            if ((k1.r.i() & i7) != 0) {
                return f7437i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener i(View view, b bVar) {
            return new a(view, bVar);
        }

        static void j(View view, f1 f1Var) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.c(f1Var);
                if (bVarO.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    j(viewGroup.getChildAt(i6), f1Var);
                }
            }
        }

        static void k(View view, f1 f1Var, k1 k1Var, boolean z6) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f7432a = k1Var;
                if (!z6) {
                    bVarO.d(f1Var);
                    z6 = bVarO.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    k(viewGroup.getChildAt(i6), f1Var, k1Var, z6);
                }
            }
        }

        static void l(View view, k1 k1Var, List<f1> list) {
            b bVarO = o(view);
            if (bVarO != null) {
                k1Var = bVarO.e(k1Var, list);
                if (bVarO.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    l(viewGroup.getChildAt(i6), k1Var, list);
                }
            }
        }

        static void m(View view, f1 f1Var, a aVar) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f(f1Var, aVar);
                if (bVarO.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    m(viewGroup.getChildAt(i6), f1Var, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(e4.d.M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(e4.d.S);
            if (tag instanceof a) {
                return ((a) tag).f7438a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static k1 p(k1 k1Var, k1 k1Var2, float f6, int i6) {
            k1.a aVar = new k1.a(k1Var);
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) == 0) {
                    aVar.b(i7, k1Var.g(i7));
                } else {
                    i4.e eVarG = k1Var.g(i7);
                    i4.e eVarG2 = k1Var2.g(i7);
                    float f7 = 1.0f - f6;
                    aVar.b(i7, k1.r(eVarG, (int) (((double) ((eVarG.f17353a - eVarG2.f17353a) * f7)) + 0.5d), (int) (((double) ((eVarG.f17354b - eVarG2.f17354b) * f7)) + 0.5d), (int) (((double) ((eVarG.f17355c - eVarG2.f17355c) * f7)) + 0.5d), (int) (((double) ((eVarG.f17356d - eVarG2.f17356d) * f7)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = bVar != null ? i(view, bVar) : null;
            view.setTag(e4.d.S, onApplyWindowInsetsListenerI);
            if (view.getTag(e4.d.L) == null && view.getTag(e4.d.M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f7460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f7461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f7462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f7463e = 1.0f;

        e(int i6, Interpolator interpolator, long j6) {
            this.f7459a = i6;
            this.f7461c = interpolator;
            this.f7462d = j6;
        }

        public float a() {
            return this.f7463e;
        }

        public long b() {
            return this.f7462d;
        }

        public float c() {
            Interpolator interpolator = this.f7461c;
            return interpolator != null ? interpolator.getInterpolation(this.f7460b) : this.f7460b;
        }

        public int d() {
            return this.f7459a;
        }

        public void e(float f6) {
            this.f7460b = f6;
        }
    }

    public f1(int i6, Interpolator interpolator, long j6) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f7429a = new d(i6, interpolator, j6);
        } else {
            this.f7429a = new c(i6, interpolator, j6);
        }
    }

    static void e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.i(view, bVar);
        } else {
            c.q(view, bVar);
        }
    }

    static f1 g(WindowInsetsAnimation windowInsetsAnimation) {
        return new f1(windowInsetsAnimation);
    }

    public float a() {
        return this.f7429a.a();
    }

    public long b() {
        return this.f7429a.b();
    }

    public float c() {
        return this.f7429a.c();
    }

    public int d() {
        return this.f7429a.d();
    }

    public void f(float f6) {
        this.f7429a.e(f6);
    }

    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f7454f;

        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f7455a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<f1> f7456b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList<f1> f7457c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, f1> f7458d;

            a(b bVar) {
                super(bVar.a());
                this.f7458d = new HashMap<>();
                this.f7455a = bVar;
            }

            private f1 a(WindowInsetsAnimation windowInsetsAnimation) {
                f1 f1Var = this.f7458d.get(windowInsetsAnimation);
                if (f1Var != null) {
                    return f1Var;
                }
                f1 f1VarG = f1.g(windowInsetsAnimation);
                this.f7458d.put(windowInsetsAnimation, f1VarG);
                return f1VarG;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f7455a.c(a(windowInsetsAnimation));
                this.f7458d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f7455a.d(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<f1> arrayList = this.f7457c;
                if (arrayList == null) {
                    ArrayList<f1> arrayList2 = new ArrayList<>(list.size());
                    this.f7457c = arrayList2;
                    this.f7456b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = j1.a(list.get(size));
                    f1 f1VarA = a(windowInsetsAnimationA);
                    f1VarA.f(windowInsetsAnimationA.getFraction());
                    this.f7457c.add(f1VarA);
                }
                return this.f7455a.e(k1.E(windowInsets), this.f7456b).D();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f7455a.f(a(windowInsetsAnimation), a.e(bounds)).d();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f7454f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(a aVar) {
            i1.a();
            return h1.a(aVar.a().f(), aVar.b().f());
        }

        public static i4.e g(WindowInsetsAnimation.Bounds bounds) {
            return i4.e.e(bounds.getUpperBound());
        }

        public static i4.e h(WindowInsetsAnimation.Bounds bounds) {
            return i4.e.e(bounds.getLowerBound());
        }

        public static void i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.f1.e
        public float a() {
            return this.f7454f.getAlpha();
        }

        @Override // androidx.core.view.f1.e
        public long b() {
            return this.f7454f.getDurationMillis();
        }

        @Override // androidx.core.view.f1.e
        public float c() {
            return this.f7454f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.f1.e
        public int d() {
            return this.f7454f.getTypeMask();
        }

        @Override // androidx.core.view.f1.e
        public void e(float f6) {
            this.f7454f.setFraction(f6);
        }

        d(int i6, Interpolator interpolator, long j6) {
            this(g1.a(i6, interpolator, j6));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i4.e f7430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i4.e f7431b;

        public a(i4.e eVar, i4.e eVar2) {
            this.f7430a = eVar;
            this.f7431b = eVar2;
        }

        public static a e(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public i4.e a() {
            return this.f7430a;
        }

        public i4.e b() {
            return this.f7431b;
        }

        public a c(i4.e eVar) {
            return new a(k1.r(this.f7430a, eVar.f17353a, eVar.f17354b, eVar.f17355c, eVar.f17356d), k1.r(this.f7431b, eVar.f17353a, eVar.f17354b, eVar.f17355c, eVar.f17356d));
        }

        public WindowInsetsAnimation.Bounds d() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f7430a + " upper=" + this.f7431b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f7430a = d.h(bounds);
            this.f7431b = d.g(bounds);
        }
    }

    private f1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        this.f7429a = new d(windowInsetsAnimation);
    }
}
