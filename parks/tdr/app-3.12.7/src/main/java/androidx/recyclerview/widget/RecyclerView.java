package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.R$attr;
import androidx.recyclerview.R$dimen;
import androidx.recyclerview.R$styleable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p159m0.C4506a;
import p159m0.Q;
import p159m0.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class RecyclerView extends ViewGroup implements p159m0.B {

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private static final int[] f21356W0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private static final float f21357X0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    static final boolean f21358Y0 = false;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    static final boolean f21359Z0 = true;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    static final boolean f21360a1 = true;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final boolean f21361b1 = true;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final boolean f21362c1 = false;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final boolean f21363d1 = false;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final Class<?>[] f21364e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    static final Interpolator f21365f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    static final C f21366g1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f21367A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    androidx.recyclerview.widget.k f21368A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f21369B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    androidx.recyclerview.widget.k.b f21370B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f21371C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    final B f21372C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final AccessibilityManager f21373D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private u f21374D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List<r> f21375E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private List<u> f21376E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f21377F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    boolean f21378F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f21379G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    boolean f21380G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f21381H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private m.b f21382H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f21383I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    boolean f21384I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private l f21385J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    androidx.recyclerview.widget.v f21386J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private k f21387K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private final int[] f21388L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private p159m0.C f21389M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private final int[] f21390N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private final int[] f21391O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    final int[] f21392P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    final List<F> f21393Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private Runnable f21394R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f21395S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f21396T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int f21397U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private EdgeEffect f21398V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private final androidx.recyclerview.widget.A.b f21399V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private EdgeEffect f21400W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f21401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f21402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f21403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    z f21404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    C2393a f21405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f f21406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final androidx.recyclerview.widget.A f21407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f21408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Runnable f21409i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private EdgeEffect f21410i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Rect f21411j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private EdgeEffect f21412j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f21413k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    m f21414k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f21415l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f21416l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    h f21417m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f21418m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    p f21419n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private VelocityTracker f21420n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    x f21421o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f21422o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final List<x> f21423p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f21424p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList<o> f21425q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f21426q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<t> f21427r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f21428r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t f21429s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f21430s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f21431t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private s f21432t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f21433u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final int f21434u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f21435v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final int f21436v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f21437w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private float f21438w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21439x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private float f21440x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f21441y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f21442y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f21443z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    final E f21444z0;

    public static abstract class A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f21446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f21447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f21449e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f21450f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f21452h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21445a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f21451g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f21453a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f21454b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f21455c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f21456d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f21457e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f21458f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f21459g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f21457e != null && this.f21455c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f21455c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f21456d >= 0;
            }

            public void b(int i10) {
                this.f21456d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f21456d;
                if (i10 >= 0) {
                    this.f21456d = -1;
                    recyclerView.N0(i10);
                    this.f21458f = false;
                } else {
                    if (!this.f21458f) {
                        this.f21459g = 0;
                        return;
                    }
                    e();
                    recyclerView.f21444z0.e(this.f21453a, this.f21454b, this.f21455c, this.f21457e);
                    int i11 = this.f21459g + 1;
                    this.f21459g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f21458f = false;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f21453a = i10;
                this.f21454b = i11;
                this.f21455c = i12;
                this.f21457e = interpolator;
                this.f21458f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f21456d = -1;
                this.f21458f = false;
                this.f21459g = 0;
                this.f21453a = i10;
                this.f21454b = i11;
                this.f21455c = i12;
                this.f21457e = interpolator;
            }
        }

        public interface b {
            PointF a(int i10);
        }

        public PointF a(int i10) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).a(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i10) {
            return this.f21446b.f21419n.N(i10);
        }

        public int c() {
            return this.f21446b.f21419n.U();
        }

        public int d(View view) {
            return this.f21446b.s0(view);
        }

        public p e() {
            return this.f21447c;
        }

        public int f() {
            return this.f21445a;
        }

        public boolean g() {
            return this.f21448d;
        }

        public boolean h() {
            return this.f21449e;
        }

        protected void i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f21446b;
            if (this.f21445a == -1 || recyclerView == null) {
                r();
            }
            if (this.f21448d && this.f21450f == null && this.f21447c != null && (pointFA = a(this.f21445a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.B1((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f21448d = false;
            View view = this.f21450f;
            if (view != null) {
                if (d(view) == this.f21445a) {
                    o(this.f21450f, recyclerView.f21372C0, this.f21451g);
                    this.f21451g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f21450f = null;
                }
            }
            if (this.f21449e) {
                l(i10, i11, recyclerView.f21372C0, this.f21451g);
                boolean zA = this.f21451g.a();
                this.f21451g.c(recyclerView);
                if (zA && this.f21449e) {
                    this.f21448d = true;
                    recyclerView.f21444z0.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f21450f = view;
            }
        }

        protected abstract void l(int i10, int i11, B b10, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, B b10, a aVar);

        public void p(int i10) {
            this.f21445a = i10;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.f21444z0.f();
            if (this.f21452h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f21446b = recyclerView;
            this.f21447c = pVar;
            int i10 = this.f21445a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f21372C0.f21460a = i10;
            this.f21449e = true;
            this.f21448d = true;
            this.f21450f = b(f());
            m();
            this.f21446b.f21444z0.d();
            this.f21452h = true;
        }

        protected final void r() {
            if (this.f21449e) {
                this.f21449e = false;
                n();
                this.f21446b.f21372C0.f21460a = -1;
                this.f21450f = null;
                this.f21445a = -1;
                this.f21448d = false;
                this.f21447c.n1(this);
                this.f21447c = null;
                this.f21446b = null;
            }
        }
    }

    public static class B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<Object> f21461b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f21472m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f21473n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f21474o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f21475p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21476q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21460a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21462c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21463d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f21464e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f21465f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f21466g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f21467h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f21468i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f21469j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f21470k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f21471l = false;

        void a(int i10) {
            if ((this.f21464e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f21464e));
        }

        public int b() {
            return this.f21467h ? this.f21462c - this.f21463d : this.f21465f;
        }

        public int c() {
            return this.f21460a;
        }

        public boolean d() {
            return this.f21460a != -1;
        }

        public boolean e() {
            return this.f21467h;
        }

        void f(h hVar) {
            this.f21464e = 1;
            this.f21465f = hVar.getItemCount();
            this.f21467h = false;
            this.f21468i = false;
            this.f21469j = false;
        }

        public boolean g() {
            return this.f21471l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f21460a + ", mData=" + this.f21461b + ", mItemCount=" + this.f21465f + ", mIsMeasuring=" + this.f21469j + ", mPreviousLayoutItemCount=" + this.f21462c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f21463d + ", mStructureChanged=" + this.f21466g + ", mInPreLayout=" + this.f21467h + ", mRunSimpleAnimations=" + this.f21470k + ", mRunPredictiveAnimations=" + this.f21471l + '}';
        }
    }

    static class C extends l {
        C() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class D {
    }

    class E implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        OverScroller f21479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Interpolator f21480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f21481e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f21482f;

        E() {
            Interpolator interpolator = RecyclerView.f21365f1;
            this.f21480d = interpolator;
            this.f21481e = false;
            this.f21482f = false;
            this.f21479c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            Q.c0(RecyclerView.this, this);
        }

        public void b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f21478b = 0;
            this.f21477a = 0;
            Interpolator interpolator = this.f21480d;
            Interpolator interpolator2 = RecyclerView.f21365f1;
            if (interpolator != interpolator2) {
                this.f21480d = interpolator2;
                this.f21479c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f21479c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f21481e) {
                this.f21482f = true;
            } else {
                c();
            }
        }

        public void e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f21365f1;
            }
            if (this.f21480d != interpolator) {
                this.f21480d = interpolator;
                this.f21479c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f21478b = 0;
            this.f21477a = 0;
            RecyclerView.this.setScrollState(2);
            this.f21479c.startScroll(0, 0, i10, i11, i13);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f21479c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f21419n == null) {
                f();
                return;
            }
            this.f21482f = false;
            this.f21481e = true;
            recyclerView.F();
            OverScroller overScroller = this.f21479c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f21477a;
                int i14 = currY - this.f21478b;
                this.f21477a = currX;
                this.f21478b = currY;
                int iC = RecyclerView.this.C(i13);
                int iE = RecyclerView.this.E(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f21392P0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.Q(iC, iE, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f21392P0;
                    iC -= iArr2[0];
                    iE -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.B(iC, iE);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f21417m != null) {
                    int[] iArr3 = recyclerView3.f21392P0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.B1(iC, iE, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f21392P0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    iC -= i15;
                    iE -= i16;
                    A a10 = recyclerView4.f21419n.f21511g;
                    if (a10 != null && !a10.g() && a10.h()) {
                        int iB = RecyclerView.this.f21372C0.b();
                        if (iB == 0) {
                            a10.r();
                        } else if (a10.f() >= iB) {
                            a10.p(iB - 1);
                            a10.j(i15, i16);
                        } else {
                            a10.j(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = iC;
                int i18 = iE;
                if (!RecyclerView.this.f21425q.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f21392P0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.R(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f21392P0;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.T(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                A a11 = RecyclerView.this.f21419n.f21511g;
                if ((a11 == null || !a11.g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.g(i12, currVelocity);
                    }
                    if (RecyclerView.f21361b1) {
                        RecyclerView.this.f21370B0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.k kVar = recyclerView7.f21368A0;
                    if (kVar != null) {
                        kVar.f(recyclerView7, i10, i11);
                    }
                }
            }
            A a12 = RecyclerView.this.f21419n.f21511g;
            if (a12 != null && a12.g()) {
                a12.j(0, 0);
            }
            this.f21481e = false;
            if (this.f21482f) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.Q1(1);
            }
        }
    }

    public static abstract class F {
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        public final View itemView;
        h<? extends F> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        F mShadowedHolder = null;
        F mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        w mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public F(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        void addFlags(int i10) {
            this.mFlags = i10 | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && Q.M(this.itemView);
        }

        void flagRemovedAndOffsetPosition(int i10, int i11, boolean z10) {
            addFlags(8);
            offsetPosition(i11, z10);
            this.mPosition = i10;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.p0(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            h adapter;
            int iP0;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (iP0 = this.mOwnerRecyclerView.p0(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, iP0);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        boolean hasAnyOfTheFlags(int i10) {
            return (this.mFlags & i10) != 0;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !Q.M(this.itemView);
        }

        boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        void offsetPosition(int i10, boolean z10) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z10) {
                this.mPreLayoutPosition += i10;
            }
            this.mPosition += i10;
            if (this.itemView.getLayoutParams() != null) {
                ((q) this.itemView.getLayoutParams()).f21531c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i10 = this.mPendingAccessibilityState;
            if (i10 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i10;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = Q.w(this.itemView);
            }
            recyclerView.E1(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.E1(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.z(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i10, int i11) {
            this.mFlags = (i10 & i11) | (this.mFlags & (~i11));
        }

        public final void setIsRecyclable(boolean z10) {
            int i10 = this.mIsRecyclableCount;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.mIsRecyclableCount = i11;
            if (i11 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.mFlags |= 16;
            } else if (z10 && i11 == 0) {
                this.mFlags &= -17;
            }
        }

        void setScrapContainer(w wVar, boolean z10) {
            this.mScrapContainer = wVar;
            this.mInChangeScrap = z10;
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb2.append(" scrap ");
                sb2.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb2.append(" invalid");
            }
            if (!isBound()) {
                sb2.append(" unbound");
            }
            if (needsUpdate()) {
                sb2.append(" update");
            }
            if (isRemoved()) {
                sb2.append(" removed");
            }
            if (shouldIgnore()) {
                sb2.append(" ignored");
            }
            if (isTmpDetached()) {
                sb2.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb2.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb2.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        void unScrap() {
            this.mScrapContainer.O(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC2387a implements Runnable {
        RunnableC2387a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f21437w || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f21431t) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f21443z) {
                recyclerView2.f21441y = true;
            } else {
                recyclerView2.F();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC2388b implements Runnable {
        RunnableC2388b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.f21414k0;
            if (mVar != null) {
                mVar.v();
            }
            RecyclerView.this.f21384I0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c, reason: case insensitive filesystem */
    class InterpolatorC2389c implements Interpolator {
        InterpolatorC2389c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d, reason: case insensitive filesystem */
    class C2390d implements androidx.recyclerview.widget.A.b {
        C2390d() {
        }

        @Override // androidx.recyclerview.widget.A.b
        public void a(F f10, m.c cVar, m.c cVar2) {
            RecyclerView.this.t(f10, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.A.b
        public void b(F f10) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f21419n.v1(f10.itemView, recyclerView.f21403c);
        }

        @Override // androidx.recyclerview.widget.A.b
        public void c(F f10, m.c cVar, m.c cVar2) {
            RecyclerView.this.f21403c.O(f10);
            RecyclerView.this.v(f10, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.A.b
        public void d(F f10, m.c cVar, m.c cVar2) {
            f10.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f21377F) {
                if (recyclerView.f21414k0.b(f10, f10, cVar, cVar2)) {
                    RecyclerView.this.e1();
                }
            } else if (recyclerView.f21414k0.d(f10, cVar, cVar2)) {
                RecyclerView.this.e1();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e, reason: case insensitive filesystem */
    class C2391e implements f.b {
        C2391e() {
        }

        @Override // androidx.recyclerview.widget.f.b
        public View a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void b(View view) {
            F fU0 = RecyclerView.u0(view);
            if (fU0 != null) {
                fU0.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.f.b
        public F d(View view) {
            return RecyclerView.u0(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void e(int i10) {
            F fU0;
            View viewA = a(i10);
            if (viewA != null && (fU0 = RecyclerView.u0(viewA)) != null) {
                if (fU0.isTmpDetached() && !fU0.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + fU0 + RecyclerView.this.b0());
                }
                fU0.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void f(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.J(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void g() {
            int iC = c();
            for (int i10 = 0; i10 < iC; i10++) {
                View viewA = a(i10);
                RecyclerView.this.K(viewA);
                viewA.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.f.b
        public int h(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void i(View view) {
            F fU0 = RecyclerView.u0(view);
            if (fU0 != null) {
                fU0.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void j(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.K(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void k(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            F fU0 = RecyclerView.u0(view);
            if (fU0 != null) {
                if (!fU0.isTmpDetached() && !fU0.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + fU0 + RecyclerView.this.b0());
                }
                fU0.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f, reason: case insensitive filesystem */
    class C2392f implements C2393a.InterfaceC0241a {
        C2392f() {
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void a(int i10, int i11) {
            RecyclerView.this.U0(i10, i11);
            RecyclerView.this.f21378F0 = true;
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void b(C2393a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void c(C2393a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void d(int i10, int i11) {
            RecyclerView.this.V0(i10, i11, false);
            RecyclerView.this.f21378F0 = true;
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void e(int i10, int i11, Object obj) {
            RecyclerView.this.T1(i10, i11, obj);
            RecyclerView.this.f21380G0 = true;
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public F f(int i10) {
            F fN0 = RecyclerView.this.n0(i10, true);
            if (fN0 == null || RecyclerView.this.f21406f.n(fN0.itemView)) {
                return null;
            }
            return fN0;
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void g(int i10, int i11) {
            RecyclerView.this.T0(i10, i11);
            RecyclerView.this.f21378F0 = true;
        }

        @Override // androidx.recyclerview.widget.C2393a.InterfaceC0241a
        public void h(int i10, int i11) {
            RecyclerView.this.V0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f21378F0 = true;
            recyclerView.f21372C0.f21463d += i11;
        }

        void i(C2393a.b bVar) {
            int i10 = bVar.f21614a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f21419n.Z0(recyclerView, bVar.f21615b, bVar.f21617d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f21419n.c1(recyclerView2, bVar.f21615b, bVar.f21617d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f21419n.e1(recyclerView3, bVar.f21615b, bVar.f21617d, bVar.f21616c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f21419n.b1(recyclerView4, bVar.f21615b, bVar.f21617d, 1);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21489a;

        static {
            int[] iArr = new int[h.a.values().length];
            f21489a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21489a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class h<VH extends F> {
        private final i mObservable = new i();
        private boolean mHasStableIds = false;
        private a mStateRestorationPolicy = a.ALLOW;

        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(VH vh, int i10) {
            boolean z10 = vh.mBindingAdapter == null;
            if (z10) {
                vh.mPosition = i10;
                if (hasStableIds()) {
                    vh.mItemId = getItemId(i10);
                }
                vh.setFlags(1, 519);
                p106i0.k.a("RV OnBindView");
            }
            vh.mBindingAdapter = this;
            onBindViewHolder(vh, i10, vh.getUnmodifiedPayloads());
            if (z10) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof q) {
                    ((q) layoutParams).f21531c = true;
                }
                p106i0.k.b();
            }
        }

        boolean canRestoreState() {
            int i10 = g.f21489a[this.mStateRestorationPolicy.ordinal()];
            return i10 != 1 && (i10 != 2 || getItemCount() > 0);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i10) {
            try {
                p106i0.k.a("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i10);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i10;
                p106i0.k.b();
                return vh;
            } catch (Throwable th) {
                p106i0.k.b();
                throw th;
            }
        }

        public int findRelativeAdapterPositionIn(h<? extends F> hVar, F f10, int i10) {
            if (hVar == this) {
                return i10;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i10) {
            return -1L;
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int i10) {
            this.mObservable.d(i10, 1);
        }

        public final void notifyItemMoved(int i10, int i11) {
            this.mObservable.c(i10, i11);
        }

        public final void notifyItemRangeChanged(int i10, int i11) {
            this.mObservable.d(i10, i11);
        }

        public final void notifyItemRangeInserted(int i10, int i11) {
            this.mObservable.f(i10, i11);
        }

        public final void notifyItemRangeRemoved(int i10, int i11) {
            this.mObservable.g(i10, i11);
        }

        public final void notifyItemRemoved(int i10) {
            this.mObservable.g(i10, 1);
        }

        public abstract void onBindViewHolder(VH vh, int i10);

        public void onBindViewHolder(VH vh, int i10, List<Object> list) {
            onBindViewHolder(vh, i10);
        }

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i10);

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void registerAdapterDataObserver(j jVar) {
            this.mObservable.registerObserver(jVar);
        }

        public void setHasStableIds(boolean z10) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z10;
        }

        public void unregisterAdapterDataObserver(j jVar) {
            this.mObservable.unregisterObserver(jVar);
        }

        public final void notifyItemChanged(int i10, Object obj) {
            this.mObservable.e(i10, 1, obj);
        }

        public final void notifyItemRangeChanged(int i10, int i11, Object obj) {
            this.mObservable.e(i10, i11, obj);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }
    }

    static class i extends Observable<j> {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).e(i10, i11, 1);
            }
        }

        public void d(int i10, int i11) {
            e(i10, i11, null);
        }

        public void e(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i10, i11, obj);
            }
        }

        public void f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).d(i10, i11);
            }
        }

        public void g(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).f(i10, i11);
            }
        }
    }

    public interface k {
        int a(int i10, int i11);
    }

    public static class l {
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            throw null;
        }
    }

    private class n implements m.b {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.b
        public void a(F f10) {
            f10.setIsRecyclable(true);
            if (f10.mShadowedHolder != null && f10.mShadowingHolder == null) {
                f10.mShadowedHolder = null;
            }
            f10.mShadowingHolder = null;
            if (f10.shouldBeKeptAsChild() || RecyclerView.this.p1(f10.itemView) || !f10.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(f10.itemView, false);
        }
    }

    public static abstract class o {
        @Deprecated
        public void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, B b10) {
            getItemOffsets(rect, ((q) view.getLayoutParams()).a(), recyclerView);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, B b10) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, B b10) {
            onDrawOver(canvas, recyclerView);
        }
    }

    public interface r {
        void b(View view);

        void d(View view);
    }

    public static abstract class s {
        public abstract boolean a(int i10, int i11);
    }

    public interface t {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean c(RecyclerView recyclerView, MotionEvent motionEvent);

        void e(boolean z10);
    }

    public static class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f21533a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21534b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set<h<?>> f21535c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<F> f21536a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f21537b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f21538c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f21539d = 0;

            a() {
            }
        }

        private a i(int i10) {
            a aVar = this.f21533a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f21533a.put(i10, aVar2);
            return aVar2;
        }

        void a() {
            this.f21534b++;
        }

        void b(h<?> hVar) {
            this.f21535c.add(hVar);
        }

        public void c() {
            for (int i10 = 0; i10 < this.f21533a.size(); i10++) {
                a aVarValueAt = this.f21533a.valueAt(i10);
                Iterator<F> it = aVarValueAt.f21536a.iterator();
                while (it.hasNext()) {
                    p223r0.a.a(it.next().itemView);
                }
                aVarValueAt.f21536a.clear();
            }
        }

        void d() {
            this.f21534b--;
        }

        void e(h<?> hVar, boolean z10) {
            this.f21535c.remove(hVar);
            if (this.f21535c.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.f21533a.size(); i10++) {
                SparseArray<a> sparseArray = this.f21533a;
                ArrayList<F> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f21536a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    p223r0.a.a(arrayList.get(i11).itemView);
                }
            }
        }

        void f(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f21539d = l(aVarI.f21539d, j10);
        }

        void g(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f21538c = l(aVarI.f21538c, j10);
        }

        public F h(int i10) {
            a aVar = this.f21533a.get(i10);
            if (aVar == null || aVar.f21536a.isEmpty()) {
                return null;
            }
            ArrayList<F> arrayList = aVar.f21536a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void j(h<?> hVar, h<?> hVar2, boolean z10) {
            if (hVar != null) {
                d();
            }
            if (!z10 && this.f21534b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void k(F f10) {
            int itemViewType = f10.getItemViewType();
            ArrayList<F> arrayList = i(itemViewType).f21536a;
            if (this.f21533a.get(itemViewType).f21537b <= arrayList.size()) {
                p223r0.a.a(f10.itemView);
            } else {
                f10.resetInternal();
                arrayList.add(f10);
            }
        }

        long l(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        boolean m(int i10, long j10, long j11) {
            long j12 = i(i10).f21539d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean n(int i10, long j10, long j11) {
            long j12 = i(i10).f21538c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    public interface x {
        void a(F f10);
    }

    private class y extends j {
        y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.w(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f21372C0.f21466g = true;
            recyclerView.h1(true);
            if (RecyclerView.this.f21405e.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i10, int i11, Object obj) {
            RecyclerView.this.w(null);
            if (RecyclerView.this.f21405e.r(i10, i11, obj)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i10, int i11) {
            RecyclerView.this.w(null);
            if (RecyclerView.this.f21405e.s(i10, i11)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i10, int i11, int i12) {
            RecyclerView.this.w(null);
            if (RecyclerView.this.f21405e.t(i10, i11, i12)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i10, int i11) {
            RecyclerView.this.w(null);
            if (RecyclerView.this.f21405e.u(i10, i11)) {
                g();
            }
        }

        void g() {
            if (RecyclerView.f21360a1) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f21433u && recyclerView.f21431t) {
                    Q.c0(recyclerView, recyclerView.f21409i);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f21371C = true;
            recyclerView2.requestLayout();
        }
    }

    static {
        Class cls = Integer.TYPE;
        f21364e1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f21365f1 = new InterpolatorC2389c();
        f21366g1 = new C();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.recyclerViewStyle);
    }

    private float B0(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f21401a * 0.015f));
        float f10 = f21357X0;
        return (float) (((double) (this.f21401a * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    private void C0(long j10, F f10, F f11) {
        int iG = this.f21406f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            F fU0 = u0(this.f21406f.f(i10));
            if (fU0 != f10 && q0(fU0) == j10) {
                h hVar = this.f21417m;
                if (hVar == null || !hVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + fU0 + " \n View Holder 2:" + f10 + b0());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + fU0 + " \n View Holder 2:" + f10 + b0());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + f11 + " cannot be found but it is necessary for " + f10 + b0());
    }

    private int D(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i11) / 4.0f) * androidx.core.widget.d.d(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round((f10 / 4.0f) * androidx.core.widget.d.d(edgeEffect2, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    private void D1(h<?> hVar, boolean z10, boolean z11) {
        h hVar2 = this.f21417m;
        if (hVar2 != null) {
            hVar2.unregisterAdapterDataObserver(this.f21402b);
            this.f21417m.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            o1();
        }
        this.f21405e.y();
        h<?> hVar3 = this.f21417m;
        this.f21417m = hVar;
        if (hVar != null) {
            hVar.registerAdapterDataObserver(this.f21402b);
            hVar.onAttachedToRecyclerView(this);
        }
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.M0(hVar3, this.f21417m);
        }
        this.f21403c.y(hVar3, this.f21417m, z10);
        this.f21372C0.f21466g = true;
    }

    private boolean E0() {
        int iG = this.f21406f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            F fU0 = u0(this.f21406f.f(i10));
            if (fU0 != null && !fU0.shouldIgnore() && fU0.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private boolean F1(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return B0(-i10) < androidx.core.widget.d.b(edgeEffect) * ((float) i11);
    }

    private void G(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strY0 = y0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strY0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f21364e1);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strY0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((p) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strY0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strY0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strY0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strY0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strY0, e16);
            }
        }
    }

    @SuppressLint({"InlinedApi"})
    private void G0() {
        if (Q.x(this) == 0) {
            Q.x0(this, 8);
        }
    }

    private void H0() {
        this.f21406f = new f(new C2391e());
    }

    private boolean I(int i10, int i11) {
        i0(this.f21388L0);
        int[] iArr = this.f21388L0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void L() {
        int i10 = this.f21369B;
        this.f21369B = 0;
        if (i10 == 0 || !K0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        p172n0.b.b(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private boolean M0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || f0(view2) == null) {
            return false;
        }
        if (view == null || f0(view) == null) {
            return true;
        }
        this.f21411j.set(0, 0, view.getWidth(), view.getHeight());
        this.f21413k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f21411j);
        offsetDescendantRectToMyCoords(view2, this.f21413k);
        byte b10 = -1;
        int i12 = this.f21419n.k0() == 1 ? -1 : 1;
        Rect rect = this.f21411j;
        int i13 = rect.left;
        Rect rect2 = this.f21413k;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + b0());
    }

    private void N() {
        this.f21372C0.a(1);
        c0(this.f21372C0);
        this.f21372C0.f21469j = false;
        M1();
        this.f21407g.f();
        Y0();
        g1();
        y1();
        B b10 = this.f21372C0;
        b10.f21468i = b10.f21470k && this.f21380G0;
        this.f21380G0 = false;
        this.f21378F0 = false;
        b10.f21467h = b10.f21471l;
        b10.f21465f = this.f21417m.getItemCount();
        i0(this.f21388L0);
        if (this.f21372C0.f21470k) {
            int iG = this.f21406f.g();
            for (int i10 = 0; i10 < iG; i10++) {
                F fU0 = u0(this.f21406f.f(i10));
                if (!fU0.shouldIgnore() && (!fU0.isInvalid() || this.f21417m.hasStableIds())) {
                    this.f21407g.e(fU0, this.f21414k0.u(this.f21372C0, fU0, m.e(fU0), fU0.getUnmodifiedPayloads()));
                    if (this.f21372C0.f21468i && fU0.isUpdated() && !fU0.isRemoved() && !fU0.shouldIgnore() && !fU0.isInvalid()) {
                        this.f21407g.c(q0(fU0), fU0);
                    }
                }
            }
        }
        if (this.f21372C0.f21471l) {
            z1();
            B b11 = this.f21372C0;
            boolean z10 = b11.f21466g;
            b11.f21466g = false;
            this.f21419n.f1(this.f21403c, b11);
            this.f21372C0.f21466g = z10;
            for (int i11 = 0; i11 < this.f21406f.g(); i11++) {
                F fU1 = u0(this.f21406f.f(i11));
                if (!fU1.shouldIgnore() && !this.f21407g.i(fU1)) {
                    int iE = m.e(fU1);
                    boolean zHasAnyOfTheFlags = fU1.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iE |= 4096;
                    }
                    m.c cVarU = this.f21414k0.u(this.f21372C0, fU1, iE, fU1.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        j1(fU1, cVarU);
                    } else {
                        this.f21407g.a(fU1, cVarU);
                    }
                }
            }
            A();
        } else {
            A();
        }
        Z0();
        P1(false);
        this.f21372C0.f21464e = 2;
    }

    private void O() {
        M1();
        Y0();
        this.f21372C0.a(6);
        this.f21405e.j();
        this.f21372C0.f21465f = this.f21417m.getItemCount();
        this.f21372C0.f21463d = 0;
        if (this.f21404d != null && this.f21417m.canRestoreState()) {
            Parcelable parcelable = this.f21404d.f21549c;
            if (parcelable != null) {
                this.f21419n.k1(parcelable);
            }
            this.f21404d = null;
        }
        B b10 = this.f21372C0;
        b10.f21467h = false;
        this.f21419n.f1(this.f21403c, b10);
        B b11 = this.f21372C0;
        b11.f21466g = false;
        b11.f21470k = b11.f21470k && this.f21414k0 != null;
        b11.f21464e = 4;
        Z0();
        P1(false);
    }

    private boolean O1(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f21398V;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            androidx.core.widget.d.d(this.f21398V, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.f21410i0;
        if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.d.d(this.f21410i0, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.f21400W;
        if (edgeEffect3 != null && androidx.core.widget.d.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.d.d(this.f21400W, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.f21412j0;
        if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        androidx.core.widget.d.d(this.f21412j0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void P() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.f21372C0.a(4);
        M1();
        Y0();
        B b10 = this.f21372C0;
        b10.f21464e = 1;
        if (b10.f21470k) {
            int iG = this.f21406f.g() - 1;
            while (iG >= 0) {
                F fU0 = u0(this.f21406f.f(iG));
                if (fU0.shouldIgnore()) {
                    recyclerView2 = this;
                } else {
                    long jQ0 = this.q0(fU0);
                    m.c cVarT = this.f21414k0.t(this.f21372C0, fU0);
                    F fG = this.f21407g.g(jQ0);
                    if (fG == null || fG.shouldIgnore()) {
                        recyclerView2 = this;
                        recyclerView2.f21407g.d(fU0, cVarT);
                    } else {
                        boolean zH = this.f21407g.h(fG);
                        boolean zH2 = this.f21407g.h(fU0);
                        if (zH && fG == fU0) {
                            this.f21407g.d(fU0, cVarT);
                        } else {
                            m.c cVarN = this.f21407g.n(fG);
                            this.f21407g.d(fU0, cVarT);
                            m.c cVarM = this.f21407g.m(fU0);
                            if (cVarN == null) {
                                this.C0(jQ0, fU0, fG);
                            } else {
                                recyclerView2 = this;
                                recyclerView2.u(fG, fU0, cVarN, cVarM, zH, zH2);
                            }
                        }
                        recyclerView2 = this;
                    }
                }
                iG--;
                this = recyclerView2;
            }
            recyclerView = this;
            recyclerView.f21407g.o(recyclerView.f21399V0);
        } else {
            recyclerView = this;
        }
        recyclerView.f21419n.u1(recyclerView.f21403c);
        B b11 = recyclerView.f21372C0;
        b11.f21462c = b11.f21465f;
        recyclerView.f21377F = false;
        recyclerView.f21379G = false;
        b11.f21470k = false;
        b11.f21471l = false;
        recyclerView.f21419n.f21512h = false;
        ArrayList<F> arrayList = recyclerView.f21403c.f21541b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = recyclerView.f21419n;
        if (pVar.f21518n) {
            pVar.f21517m = 0;
            pVar.f21518n = false;
            recyclerView.f21403c.P();
        }
        recyclerView.f21419n.g1(recyclerView.f21372C0);
        recyclerView.Z0();
        recyclerView.P1(false);
        recyclerView.f21407g.f();
        int[] iArr = recyclerView.f21388L0;
        if (recyclerView.I(iArr[0], iArr[1])) {
            recyclerView.T(0, 0);
        }
        recyclerView.k1();
        recyclerView.w1();
    }

    private void Q0(int i10, int i11, MotionEvent motionEvent, int i12) {
        p pVar = this.f21419n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f21443z) {
            return;
        }
        int[] iArr = this.f21392P0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zV = pVar.v();
        boolean zW = this.f21419n.w();
        int i13 = zW ? (zV ? 1 : 0) | 2 : zV ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iM1 = i10 - m1(i10, height);
        int iN1 = i11 - n1(i11, width);
        N1(i13, i12);
        if (Q(zV ? iM1 : 0, zW ? iN1 : 0, this.f21392P0, this.f21390N0, i12)) {
            int[] iArr2 = this.f21392P0;
            iM1 -= iArr2[0];
            iN1 -= iArr2[1];
        }
        A1(zV ? iM1 : 0, zW ? iN1 : 0, motionEvent, i12);
        androidx.recyclerview.widget.k kVar = this.f21368A0;
        if (kVar != null && (iM1 != 0 || iN1 != 0)) {
            kVar.f(this, iM1, iN1);
        }
        Q1(i12);
    }

    private void S1() {
        this.f21444z0.f();
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.T1();
        }
    }

    private boolean W(MotionEvent motionEvent) {
        t tVar = this.f21429s;
        if (tVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return h0(motionEvent);
        }
        tVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f21429s = null;
        }
        return true;
    }

    private void b1(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f21418m0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f21418m0 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f21426q0 = x10;
            this.f21422o0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f21428r0 = y10;
            this.f21424p0 = y10;
        }
    }

    private boolean f1() {
        return this.f21414k0 != null && this.f21419n.U1();
    }

    private void g1() {
        boolean z10;
        if (this.f21377F) {
            this.f21405e.y();
            if (this.f21379G) {
                this.f21419n.a1(this);
            }
        }
        if (f1()) {
            this.f21405e.w();
        } else {
            this.f21405e.j();
        }
        boolean z11 = this.f21378F0 || this.f21380G0;
        this.f21372C0.f21470k = this.f21437w && this.f21414k0 != null && ((z10 = this.f21377F) || z11 || this.f21419n.f21512h) && (!z10 || this.f21417m.hasStableIds());
        B b10 = this.f21372C0;
        b10.f21471l = b10.f21470k && z11 && !this.f21377F && f1();
    }

    private p159m0.C getScrollingChildHelper() {
        if (this.f21389M0 == null) {
            this.f21389M0 = new p159m0.C(this);
        }
        return this.f21389M0;
    }

    private boolean h0(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f21427r.size();
        for (int i10 = 0; i10 < size; i10++) {
            t tVar = this.f21427r.get(i10);
            if (tVar.c(this, motionEvent) && action != 3) {
                this.f21429s = tVar;
                return true;
            }
        }
        return false;
    }

    private void i0(int[] iArr) {
        int iG = this.f21406f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iG; i12++) {
            F fU0 = u0(this.f21406f.f(i12));
            if (!fU0.shouldIgnore()) {
                int layoutPosition = fU0.getLayoutPosition();
                if (layoutPosition < i10) {
                    i10 = layoutPosition;
                }
                if (layoutPosition > i11) {
                    i11 = layoutPosition;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void i1(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                Z();
                androidx.core.widget.d.d(this.f21410i0, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                a0();
                androidx.core.widget.d.d(this.f21400W, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                X();
                androidx.core.widget.d.d(this.f21412j0, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            Q.b0(this);
        }
        Y();
        androidx.core.widget.d.d(this.f21398V, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            a0();
            androidx.core.widget.d.d(this.f21400W, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            X();
            androidx.core.widget.d.d(this.f21412j0, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        Q.b0(this);
    }

    static RecyclerView j0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewJ0 = j0(viewGroup.getChildAt(i10));
            if (recyclerViewJ0 != null) {
                return recyclerViewJ0;
            }
        }
        return null;
    }

    private View k0() {
        F fL0;
        B b10 = this.f21372C0;
        int i10 = b10.f21472m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iB = b10.b();
        for (int i11 = i10; i11 < iB; i11++) {
            F fL1 = l0(i11);
            if (fL1 == null) {
                break;
            }
            if (fL1.itemView.hasFocusable()) {
                return fL1.itemView;
            }
        }
        int iMin = Math.min(iB, i10);
        do {
            iMin--;
            if (iMin < 0 || (fL0 = l0(iMin)) == null) {
                return null;
            }
        } while (!fL0.itemView.hasFocusable());
        return fL0.itemView;
    }

    private void k1() {
        View viewFindViewById;
        if (!this.f21442y0 || this.f21417m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f21363d1 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f21406f.n(focusedChild)) {
                    return;
                }
            } else if (this.f21406f.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewK0 = null;
        F fM0 = (this.f21372C0.f21473n == -1 || !this.f21417m.hasStableIds()) ? null : m0(this.f21372C0.f21473n);
        if (fM0 != null && !this.f21406f.n(fM0.itemView) && fM0.itemView.hasFocusable()) {
            viewK0 = fM0.itemView;
        } else if (this.f21406f.g() > 0) {
            viewK0 = k0();
        }
        if (viewK0 != null) {
            int i10 = this.f21372C0.f21474o;
            if (i10 != -1 && (viewFindViewById = viewK0.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewK0 = viewFindViewById;
            }
            viewK0.requestFocus();
        }
    }

    private void l1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f21398V;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f21398V.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f21400W;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f21400W.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f21410i0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f21410i0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f21412j0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f21412j0.isFinished();
        }
        if (zIsFinished) {
            Q.b0(this);
        }
    }

    private int m1(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f21398V;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f21410i0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f21410i0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f21410i0, width, height);
                    if (androidx.core.widget.d.b(this.f21410i0) == 0.0f) {
                        this.f21410i0.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f21398V.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f21398V, -width, 1.0f - height);
                if (androidx.core.widget.d.b(this.f21398V) == 0.0f) {
                    this.f21398V.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private void n(F f10) {
        View view = f10.itemView;
        boolean z10 = view.getParent() == this;
        this.f21403c.O(t0(view));
        if (f10.isTmpDetached()) {
            this.f21406f.c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f21406f.k(view);
        } else {
            this.f21406f.b(view, true);
        }
    }

    private int n1(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f21400W;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f21412j0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f21412j0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f21412j0, height, 1.0f - width);
                    if (androidx.core.widget.d.b(this.f21412j0) == 0.0f) {
                        this.f21412j0.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f21400W.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f21400W, -height, width);
                if (androidx.core.widget.d.b(this.f21400W) == 0.0f) {
                    this.f21400W.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private void u(F f10, F f11, m.c cVar, m.c cVar2, boolean z10, boolean z11) {
        f10.setIsRecyclable(false);
        if (z10) {
            n(f10);
        }
        if (f10 != f11) {
            if (z11) {
                n(f11);
            }
            f10.mShadowedHolder = f11;
            n(f10);
            this.f21403c.O(f10);
            f11.setIsRecyclable(false);
            f11.mShadowingHolder = f10;
        }
        if (this.f21414k0.b(f10, f11, cVar, cVar2)) {
            e1();
        }
    }

    static F u0(View view) {
        if (view == null) {
            return null;
        }
        return ((q) view.getLayoutParams()).f21529a;
    }

    private void v1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f21411j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof q) {
            q qVar = (q) layoutParams;
            if (!qVar.f21531c) {
                Rect rect = qVar.f21530b;
                Rect rect2 = this.f21411j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f21411j);
            offsetRectIntoDescendantCoords(view, this.f21411j);
        }
        this.f21419n.B1(this, view, this.f21411j, !this.f21437w, view2 == null);
    }

    static void w0(View view, Rect rect) {
        q qVar = (q) view.getLayoutParams();
        Rect rect2 = qVar.f21530b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
    }

    private void w1() {
        B b10 = this.f21372C0;
        b10.f21473n = -1L;
        b10.f21472m = -1;
        b10.f21474o = -1;
    }

    private int x0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private void x1() {
        VelocityTracker velocityTracker = this.f21420n0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        Q1(0);
        l1();
    }

    private void y() {
        x1();
        setScrollState(0);
    }

    private String y0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void y1() {
        int absoluteAdapterPosition;
        View focusedChild = (this.f21442y0 && hasFocus() && this.f21417m != null) ? getFocusedChild() : null;
        F fG0 = focusedChild != null ? g0(focusedChild) : null;
        if (fG0 == null) {
            w1();
            return;
        }
        this.f21372C0.f21473n = this.f21417m.hasStableIds() ? fG0.getItemId() : -1L;
        B b10 = this.f21372C0;
        if (this.f21377F) {
            absoluteAdapterPosition = -1;
        } else {
            absoluteAdapterPosition = fG0.isRemoved() ? fG0.mOldPosition : fG0.getAbsoluteAdapterPosition();
        }
        b10.f21472m = absoluteAdapterPosition;
        this.f21372C0.f21474o = x0(fG0.itemView);
    }

    static void z(F f10) {
        WeakReference<RecyclerView> weakReference = f10.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == f10.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            f10.mNestedRecyclerView = null;
        }
    }

    void A() {
        int iJ = this.f21406f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fU0 = u0(this.f21406f.i(i10));
            if (!fU0.shouldIgnore()) {
                fU0.clearOldPosition();
            }
        }
        this.f21403c.d();
    }

    public o A0(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            return this.f21425q.get(i10);
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    boolean A1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        F();
        if (this.f21417m != null) {
            int[] iArr = this.f21392P0;
            iArr[0] = 0;
            iArr[1] = 0;
            B1(i10, i11, iArr);
            int[] iArr2 = this.f21392P0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f21425q.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f21392P0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        R(i13, i14, i15, i16, this.f21390N0, i12, iArr3);
        int[] iArr4 = this.f21392P0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f21426q0;
        int[] iArr5 = this.f21390N0;
        int i24 = iArr5[0];
        this.f21426q0 = i23 - i24;
        int i25 = this.f21428r0;
        int i26 = iArr5[1];
        this.f21428r0 = i25 - i26;
        int[] iArr6 = this.f21391O0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !p159m0.A.a(motionEvent, 8194)) {
                i1(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            B(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            T(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    void B(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f21398V;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f21398V.onRelease();
            zIsFinished = this.f21398V.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f21410i0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f21410i0.onRelease();
            zIsFinished |= this.f21410i0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f21400W;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f21400W.onRelease();
            zIsFinished |= this.f21400W.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f21412j0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f21412j0.onRelease();
            zIsFinished |= this.f21412j0.isFinished();
        }
        if (zIsFinished) {
            Q.b0(this);
        }
    }

    void B1(int i10, int i11, int[] iArr) {
        M1();
        Y0();
        p106i0.k.a("RV Scroll");
        c0(this.f21372C0);
        int iF1 = i10 != 0 ? this.f21419n.F1(i10, this.f21403c, this.f21372C0) : 0;
        int iH1 = i11 != 0 ? this.f21419n.H1(i11, this.f21403c, this.f21372C0) : 0;
        p106i0.k.b();
        u1();
        Z0();
        P1(false);
        if (iArr != null) {
            iArr[0] = iF1;
            iArr[1] = iH1;
        }
    }

    int C(int i10) {
        return D(i10, this.f21398V, this.f21410i0, getWidth());
    }

    public void C1(int i10) {
        if (this.f21443z) {
            return;
        }
        R1();
        p pVar = this.f21419n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.G1(i10);
            awakenScrollBars();
        }
    }

    public boolean D0() {
        return !this.f21437w || this.f21377F || this.f21405e.p();
    }

    int E(int i10) {
        return D(i10, this.f21400W, this.f21412j0, getHeight());
    }

    boolean E1(F f10, int i10) {
        if (!L0()) {
            Q.v0(f10.itemView, i10);
            return true;
        }
        f10.mPendingAccessibilityState = i10;
        this.f21393Q0.add(f10);
        return false;
    }

    void F() {
        if (!this.f21437w || this.f21377F) {
            p106i0.k.a("RV FullInvalidate");
            M();
            p106i0.k.b();
            return;
        }
        if (this.f21405e.p()) {
            if (!this.f21405e.o(4) || this.f21405e.o(11)) {
                if (this.f21405e.p()) {
                    p106i0.k.a("RV FullInvalidate");
                    M();
                    p106i0.k.b();
                    return;
                }
                return;
            }
            p106i0.k.a("RV PartialInvalidate");
            M1();
            Y0();
            this.f21405e.w();
            if (!this.f21441y) {
                if (E0()) {
                    M();
                } else {
                    this.f21405e.i();
                }
            }
            P1(true);
            Z0();
            p106i0.k.b();
        }
    }

    void F0() {
        this.f21405e = new C2393a(new C2392f());
    }

    boolean G1(AccessibilityEvent accessibilityEvent) {
        if (!L0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? p172n0.b.a(accessibilityEvent) : 0;
        this.f21369B |= iA != 0 ? iA : 0;
        return true;
    }

    void H(int i10, int i11) {
        setMeasuredDimension(p.y(i10, getPaddingLeft() + getPaddingRight(), Q.A(this)), p.y(i11, getPaddingTop() + getPaddingBottom(), Q.z(this)));
    }

    public void H1(int i10, int i11) {
        I1(i10, i11, null);
    }

    void I0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R$dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R$dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R$dimen.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + b0());
        }
    }

    public void I1(int i10, int i11, Interpolator interpolator) {
        J1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    void J(View view) {
        F fU0 = u0(view);
        W0(view);
        h hVar = this.f21417m;
        if (hVar != null && fU0 != null) {
            hVar.onViewAttachedToWindow(fU0);
        }
        List<r> list = this.f21375E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f21375E.get(size).d(view);
            }
        }
    }

    void J0() {
        this.f21412j0 = null;
        this.f21400W = null;
        this.f21410i0 = null;
        this.f21398V = null;
    }

    public void J1(int i10, int i11, Interpolator interpolator, int i12) {
        K1(i10, i11, interpolator, i12, false);
    }

    void K(View view) {
        F fU0 = u0(view);
        X0(view);
        h hVar = this.f21417m;
        if (hVar != null && fU0 != null) {
            hVar.onViewDetachedFromWindow(fU0);
        }
        List<r> list = this.f21375E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f21375E.get(size).b(view);
            }
        }
    }

    boolean K0() {
        AccessibilityManager accessibilityManager = this.f21373D;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    void K1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        p pVar = this.f21419n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f21443z) {
            return;
        }
        if (!pVar.v()) {
            i10 = 0;
        }
        if (!this.f21419n.w()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            N1(i13, 1);
        }
        this.f21444z0.e(i10, i11, i12, interpolator);
    }

    public boolean L0() {
        return this.f21381H > 0;
    }

    public void L1(int i10) {
        if (this.f21443z) {
            return;
        }
        p pVar = this.f21419n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.R1(this, this.f21372C0, i10);
        }
    }

    void M() {
        if (this.f21417m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f21419n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f21372C0.f21469j = false;
        boolean z10 = this.f21395S0 && !(this.f21396T0 == getWidth() && this.f21397U0 == getHeight());
        this.f21396T0 = 0;
        this.f21397U0 = 0;
        this.f21395S0 = false;
        if (this.f21372C0.f21464e == 1) {
            N();
            this.f21419n.I1(this);
            O();
        } else if (this.f21405e.q() || z10 || this.f21419n.v0() != getWidth() || this.f21419n.h0() != getHeight()) {
            this.f21419n.I1(this);
            O();
        } else {
            this.f21419n.I1(this);
        }
        P();
    }

    void M1() {
        int i10 = this.f21439x + 1;
        this.f21439x = i10;
        if (i10 != 1 || this.f21443z) {
            return;
        }
        this.f21441y = false;
    }

    void N0(int i10) {
        if (this.f21419n == null) {
            return;
        }
        setScrollState(2);
        this.f21419n.G1(i10);
        awakenScrollBars();
    }

    public boolean N1(int i10, int i11) {
        return getScrollingChildHelper().p(i10, i11);
    }

    void O0() {
        int iJ = this.f21406f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((q) this.f21406f.i(i10).getLayoutParams()).f21531c = true;
        }
        this.f21403c.s();
    }

    void P0() {
        int iJ = this.f21406f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fU0 = u0(this.f21406f.i(i10));
            if (fU0 != null && !fU0.shouldIgnore()) {
                fU0.addFlags(6);
            }
        }
        O0();
        this.f21403c.t();
    }

    void P1(boolean z10) {
        if (this.f21439x < 1) {
            this.f21439x = 1;
        }
        if (!z10 && !this.f21443z) {
            this.f21441y = false;
        }
        if (this.f21439x == 1) {
            if (z10 && this.f21441y && !this.f21443z && this.f21419n != null && this.f21417m != null) {
                M();
            }
            if (!this.f21443z) {
                this.f21441y = false;
            }
        }
        this.f21439x--;
    }

    public boolean Q(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    public void Q1(int i10) {
        getScrollingChildHelper().r(i10);
    }

    public final void R(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public void R0(int i10) {
        int iG = this.f21406f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f21406f.f(i11).offsetLeftAndRight(i10);
        }
    }

    public void R1() {
        setScrollState(0);
        S1();
    }

    void S(int i10) {
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.m1(i10);
        }
        c1(i10);
        u uVar = this.f21374D0;
        if (uVar != null) {
            uVar.a(this, i10);
        }
        List<u> list = this.f21376E0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f21376E0.get(size).a(this, i10);
            }
        }
    }

    public void S0(int i10) {
        int iG = this.f21406f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f21406f.f(i11).offsetTopAndBottom(i10);
        }
    }

    void T(int i10, int i11) {
        this.f21383I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        d1(i10, i11);
        u uVar = this.f21374D0;
        if (uVar != null) {
            uVar.b(this, i10, i11);
        }
        List<u> list = this.f21376E0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f21376E0.get(size).b(this, i10, i11);
            }
        }
        this.f21383I--;
    }

    void T0(int i10, int i11) {
        int iJ = this.f21406f.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            F fU0 = u0(this.f21406f.i(i12));
            if (fU0 != null && !fU0.shouldIgnore() && fU0.mPosition >= i10) {
                fU0.offsetPosition(i11, false);
                this.f21372C0.f21466g = true;
            }
        }
        this.f21403c.v(i10, i11);
        requestLayout();
    }

    void T1(int i10, int i11, Object obj) {
        int i12;
        int iJ = this.f21406f.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iJ; i14++) {
            View viewI = this.f21406f.i(i14);
            F fU0 = u0(viewI);
            if (fU0 != null && !fU0.shouldIgnore() && (i12 = fU0.mPosition) >= i10 && i12 < i13) {
                fU0.addFlags(2);
                fU0.addChangePayload(obj);
                ((q) viewI.getLayoutParams()).f21531c = true;
            }
        }
        this.f21403c.R(i10, i11);
    }

    void U0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ = this.f21406f.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iJ; i16++) {
            F fU0 = u0(this.f21406f.i(i16));
            if (fU0 != null && (i15 = fU0.mPosition) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    fU0.offsetPosition(i11 - i10, false);
                } else {
                    fU0.offsetPosition(i14, false);
                }
                this.f21372C0.f21466g = true;
            }
        }
        this.f21403c.w(i10, i11);
        requestLayout();
    }

    void V() {
        int i10;
        for (int size = this.f21393Q0.size() - 1; size >= 0; size--) {
            F f10 = this.f21393Q0.get(size);
            if (f10.itemView.getParent() == this && !f10.shouldIgnore() && (i10 = f10.mPendingAccessibilityState) != -1) {
                Q.v0(f10.itemView, i10);
                f10.mPendingAccessibilityState = -1;
            }
        }
        this.f21393Q0.clear();
    }

    void V0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iJ = this.f21406f.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            F fU0 = u0(this.f21406f.i(i13));
            if (fU0 != null && !fU0.shouldIgnore()) {
                int i14 = fU0.mPosition;
                if (i14 >= i12) {
                    fU0.offsetPosition(-i11, z10);
                    this.f21372C0.f21466g = true;
                } else if (i14 >= i10) {
                    fU0.flagRemovedAndOffsetPosition(i10 - 1, -i11, z10);
                    this.f21372C0.f21466g = true;
                }
            }
        }
        this.f21403c.x(i10, i11, z10);
        requestLayout();
    }

    void X() {
        if (this.f21412j0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f21385J.a(this, 3);
        this.f21412j0 = edgeEffectA;
        if (this.f21408h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void Y() {
        if (this.f21398V != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f21385J.a(this, 0);
        this.f21398V = edgeEffectA;
        if (this.f21408h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Y0() {
        this.f21381H++;
    }

    void Z() {
        if (this.f21410i0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f21385J.a(this, 2);
        this.f21410i0 = edgeEffectA;
        if (this.f21408h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Z0() {
        a1(true);
    }

    void a0() {
        if (this.f21400W != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f21385J.a(this, 1);
        this.f21400W = edgeEffectA;
        if (this.f21408h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void a1(boolean z10) {
        int i10 = this.f21381H - 1;
        this.f21381H = i10;
        if (i10 < 1) {
            this.f21381H = 0;
            if (z10) {
                L();
                V();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        p pVar = this.f21419n;
        if (pVar == null || !pVar.N0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    String b0() {
        return " " + super.toString() + ", adapter:" + this.f21417m + ", layout:" + this.f21419n + ", context:" + getContext();
    }

    final void c0(B b10) {
        if (getScrollState() != 2) {
            b10.f21475p = 0;
            b10.f21476q = 0;
        } else {
            OverScroller overScroller = this.f21444z0.f21479c;
            b10.f21475p = overScroller.getFinalX() - overScroller.getCurrX();
            b10.f21476q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof q) && this.f21419n.x((q) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        p pVar = this.f21419n;
        if (pVar != null && pVar.v()) {
            return this.f21419n.B(this.f21372C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        p pVar = this.f21419n;
        if (pVar != null && pVar.v()) {
            return this.f21419n.C(this.f21372C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        p pVar = this.f21419n;
        if (pVar != null && pVar.v()) {
            return this.f21419n.D(this.f21372C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        p pVar = this.f21419n;
        if (pVar != null && pVar.w()) {
            return this.f21419n.E(this.f21372C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        p pVar = this.f21419n;
        if (pVar != null && pVar.w()) {
            return this.f21419n.F(this.f21372C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        p pVar = this.f21419n;
        if (pVar != null && pVar.w()) {
            return this.f21419n.G(this.f21372C0);
        }
        return 0;
    }

    public View d0(float f10, float f11) {
        for (int iG = this.f21406f.g() - 1; iG >= 0; iG--) {
            View viewF = this.f21406f.f(iG);
            float translationX = viewF.getTranslationX();
            float translationY = viewF.getTranslationY();
            if (f10 >= viewF.getLeft() + translationX && f10 <= viewF.getRight() + translationX && f11 >= viewF.getTop() + translationY && f11 <= viewF.getBottom() + translationY) {
                return viewF;
            }
        }
        return null;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f21425q.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            this.f21425q.get(i10).onDrawOver(canvas, this, this.f21372C0);
        }
        EdgeEffect edgeEffect = this.f21398V;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f21408h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f21398V;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f21400W;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f21408h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f21400W;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f21410i0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f21408h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f21410i0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f21412j0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f21408h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f21412j0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f21414k0 == null || this.f21425q.size() <= 0 || !this.f21414k0.p()) ? z10 : true) {
            Q.b0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    void e1() {
        if (this.f21384I0 || !this.f21431t) {
            return;
        }
        Q.c0(this, this.f21394R0);
        this.f21384I0 = true;
    }

    public View f0(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewR0;
        boolean z10;
        View viewY0 = this.f21419n.Y0(view, i10);
        if (viewY0 != null) {
            return viewY0;
        }
        boolean z11 = (this.f21417m == null || this.f21419n == null || L0() || this.f21443z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.f21419n.w()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (f21362c1) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f21419n.v()) {
                int i12 = (this.f21419n.k0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (f21362c1) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                F();
                if (f0(view) == null) {
                    return null;
                }
                M1();
                this.f21419n.R0(view, i10, this.f21403c, this.f21372C0);
                P1(false);
            }
            viewR0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                F();
                if (f0(view) == null) {
                    return null;
                }
                M1();
                viewR0 = this.f21419n.R0(view, i10, this.f21403c, this.f21372C0);
                P1(false);
            } else {
                viewR0 = viewFindNextFocus;
            }
        }
        if (viewR0 == null || viewR0.hasFocusable()) {
            return M0(view, viewR0, i10) ? viewR0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        v1(viewR0, null);
        return view;
    }

    void g(int i10, int i11) {
        if (i10 < 0) {
            Y();
            if (this.f21398V.isFinished()) {
                this.f21398V.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            Z();
            if (this.f21410i0.isFinished()) {
                this.f21410i0.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            a0();
            if (this.f21400W.isFinished()) {
                this.f21400W.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            X();
            if (this.f21412j0.isFinished()) {
                this.f21412j0.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        Q.b0(this);
    }

    public F g0(View view) {
        View viewF0 = f0(view);
        if (viewF0 == null) {
            return null;
        }
        return t0(viewF0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.f21419n;
        if (pVar != null) {
            return pVar.O();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + b0());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.f21419n;
        if (pVar != null) {
            return pVar.P(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + b0());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f21417m;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.f21419n;
        return pVar != null ? pVar.R() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        k kVar = this.f21387K0;
        return kVar == null ? super.getChildDrawingOrder(i10, i11) : kVar.a(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f21408h;
    }

    public androidx.recyclerview.widget.v getCompatAccessibilityDelegate() {
        return this.f21386J0;
    }

    public l getEdgeEffectFactory() {
        return this.f21385J;
    }

    public m getItemAnimator() {
        return this.f21414k0;
    }

    public int getItemDecorationCount() {
        return this.f21425q.size();
    }

    public p getLayoutManager() {
        return this.f21419n;
    }

    public int getMaxFlingVelocity() {
        return this.f21436v0;
    }

    public int getMinFlingVelocity() {
        return this.f21434u0;
    }

    long getNanoTime() {
        if (f21361b1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public s getOnFlingListener() {
        return this.f21432t0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f21442y0;
    }

    public v getRecycledViewPool() {
        return this.f21403c.i();
    }

    public int getScrollState() {
        return this.f21416l0;
    }

    void h1(boolean z10) {
        this.f21379G = z10 | this.f21379G;
        this.f21377F = true;
        P0();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f21431t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f21443z;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    void j1(F f10, m.c cVar) {
        f10.setFlags(0, 8192);
        if (this.f21372C0.f21468i && f10.isUpdated() && !f10.isRemoved() && !f10.shouldIgnore()) {
            this.f21407g.c(q0(f10), f10);
        }
        this.f21407g.e(f10, cVar);
    }

    public F l0(int i10) {
        F f10 = null;
        if (this.f21377F) {
            return null;
        }
        int iJ = this.f21406f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            F fU0 = u0(this.f21406f.i(i11));
            if (fU0 != null && !fU0.isRemoved() && p0(fU0) == i10) {
                if (!this.f21406f.n(fU0.itemView)) {
                    return fU0;
                }
                f10 = fU0;
            }
        }
        return f10;
    }

    public F m0(long j10) {
        h hVar = this.f21417m;
        F f10 = null;
        if (hVar != null && hVar.hasStableIds()) {
            int iJ = this.f21406f.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                F fU0 = u0(this.f21406f.i(i10));
                if (fU0 != null && !fU0.isRemoved() && fU0.getItemId() == j10) {
                    if (!this.f21406f.n(fU0.itemView)) {
                        return fU0;
                    }
                    f10 = fU0;
                }
            }
        }
        return f10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    F n0(int i10, boolean z10) {
        int iJ = this.f21406f.j();
        F f10 = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            F fU0 = u0(this.f21406f.i(i11));
            if (fU0 != null && !fU0.isRemoved()) {
                if (z10) {
                    if (fU0.mPosition != i10) {
                        continue;
                    } else {
                        if (this.f21406f.n(fU0.itemView)) {
                            return fU0;
                        }
                        f10 = fU0;
                    }
                } else if (fU0.getLayoutPosition() != i10) {
                    continue;
                } else {
                    if (this.f21406f.n(fU0.itemView)) {
                        return fU0;
                    }
                    f10 = fU0;
                }
            }
        }
        return f10;
    }

    public void o(o oVar) {
        p(oVar, -1);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public boolean o0(int i10, int i11) {
        int iMax;
        int i12;
        p pVar = this.f21419n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f21443z) {
            return false;
        }
        int iV = pVar.v();
        boolean zW = this.f21419n.w();
        if (iV == 0 || Math.abs(i10) < this.f21434u0) {
            i10 = 0;
        }
        if (!zW || Math.abs(i11) < this.f21434u0) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f21398V;
            if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f21410i0;
                if (edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (F1(this.f21410i0, i10, getWidth())) {
                    this.f21410i0.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i13 = -i10;
                if (F1(this.f21398V, i13, getWidth())) {
                    this.f21398V.onAbsorb(i13);
                    i10 = 0;
                }
            }
            iMax = i10;
            i10 = 0;
        }
        if (i11 == 0) {
            i12 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f21400W;
            if (edgeEffect3 == null || androidx.core.widget.d.b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f21412j0;
                if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f) {
                    i12 = i11;
                    i11 = 0;
                } else if (F1(this.f21412j0, i11, getHeight())) {
                    this.f21412j0.onAbsorb(i11);
                    i11 = 0;
                }
            } else {
                int i14 = -i11;
                if (F1(this.f21400W, i14, getHeight())) {
                    this.f21400W.onAbsorb(i14);
                    i11 = 0;
                }
            }
            i12 = 0;
        }
        if (iMax != 0 || i11 != 0) {
            int i15 = this.f21436v0;
            iMax = Math.max(-i15, Math.min(iMax, i15));
            int i16 = this.f21436v0;
            i11 = Math.max(-i16, Math.min(i11, i16));
            this.f21444z0.b(iMax, i11);
        }
        if (i10 == 0 && i12 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i12;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iV != 0 || zW;
            dispatchNestedFling(f10, f11, z10);
            s sVar = this.f21432t0;
            if (sVar != null && sVar.a(i10, i12)) {
                return true;
            }
            if (z10) {
                if (zW) {
                    iV = (iV == true ? 1 : 0) | 2;
                }
                N1(iV, 1);
                int i17 = this.f21436v0;
                int iMax2 = Math.max(-i17, Math.min(i10, i17));
                int i18 = this.f21436v0;
                this.f21444z0.b(iMax2, Math.max(-i18, Math.min(i12, i18)));
                return true;
            }
        }
        return false;
    }

    void o1() {
        m mVar = this.f21414k0;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.t1(this.f21403c);
            this.f21419n.u1(this.f21403c);
        }
        this.f21403c.c();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f21381H = 0;
        this.f21431t = true;
        this.f21437w = this.f21437w && !isLayoutRequested();
        this.f21403c.z();
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.K(this);
        }
        this.f21384I0 = false;
        if (f21361b1) {
            ThreadLocal<androidx.recyclerview.widget.k> threadLocal = androidx.recyclerview.widget.k.f21770e;
            androidx.recyclerview.widget.k kVar = threadLocal.get();
            this.f21368A0 = kVar;
            if (kVar == null) {
                this.f21368A0 = new androidx.recyclerview.widget.k();
                Display displayS = Q.s(this);
                if (isInEditMode() || displayS == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayS.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.k kVar2 = this.f21368A0;
                kVar2.f21774c = (long) (1.0E9f / refreshRate);
                threadLocal.set(kVar2);
            }
            this.f21368A0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.k kVar;
        super.onDetachedFromWindow();
        m mVar = this.f21414k0;
        if (mVar != null) {
            mVar.k();
        }
        R1();
        this.f21431t = false;
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.L(this, this.f21403c);
        }
        this.f21393Q0.clear();
        removeCallbacks(this.f21394R0);
        this.f21407g.j();
        this.f21403c.A();
        p223r0.a.b(this);
        if (!f21361b1 || (kVar = this.f21368A0) == null) {
            return;
        }
        kVar.j(this);
        this.f21368A0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f21425q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21425q.get(i10).onDraw(canvas, this, this.f21372C0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f21419n != null && !this.f21443z && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f21419n.w() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f21419n.v() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f21419n.w()) {
                    f10 = -axisValue2;
                } else if (this.f21419n.v()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                Q0((int) (axisValue * this.f21438w0), (int) (f10 * this.f21440x0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f21443z) {
            return false;
        }
        this.f21429s = null;
        if (h0(motionEvent)) {
            y();
            return true;
        }
        p pVar = this.f21419n;
        if (pVar == null) {
            return false;
        }
        boolean zV = pVar.v();
        boolean zW = this.f21419n.w();
        if (this.f21420n0 == null) {
            this.f21420n0 = VelocityTracker.obtain();
        }
        this.f21420n0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f21367A) {
                this.f21367A = false;
            }
            this.f21418m0 = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f21426q0 = x10;
            this.f21422o0 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f21428r0 = y10;
            this.f21424p0 = y10;
            if (O1(motionEvent) || this.f21416l0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                Q1(1);
            }
            int[] iArr = this.f21391O0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zV;
            if (zW) {
                i10 = (zV ? 1 : 0) | 2;
            }
            N1(i10, 0);
        } else if (actionMasked == 1) {
            this.f21420n0.clear();
            Q1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f21418m0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f21418m0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f21416l0 != 1) {
                int i11 = x11 - this.f21422o0;
                int i12 = y11 - this.f21424p0;
                if (!zV || Math.abs(i11) <= this.f21430s0) {
                    z10 = false;
                } else {
                    this.f21426q0 = x11;
                    z10 = true;
                }
                if (zW && Math.abs(i12) > this.f21430s0) {
                    this.f21428r0 = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            y();
        } else if (actionMasked == 5) {
            this.f21418m0 = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f21426q0 = x12;
            this.f21422o0 = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f21428r0 = y12;
            this.f21424p0 = y12;
        } else if (actionMasked == 6) {
            b1(motionEvent);
        }
        return this.f21416l0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        p106i0.k.a("RV OnLayout");
        M();
        p106i0.k.b();
        this.f21437w = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        p pVar = this.f21419n;
        if (pVar == null) {
            H(i10, i11);
            return;
        }
        boolean z10 = false;
        if (pVar.z0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f21419n.h1(this.f21403c, this.f21372C0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f21395S0 = z10;
            if (z10 || this.f21417m == null) {
                return;
            }
            if (this.f21372C0.f21464e == 1) {
                N();
            }
            this.f21419n.J1(i10, i11);
            this.f21372C0.f21469j = true;
            O();
            this.f21419n.M1(i10, i11);
            if (this.f21419n.P1()) {
                this.f21419n.J1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f21372C0.f21469j = true;
                O();
                this.f21419n.M1(i10, i11);
            }
            this.f21396T0 = getMeasuredWidth();
            this.f21397U0 = getMeasuredHeight();
            return;
        }
        if (this.f21433u) {
            this.f21419n.h1(this.f21403c, this.f21372C0, i10, i11);
            return;
        }
        if (this.f21371C) {
            M1();
            Y0();
            g1();
            Z0();
            B b10 = this.f21372C0;
            if (b10.f21471l) {
                b10.f21467h = true;
            } else {
                this.f21405e.j();
                this.f21372C0.f21467h = false;
            }
            this.f21371C = false;
            P1(false);
        } else if (this.f21372C0.f21471l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f21417m;
        if (hVar != null) {
            this.f21372C0.f21465f = hVar.getItemCount();
        } else {
            this.f21372C0.f21465f = 0;
        }
        M1();
        this.f21419n.h1(this.f21403c, this.f21372C0, i10, i11);
        P1(false);
        this.f21372C0.f21467h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (L0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        this.f21404d = zVar;
        super.onRestoreInstanceState(zVar.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        z zVar2 = this.f21404d;
        if (zVar2 != null) {
            zVar.b(zVar2);
            return zVar;
        }
        p pVar = this.f21419n;
        if (pVar != null) {
            zVar.f21549c = pVar.l1();
            return zVar;
        }
        zVar.f21549c = null;
        return zVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        J0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v45 int) = (r1v25 int), (r1v49 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        boolean z10;
        if (this.f21443z || this.f21367A) {
            return false;
        }
        if (W(motionEvent)) {
            y();
            return true;
        }
        p pVar = this.f21419n;
        if (pVar == null) {
            return false;
        }
        boolean zV = pVar.v();
        boolean zW = this.f21419n.w();
        if (this.f21420n0 == null) {
            this.f21420n0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f21391O0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f21391O0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f21420n0.addMovement(motionEventObtain);
                this.f21420n0.computeCurrentVelocity(1000, this.f21436v0);
                float f10 = zV ? -this.f21420n0.getXVelocity(this.f21418m0) : 0.0f;
                float f11 = zW ? -this.f21420n0.getYVelocity(this.f21418m0) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !o0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                x1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f21418m0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f21418m0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f21426q0 - x10;
                int iMax2 = this.f21428r0 - y10;
                if (this.f21416l0 != 1) {
                    if (zV) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f21430s0) : Math.min(0, iMax + this.f21430s0);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zW) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f21430s0) : Math.min(0, iMax2 + this.f21430s0);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.f21416l0 == 1) {
                    int[] iArr3 = this.f21392P0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iM1 = iMax - m1(iMax, motionEvent.getY());
                    int iN1 = iMax2 - n1(iMax2, motionEvent.getX());
                    if (Q(zV ? iM1 : 0, zW ? iN1 : 0, this.f21392P0, this.f21390N0, 0)) {
                        int[] iArr4 = this.f21392P0;
                        iM1 -= iArr4[0];
                        iN1 -= iArr4[1];
                        int[] iArr5 = this.f21391O0;
                        int i11 = iArr5[0];
                        int[] iArr6 = this.f21390N0;
                        iArr5[0] = i11 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f21390N0;
                    this.f21426q0 = x10 - iArr7[0];
                    this.f21428r0 = y10 - iArr7[1];
                    if (A1(zV ? iM1 : 0, zW ? iN1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.k kVar = this.f21368A0;
                    if (kVar != null && (iM1 != 0 || iN1 != 0)) {
                        kVar.f(this, iM1, iN1);
                    }
                }
            } else if (actionMasked == 3) {
                y();
            } else if (actionMasked == 5) {
                this.f21418m0 = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f21426q0 = x11;
                this.f21422o0 = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f21428r0 = y11;
                this.f21424p0 = y11;
            } else if (actionMasked == 6) {
                b1(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f21418m0 = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f21426q0 = x12;
        this.f21422o0 = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f21428r0 = y12;
        this.f21424p0 = y12;
        if (zW) {
            i10 = zV;
            i10 = (zV ? 1 : 0) | 2;
        }
        i10 = zV;
        N1(i10, 0);
        this.f21420n0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void p(o oVar, int i10) {
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.r("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f21425q.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f21425q.add(oVar);
        } else {
            this.f21425q.add(i10, oVar);
        }
        O0();
        requestLayout();
    }

    int p0(F f10) {
        if (f10.hasAnyOfTheFlags(524) || !f10.isBound()) {
            return -1;
        }
        return this.f21405e.e(f10.mPosition);
    }

    boolean p1(View view) {
        M1();
        boolean zR = this.f21406f.r(view);
        if (zR) {
            F fU0 = u0(view);
            this.f21403c.O(fU0);
            this.f21403c.H(fU0);
        }
        P1(!zR);
        return zR;
    }

    public void q(r rVar) {
        if (this.f21375E == null) {
            this.f21375E = new ArrayList();
        }
        this.f21375E.add(rVar);
    }

    long q0(F f10) {
        return this.f21417m.hasStableIds() ? f10.getItemId() : f10.mPosition;
    }

    public void q1(o oVar) {
        p pVar = this.f21419n;
        if (pVar != null) {
            pVar.r("Cannot remove item decoration during a scroll  or layout");
        }
        this.f21425q.remove(oVar);
        if (this.f21425q.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        O0();
        requestLayout();
    }

    public void r(t tVar) {
        this.f21427r.add(tVar);
    }

    public int r0(View view) {
        F fU0 = u0(view);
        if (fU0 != null) {
            return fU0.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public void r1(r rVar) {
        List<r> list = this.f21375E;
        if (list == null) {
            return;
        }
        list.remove(rVar);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        F fU0 = u0(view);
        if (fU0 != null) {
            if (fU0.isTmpDetached()) {
                fU0.clearTmpDetachFlag();
            } else if (!fU0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + fU0 + b0());
            }
        }
        view.clearAnimation();
        K(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f21419n.j1(this, this.f21372C0, view, view2) && view2 != null) {
            v1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f21419n.A1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f21427r.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21427r.get(i10).e(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f21439x != 0 || this.f21443z) {
            this.f21441y = true;
        } else {
            super.requestLayout();
        }
    }

    public void s(u uVar) {
        if (this.f21376E0 == null) {
            this.f21376E0 = new ArrayList();
        }
        this.f21376E0.add(uVar);
    }

    public int s0(View view) {
        F fU0 = u0(view);
        if (fU0 != null) {
            return fU0.getLayoutPosition();
        }
        return -1;
    }

    public void s1(t tVar) {
        this.f21427r.remove(tVar);
        if (this.f21429s == tVar) {
            this.f21429s = null;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        p pVar = this.f21419n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f21443z) {
            return;
        }
        boolean zV = pVar.v();
        boolean zW = this.f21419n.w();
        if (zV || zW) {
            if (!zV) {
                i10 = 0;
            }
            if (!zW) {
                i11 = 0;
            }
            A1(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (G1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.v vVar) {
        this.f21386J0 = vVar;
        Q.k0(this, vVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        D1(hVar, false, true);
        h1(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar == this.f21387K0) {
            return;
        }
        this.f21387K0 = kVar;
        setChildrenDrawingOrderEnabled(kVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f21408h) {
            J0();
        }
        this.f21408h = z10;
        super.setClipToPadding(z10);
        if (this.f21437w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        p146l0.h.g(lVar);
        this.f21385J = lVar;
        J0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f21433u = z10;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.f21414k0;
        if (mVar2 != null) {
            mVar2.k();
            this.f21414k0.w(null);
        }
        this.f21414k0 = mVar;
        if (mVar != null) {
            mVar.w(this.f21382H0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f21403c.L(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(p pVar) {
        if (pVar == this.f21419n) {
            return;
        }
        R1();
        if (this.f21419n != null) {
            m mVar = this.f21414k0;
            if (mVar != null) {
                mVar.k();
            }
            this.f21419n.t1(this.f21403c);
            this.f21419n.u1(this.f21403c);
            this.f21403c.c();
            if (this.f21431t) {
                this.f21419n.L(this, this.f21403c);
            }
            this.f21419n.N1(null);
            this.f21419n = null;
        } else {
            this.f21403c.c();
        }
        this.f21406f.o();
        this.f21419n = pVar;
        if (pVar != null) {
            if (pVar.f21506b != null) {
                throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.f21506b.b0());
            }
            pVar.N1(this);
            if (this.f21431t) {
                this.f21419n.K(this);
            }
        }
        this.f21403c.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m(z10);
    }

    public void setOnFlingListener(s sVar) {
        this.f21432t0 = sVar;
    }

    @Deprecated
    public void setOnScrollListener(u uVar) {
        this.f21374D0 = uVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f21442y0 = z10;
    }

    public void setRecycledViewPool(v vVar) {
        this.f21403c.J(vVar);
    }

    @Deprecated
    public void setRecyclerListener(x xVar) {
        this.f21421o = xVar;
    }

    void setScrollState(int i10) {
        if (i10 == this.f21416l0) {
            return;
        }
        this.f21416l0 = i10;
        if (i10 != 2) {
            S1();
        }
        S(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f21430s0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f21430s0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d10) {
        this.f21403c.K(d10);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f21443z) {
            w("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f21443z = true;
                this.f21367A = true;
                R1();
                return;
            }
            this.f21443z = false;
            if (this.f21441y && this.f21419n != null && this.f21417m != null) {
                requestLayout();
            }
            this.f21441y = false;
        }
    }

    void t(F f10, m.c cVar, m.c cVar2) {
        f10.setIsRecyclable(false);
        if (this.f21414k0.a(f10, cVar, cVar2)) {
            e1();
        }
    }

    public F t0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return u0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public void t1(u uVar) {
        List<u> list = this.f21376E0;
        if (list != null) {
            list.remove(uVar);
        }
    }

    void u1() {
        F f10;
        int iG = this.f21406f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            View viewF = this.f21406f.f(i10);
            F fT0 = t0(viewF);
            if (fT0 != null && (f10 = fT0.mShadowingHolder) != null) {
                View view = f10.itemView;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    void v(F f10, m.c cVar, m.c cVar2) {
        n(f10);
        f10.setIsRecyclable(false);
        if (this.f21414k0.c(f10, cVar, cVar2)) {
            e1();
        }
    }

    public void v0(View view, Rect rect) {
        w0(view, rect);
    }

    void w(String str) {
        if (L0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + b0());
        }
        if (this.f21383I > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + b0()));
        }
    }

    boolean x(F f10) {
        m mVar = this.f21414k0;
        return mVar == null || mVar.g(f10, f10.getUnmodifiedPayloads());
    }

    Rect z0(View view) {
        q qVar = (q) view.getLayoutParams();
        if (!qVar.f21531c) {
            return qVar.f21530b;
        }
        if (this.f21372C0.e() && (qVar.b() || qVar.d())) {
            return qVar.f21530b;
        }
        Rect rect = qVar.f21530b;
        rect.set(0, 0, 0, 0);
        int size = this.f21425q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21411j.set(0, 0, 0, 0);
            this.f21425q.get(i10).getItemOffsets(this.f21411j, view, this, this.f21372C0);
            int i11 = rect.left;
            Rect rect2 = this.f21411j;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        qVar.f21531c = false;
        return rect;
    }

    void z1() {
        int iJ = this.f21406f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fU0 = u0(this.f21406f.i(i10));
            if (!fU0.shouldIgnore()) {
                fU0.saveOldPosition();
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21402b = new y();
        this.f21403c = new w();
        this.f21407g = new androidx.recyclerview.widget.A();
        this.f21409i = new RunnableC2387a();
        this.f21411j = new Rect();
        this.f21413k = new Rect();
        this.f21415l = new RectF();
        this.f21423p = new ArrayList();
        this.f21425q = new ArrayList<>();
        this.f21427r = new ArrayList<>();
        this.f21439x = 0;
        this.f21377F = false;
        this.f21379G = false;
        this.f21381H = 0;
        this.f21383I = 0;
        this.f21385J = f21366g1;
        this.f21414k0 = new androidx.recyclerview.widget.g();
        this.f21416l0 = 0;
        this.f21418m0 = -1;
        this.f21438w0 = Float.MIN_VALUE;
        this.f21440x0 = Float.MIN_VALUE;
        this.f21442y0 = true;
        this.f21444z0 = new E();
        this.f21370B0 = f21361b1 ? new androidx.recyclerview.widget.k.b() : null;
        this.f21372C0 = new B();
        this.f21378F0 = false;
        this.f21380G0 = false;
        this.f21382H0 = new n();
        this.f21384I0 = false;
        this.f21388L0 = new int[2];
        this.f21390N0 = new int[2];
        this.f21391O0 = new int[2];
        this.f21392P0 = new int[2];
        this.f21393Q0 = new ArrayList();
        this.f21394R0 = new RunnableC2388b();
        this.f21396T0 = 0;
        this.f21397U0 = 0;
        this.f21399V0 = new C2390d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f21430s0 = viewConfiguration.getScaledTouchSlop();
        this.f21438w0 = U.e(viewConfiguration, context);
        this.f21440x0 = U.h(viewConfiguration, context);
        this.f21434u0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f21436v0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f21401a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f21414k0.w(this.f21382H0);
        F0();
        H0();
        G0();
        if (Q.w(this) == 0) {
            Q.v0(this, 1);
        }
        this.f21373D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.v(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i10, 0);
        Q.i0(this, context, R$styleable.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f21408h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_android_clipToPadding, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_fastScrollEnabled, false);
        this.f21435v = z10;
        if (z10) {
            I0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        G(context, string, attributeSet, i10, 0);
        int[] iArr = f21356W0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        Q.i0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        p223r0.a.d(this, true);
    }

    public static class z extends p236s0.a {
        public static final Parcelable.Creator<z> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f21549c;

        class a implements Parcelable.ClassLoaderCreator<z> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel) {
                return new z(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new z(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public z[] newArray(int i10) {
                return new z[i10];
            }
        }

        z(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21549c = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        void b(z zVar) {
            this.f21549c = zVar.f21549c;
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f21549c, 0);
        }

        z(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        F f21529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f21530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f21531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f21532d;

        public q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21530b = new Rect();
            this.f21531c = true;
            this.f21532d = false;
        }

        public int a() {
            return this.f21529a.getLayoutPosition();
        }

        public boolean b() {
            return this.f21529a.isUpdated();
        }

        public boolean c() {
            return this.f21529a.isRemoved();
        }

        public boolean d() {
            return this.f21529a.isInvalid();
        }

        public q(int i10, int i11) {
            super(i10, i11);
            this.f21530b = new Rect();
            this.f21531c = true;
            this.f21532d = false;
        }

        public q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21530b = new Rect();
            this.f21531c = true;
            this.f21532d = false;
        }

        public q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21530b = new Rect();
            this.f21531c = true;
            this.f21532d = false;
        }

        public q(q qVar) {
            super((ViewGroup.LayoutParams) qVar);
            this.f21530b = new Rect();
            this.f21531c = true;
            this.f21532d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f21419n;
        if (pVar != null) {
            return pVar.Q(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + b0());
    }

    public static abstract class j {
        public void c(int i10, int i11, Object obj) {
            b(i10, i11);
        }

        public void a() {
        }

        public void b(int i10, int i11) {
        }

        public void d(int i10, int i11) {
        }

        public void f(int i10, int i11) {
        }

        public void e(int i10, int i11, int i12) {
        }
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f21494a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<a> f21495b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21496c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f21497d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f21498e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f21499f = 250;

        public interface a {
            void a();
        }

        interface b {
            void a(F f10);
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f21500a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f21501b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f21502c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f21503d;

            public c a(F f10) {
                return b(f10, 0);
            }

            public c b(F f10, int i10) {
                View view = f10.itemView;
                this.f21500a = view.getLeft();
                this.f21501b = view.getTop();
                this.f21502c = view.getRight();
                this.f21503d = view.getBottom();
                return this;
            }
        }

        static int e(F f10) {
            int i10 = f10.mFlags;
            int i11 = i10 & 14;
            if (f10.isInvalid()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int oldPosition = f10.getOldPosition();
                int absoluteAdapterPosition = f10.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i11 | 2048;
                }
            }
            return i11;
        }

        public abstract boolean a(F f10, c cVar, c cVar2);

        public abstract boolean b(F f10, F f11, c cVar, c cVar2);

        public abstract boolean c(F f10, c cVar, c cVar2);

        public abstract boolean d(F f10, c cVar, c cVar2);

        public abstract boolean f(F f10);

        public boolean g(F f10, List<Object> list) {
            return f(f10);
        }

        public final void h(F f10) {
            s(f10);
            b bVar = this.f21494a;
            if (bVar != null) {
                bVar.a(f10);
            }
        }

        public final void i() {
            int size = this.f21495b.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f21495b.get(i10).a();
            }
            this.f21495b.clear();
        }

        public abstract void j(F f10);

        public abstract void k();

        public long l() {
            return this.f21496c;
        }

        public long m() {
            return this.f21499f;
        }

        public long n() {
            return this.f21498e;
        }

        public long o() {
            return this.f21497d;
        }

        public abstract boolean p();

        public final boolean q(a aVar) {
            boolean zP = p();
            if (aVar != null) {
                if (!zP) {
                    aVar.a();
                    return zP;
                }
                this.f21495b.add(aVar);
            }
            return zP;
        }

        public c r() {
            return new c();
        }

        public c t(B b10, F f10) {
            return r().a(f10);
        }

        public c u(B b10, F f10, int i10, List<Object> list) {
            return r().a(f10);
        }

        public abstract void v();

        void w(b bVar) {
            this.f21494a = bVar;
        }

        public void s(F f10) {
        }
    }

    public static abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f21505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f21506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.z.b f21507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.z.b f21508d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.z f21509e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.z f21510f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        A f21511g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f21512h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f21513i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f21514j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f21515k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f21516l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f21517m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f21518n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f21519o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f21520p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f21521q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f21522r;

        class a implements androidx.recyclerview.widget.z.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.z.b
            public View a(int i10) {
                return p.this.T(i10);
            }

            @Override // androidx.recyclerview.widget.z.b
            public int b(View view) {
                return p.this.b0(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.z.b
            public int c() {
                return p.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.z.b
            public int d() {
                return p.this.v0() - p.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.z.b
            public int e(View view) {
                return p.this.e0(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements androidx.recyclerview.widget.z.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.z.b
            public View a(int i10) {
                return p.this.T(i10);
            }

            @Override // androidx.recyclerview.widget.z.b
            public int b(View view) {
                return p.this.f0(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.z.b
            public int c() {
                return p.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.z.b
            public int d() {
                return p.this.h0() - p.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.z.b
            public int e(View view) {
                return p.this.Z(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i10, int i11);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f21525a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f21526b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f21527c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f21528d;
        }

        public p() {
            a aVar = new a();
            this.f21507c = aVar;
            b bVar = new b();
            this.f21508d = bVar;
            this.f21509e = new androidx.recyclerview.widget.z(aVar);
            this.f21510f = new androidx.recyclerview.widget.z(bVar);
            this.f21512h = false;
            this.f21513i = false;
            this.f21514j = false;
            this.f21515k = true;
            this.f21516l = true;
        }

        private boolean A0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int iV0 = v0() - getPaddingRight();
            int iH0 = h0() - getPaddingBottom();
            Rect rect = this.f21506b.f21411j;
            a0(focusedChild, rect);
            return rect.left - i10 < iV0 && rect.right - i10 > paddingLeft && rect.top - i11 < iH0 && rect.bottom - i11 > paddingTop;
        }

        private static boolean E0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        private void E1(w wVar, int i10, View view) {
            F fU0 = RecyclerView.u0(view);
            if (fU0.shouldIgnore()) {
                return;
            }
            if (fU0.isInvalid() && !fU0.isRemoved() && !this.f21506b.f21417m.hasStableIds()) {
                z1(i10);
                wVar.H(fU0);
            } else {
                I(i10);
                wVar.I(view);
                this.f21506b.f21407g.k(fU0);
            }
        }

        private void J(int i10, View view) {
            this.f21505a.d(i10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int V(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] W(View view, Rect rect) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int iV0 = v0() - getPaddingRight();
            int iH0 = h0() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - paddingLeft;
            int iMin = Math.min(0, i10);
            int i11 = top - paddingTop;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iV0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iH0);
            if (k0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public static d p0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i10, i11);
            dVar.f21525a = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 1);
            dVar.f21526b = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_spanCount, 1);
            dVar.f21527c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_reverseLayout, false);
            dVar.f21528d = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        private void q(View view, int i10, boolean z10) {
            F fU0 = RecyclerView.u0(view);
            if (z10 || fU0.isRemoved()) {
                this.f21506b.f21407g.b(fU0);
            } else {
                this.f21506b.f21407g.p(fU0);
            }
            q qVar = (q) view.getLayoutParams();
            if (fU0.wasReturnedFromScrap() || fU0.isScrap()) {
                if (fU0.isScrap()) {
                    fU0.unScrap();
                } else {
                    fU0.clearReturnedFromScrapFlag();
                }
                this.f21505a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f21506b) {
                int iM = this.f21505a.m(view);
                if (i10 == -1) {
                    i10 = this.f21505a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f21506b.indexOfChild(view) + this.f21506b.b0());
                }
                if (iM != i10) {
                    this.f21506b.f21419n.J0(iM, i10);
                }
            } else {
                this.f21505a.a(view, i10, false);
                qVar.f21531c = true;
                A a10 = this.f21511g;
                if (a10 != null && a10.h()) {
                    this.f21511g.k(view);
                }
            }
            if (qVar.f21532d) {
                fU0.itemView.invalidate();
                qVar.f21532d = false;
            }
        }

        public static int y(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        public boolean A1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return B1(recyclerView, view, rect, z10, false);
        }

        public int B(B b10) {
            return 0;
        }

        public final boolean B0() {
            return this.f21516l;
        }

        public boolean B1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrW = W(view, rect);
            int i10 = iArrW[0];
            int i11 = iArrW[1];
            if ((z11 && !A0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.H1(i10, i11);
            }
            return true;
        }

        public int C(B b10) {
            return 0;
        }

        public boolean C0(w wVar, B b10) {
            return false;
        }

        public void C1() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int D(B b10) {
            return 0;
        }

        public boolean D0() {
            return this.f21515k;
        }

        public void D1() {
            this.f21512h = true;
        }

        public int E(B b10) {
            return 0;
        }

        public int F(B b10) {
            return 0;
        }

        public boolean F0() {
            A a10 = this.f21511g;
            return a10 != null && a10.h();
        }

        @SuppressLint({"UnknownNullness"})
        public int F1(int i10, w wVar, B b10) {
            return 0;
        }

        public int G(B b10) {
            return 0;
        }

        public boolean G0(View view, boolean z10, boolean z11) {
            boolean z12 = this.f21509e.b(view, 24579) && this.f21510f.b(view, 24579);
            return z10 ? z12 : !z12;
        }

        public void H(w wVar) {
            for (int iU = U() - 1; iU >= 0; iU--) {
                E1(wVar, iU, T(iU));
            }
        }

        public void H0(View view, int i10, int i11, int i12, int i13) {
            q qVar = (q) view.getLayoutParams();
            Rect rect = qVar.f21530b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) qVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) qVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) qVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
        }

        @SuppressLint({"UnknownNullness"})
        public int H1(int i10, w wVar, B b10) {
            return 0;
        }

        public void I(int i10) {
            J(i10, T(i10));
        }

        public void I0(View view, int i10, int i11) {
            q qVar = (q) view.getLayoutParams();
            Rect rectZ0 = this.f21506b.z0(view);
            int i12 = i10 + rectZ0.left + rectZ0.right;
            int i13 = i11 + rectZ0.top + rectZ0.bottom;
            int iV = V(v0(), w0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) qVar).width, v());
            int iV2 = V(h0(), i0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) qVar).height, w());
            if (O1(view, iV, iV2, qVar)) {
                view.measure(iV, iV2);
            }
        }

        void I1(RecyclerView recyclerView) {
            J1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void J0(int i10, int i11) {
            View viewT = T(i10);
            if (viewT != null) {
                I(i10);
                s(viewT, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f21506b.toString());
            }
        }

        void J1(int i10, int i11) {
            this.f21521q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f21519o = mode;
            if (mode == 0 && !RecyclerView.f21359Z0) {
                this.f21521q = 0;
            }
            this.f21522r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f21520p = mode2;
            if (mode2 != 0 || RecyclerView.f21359Z0) {
                return;
            }
            this.f21522r = 0;
        }

        void K(RecyclerView recyclerView) {
            this.f21513i = true;
            O0(recyclerView);
        }

        public void K0(int i10) {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                recyclerView.R0(i10);
            }
        }

        public void K1(int i10, int i11) {
            this.f21506b.setMeasuredDimension(i10, i11);
        }

        void L(RecyclerView recyclerView, w wVar) {
            this.f21513i = false;
            Q0(recyclerView, wVar);
        }

        public void L0(int i10) {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                recyclerView.S0(i10);
            }
        }

        public void L1(Rect rect, int i10, int i11) {
            K1(y(i10, rect.width() + getPaddingLeft() + getPaddingRight(), n0()), y(i11, rect.height() + getPaddingTop() + getPaddingBottom(), m0()));
        }

        public View M(View view) {
            View viewF0;
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView == null || (viewF0 = recyclerView.f0(view)) == null || this.f21505a.n(viewF0)) {
                return null;
            }
            return viewF0;
        }

        void M1(int i10, int i11) {
            int iU = U();
            if (iU == 0) {
                this.f21506b.H(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iU; i16++) {
                View viewT = T(i16);
                Rect rect = this.f21506b.f21411j;
                a0(viewT, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f21506b.f21411j.set(i15, i13, i12, i14);
            L1(this.f21506b.f21411j, i10, i11);
        }

        public View N(int i10) {
            int iU = U();
            for (int i11 = 0; i11 < iU; i11++) {
                View viewT = T(i11);
                F fU0 = RecyclerView.u0(viewT);
                if (fU0 != null && fU0.getLayoutPosition() == i10 && !fU0.shouldIgnore() && (this.f21506b.f21372C0.e() || !fU0.isRemoved())) {
                    return viewT;
                }
            }
            return null;
        }

        public boolean N0(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        void N1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f21506b = null;
                this.f21505a = null;
                this.f21521q = 0;
                this.f21522r = 0;
            } else {
                this.f21506b = recyclerView;
                this.f21505a = recyclerView.f21406f;
                this.f21521q = recyclerView.getWidth();
                this.f21522r = recyclerView.getHeight();
            }
            this.f21519o = 1073741824;
            this.f21520p = 1073741824;
        }

        @SuppressLint({"UnknownNullness"})
        public abstract q O();

        boolean O1(View view, int i10, int i11, q qVar) {
            return (!view.isLayoutRequested() && this.f21515k && E0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && E0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public q P(Context context, AttributeSet attributeSet) {
            return new q(context, attributeSet);
        }

        boolean P1() {
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public q Q(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof q) {
                return new q((q) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new q((ViewGroup.MarginLayoutParams) layoutParams) : new q(layoutParams);
        }

        @SuppressLint({"UnknownNullness"})
        public void Q0(RecyclerView recyclerView, w wVar) {
            P0(recyclerView);
        }

        boolean Q1(View view, int i10, int i11, q qVar) {
            return (this.f21515k && E0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && E0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public int R() {
            return -1;
        }

        public View R0(View view, int i10, w wVar, B b10) {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public void R1(RecyclerView recyclerView, B b10, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int S(View view) {
            return ((q) view.getLayoutParams()).f21530b.bottom;
        }

        public void S0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f21506b;
            T0(recyclerView.f21403c, recyclerView.f21372C0, accessibilityEvent);
        }

        @SuppressLint({"UnknownNullness"})
        public void S1(A a10) {
            A a11 = this.f21511g;
            if (a11 != null && a10 != a11 && a11.h()) {
                this.f21511g.r();
            }
            this.f21511g = a10;
            a10.q(this.f21506b, this);
        }

        public View T(int i10) {
            f fVar = this.f21505a;
            if (fVar != null) {
                return fVar.f(i10);
            }
            return null;
        }

        public void T0(w wVar, B b10, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f21506b.canScrollVertically(-1) && !this.f21506b.canScrollHorizontally(-1) && !this.f21506b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            h hVar = this.f21506b.f21417m;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.getItemCount());
            }
        }

        void T1() {
            A a10 = this.f21511g;
            if (a10 != null) {
                a10.r();
            }
        }

        public int U() {
            f fVar = this.f21505a;
            if (fVar != null) {
                return fVar.g();
            }
            return 0;
        }

        public void U0(w wVar, B b10, p172n0.h hVar) {
            if (this.f21506b.canScrollVertically(-1) || this.f21506b.canScrollHorizontally(-1)) {
                hVar.a(8192);
                hVar.x0(true);
            }
            if (this.f21506b.canScrollVertically(1) || this.f21506b.canScrollHorizontally(1)) {
                hVar.a(4096);
                hVar.x0(true);
            }
            hVar.f0(n0.h.e.a(r0(wVar, b10), Y(wVar, b10), C0(wVar, b10), s0(wVar, b10)));
        }

        public boolean U1() {
            return false;
        }

        void V0(p172n0.h hVar) {
            RecyclerView recyclerView = this.f21506b;
            U0(recyclerView.f21403c, recyclerView.f21372C0, hVar);
        }

        void W0(View view, p172n0.h hVar) {
            F fU0 = RecyclerView.u0(view);
            if (fU0 == null || fU0.isRemoved() || this.f21505a.n(fU0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f21506b;
            X0(recyclerView.f21403c, recyclerView.f21372C0, view, hVar);
        }

        public boolean X() {
            RecyclerView recyclerView = this.f21506b;
            return recyclerView != null && recyclerView.f21408h;
        }

        public int Y(w wVar, B b10) {
            return -1;
        }

        public View Y0(View view, int i10) {
            return null;
        }

        public int Z(View view) {
            return view.getBottom() + S(view);
        }

        public void a0(View view, Rect rect) {
            RecyclerView.w0(view, rect);
        }

        public int b0(View view) {
            return view.getLeft() - l0(view);
        }

        public int c0(View view) {
            Rect rect = ((q) view.getLayoutParams()).f21530b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int d0(View view) {
            Rect rect = ((q) view.getLayoutParams()).f21530b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int e0(View view) {
            return view.getRight() + q0(view);
        }

        public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            d1(recyclerView, i10, i11);
        }

        public int f0(View view) {
            return view.getTop() - t0(view);
        }

        @SuppressLint({"UnknownNullness"})
        public void f1(w wVar, B b10) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public View g0() {
            View focusedChild;
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f21505a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return Q.C(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return Q.D(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int h0() {
            return this.f21522r;
        }

        public void h1(w wVar, B b10, int i10, int i11) {
            this.f21506b.H(i10, i11);
        }

        public int i0() {
            return this.f21520p;
        }

        @Deprecated
        public boolean i1(RecyclerView recyclerView, View view, View view2) {
            return F0() || recyclerView.L0();
        }

        public int j0() {
            RecyclerView recyclerView = this.f21506b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public boolean j1(RecyclerView recyclerView, B b10, View view, View view2) {
            return i1(recyclerView, view, view2);
        }

        public int k0() {
            return Q.y(this.f21506b);
        }

        public int l0(View view) {
            return ((q) view.getLayoutParams()).f21530b.left;
        }

        public Parcelable l1() {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public void m(View view) {
            n(view, -1);
        }

        public int m0() {
            return Q.z(this.f21506b);
        }

        @SuppressLint({"UnknownNullness"})
        public void n(View view, int i10) {
            q(view, i10, true);
        }

        public int n0() {
            return Q.A(this.f21506b);
        }

        void n1(A a10) {
            if (this.f21511g == a10) {
                this.f21511g = null;
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void o(View view) {
            p(view, -1);
        }

        public int o0(View view) {
            return ((q) view.getLayoutParams()).a();
        }

        boolean o1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f21506b;
            return p1(recyclerView.f21403c, recyclerView.f21372C0, i10, bundle);
        }

        @SuppressLint({"UnknownNullness"})
        public void p(View view, int i10) {
            q(view, i10, false);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
  0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean p1(w wVar, B b10, int i10, Bundle bundle) {
            int paddingTop;
            int paddingLeft;
            int i11;
            int i12;
            if (this.f21506b == null) {
                return false;
            }
            int iH0 = h0();
            int iV0 = v0();
            Rect rect = new Rect();
            if (this.f21506b.getMatrix().isIdentity() && this.f21506b.getGlobalVisibleRect(rect)) {
                iH0 = rect.height();
                iV0 = rect.width();
            }
            if (i10 == 4096) {
                paddingTop = this.f21506b.canScrollVertically(1) ? (iH0 - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.f21506b.canScrollHorizontally(1)) {
                    paddingLeft = (iV0 - getPaddingLeft()) - getPaddingRight();
                    i11 = paddingTop;
                    i12 = paddingLeft;
                } else {
                    i11 = paddingTop;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                paddingTop = this.f21506b.canScrollVertically(-1) ? -((iH0 - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.f21506b.canScrollHorizontally(-1)) {
                    paddingLeft = -((iV0 - getPaddingLeft()) - getPaddingRight());
                    i11 = paddingTop;
                    i12 = paddingLeft;
                } else {
                    i11 = paddingTop;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f21506b.K1(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        public int q0(View view) {
            return ((q) view.getLayoutParams()).f21530b.right;
        }

        boolean q1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f21506b;
            return r1(recyclerView.f21403c, recyclerView.f21372C0, view, i10, bundle);
        }

        @SuppressLint({"UnknownNullness"})
        public void r(String str) {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                recyclerView.w(str);
            }
        }

        public int r0(w wVar, B b10) {
            return -1;
        }

        public boolean r1(w wVar, B b10, View view, int i10, Bundle bundle) {
            return false;
        }

        public void s(View view, int i10) {
            t(view, i10, (q) view.getLayoutParams());
        }

        public int s0(w wVar, B b10) {
            return 0;
        }

        public void s1() {
            for (int iU = U() - 1; iU >= 0; iU--) {
                this.f21505a.q(iU);
            }
        }

        public void t(View view, int i10, q qVar) {
            F fU0 = RecyclerView.u0(view);
            if (fU0.isRemoved()) {
                this.f21506b.f21407g.b(fU0);
            } else {
                this.f21506b.f21407g.p(fU0);
            }
            this.f21505a.c(view, i10, qVar, fU0.isRemoved());
        }

        public int t0(View view) {
            return ((q) view.getLayoutParams()).f21530b.top;
        }

        public void t1(w wVar) {
            for (int iU = U() - 1; iU >= 0; iU--) {
                if (!RecyclerView.u0(T(iU)).shouldIgnore()) {
                    w1(iU, wVar);
                }
            }
        }

        public void u(View view, Rect rect) {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.z0(view));
            }
        }

        public void u0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((q) view.getLayoutParams()).f21530b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f21506b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f21506b.f21415l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        void u1(w wVar) {
            int iJ = wVar.j();
            for (int i10 = iJ - 1; i10 >= 0; i10--) {
                View viewN = wVar.n(i10);
                F fU0 = RecyclerView.u0(viewN);
                if (!fU0.shouldIgnore()) {
                    fU0.setIsRecyclable(false);
                    if (fU0.isTmpDetached()) {
                        this.f21506b.removeDetachedView(viewN, false);
                    }
                    m mVar = this.f21506b.f21414k0;
                    if (mVar != null) {
                        mVar.j(fU0);
                    }
                    fU0.setIsRecyclable(true);
                    wVar.D(viewN);
                }
            }
            wVar.e();
            if (iJ > 0) {
                this.f21506b.invalidate();
            }
        }

        public boolean v() {
            return false;
        }

        public int v0() {
            return this.f21521q;
        }

        public void v1(View view, w wVar) {
            y1(view);
            wVar.G(view);
        }

        public boolean w() {
            return false;
        }

        public int w0() {
            return this.f21519o;
        }

        public void w1(int i10, w wVar) {
            View viewT = T(i10);
            z1(i10);
            wVar.G(viewT);
        }

        public boolean x(q qVar) {
            return qVar != null;
        }

        boolean x0() {
            int iU = U();
            for (int i10 = 0; i10 < iU; i10++) {
                ViewGroup.LayoutParams layoutParams = T(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean x1(Runnable runnable) {
            RecyclerView recyclerView = this.f21506b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public boolean y0() {
            return this.f21513i;
        }

        @SuppressLint({"UnknownNullness"})
        public void y1(View view) {
            this.f21505a.p(view);
        }

        public boolean z0() {
            return this.f21514j;
        }

        public void z1(int i10) {
            if (T(i10) != null) {
                this.f21505a.q(i10);
            }
        }

        public void G1(int i10) {
        }

        public void O0(RecyclerView recyclerView) {
        }

        @Deprecated
        public void P0(RecyclerView recyclerView) {
        }

        public void a1(RecyclerView recyclerView) {
        }

        @SuppressLint({"UnknownNullness"})
        public void g1(B b10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void k1(Parcelable parcelable) {
        }

        public void m1(int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void A(int i10, c cVar) {
        }

        public void M0(h hVar, h hVar2) {
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11) {
        }

        public void c1(RecyclerView recyclerView, int i10, int i11) {
        }

        public void d1(RecyclerView recyclerView, int i10, int i11) {
        }

        public void X0(w wVar, B b10, View view, p172n0.h hVar) {
        }

        public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        @SuppressLint({"UnknownNullness"})
        public void z(int i10, int i11, B b10, c cVar) {
        }
    }

    public final class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<F> f21540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<F> f21541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<F> f21542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<F> f21543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f21545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        v f21546g;

        public w() {
            ArrayList<F> arrayList = new ArrayList<>();
            this.f21540a = arrayList;
            this.f21541b = null;
            this.f21542c = new ArrayList<>();
            this.f21543d = Collections.unmodifiableList(arrayList);
            this.f21544e = 2;
            this.f21545f = 2;
        }

        private void B(h<?> hVar) {
            C(hVar, false);
        }

        private void C(h<?> hVar, boolean z10) {
            v vVar = this.f21546g;
            if (vVar != null) {
                vVar.e(hVar, z10);
            }
        }

        private boolean M(F f10, int i10, int i11, long j10) {
            f10.mBindingAdapter = null;
            f10.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = f10.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != Long.MAX_VALUE && !this.f21546g.m(itemViewType, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.f21417m.bindViewHolder(f10, i10);
            this.f21546g.f(f10.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            b(f10);
            if (!RecyclerView.this.f21372C0.e()) {
                return true;
            }
            f10.mPreLayoutPosition = i11;
            return true;
        }

        private void b(F f10) {
            if (RecyclerView.this.K0()) {
                View view = f10.itemView;
                if (Q.w(view) == 0) {
                    Q.v0(view, 1);
                }
                androidx.recyclerview.widget.v vVar = RecyclerView.this.f21386J0;
                if (vVar == null) {
                    return;
                }
                C4506a c4506aN = vVar.n();
                if (c4506aN instanceof androidx.recyclerview.widget.v.a) {
                    ((androidx.recyclerview.widget.v.a) c4506aN).o(view);
                }
                Q.k0(view, c4506aN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(F f10) {
            View view = f10.itemView;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f21546g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f21417m == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f21546g.b(RecyclerView.this.f21417m);
            }
        }

        void A() {
            for (int i10 = 0; i10 < this.f21542c.size(); i10++) {
                p223r0.a.a(this.f21542c.get(i10).itemView);
            }
            B(RecyclerView.this.f21417m);
        }

        void D(View view) {
            F fU0 = RecyclerView.u0(view);
            fU0.mScrapContainer = null;
            fU0.mInChangeScrap = false;
            fU0.clearReturnedFromScrapFlag();
            H(fU0);
        }

        void E() {
            for (int size = this.f21542c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f21542c.clear();
            if (RecyclerView.f21361b1) {
                RecyclerView.this.f21370B0.b();
            }
        }

        void F(int i10) {
            a(this.f21542c.get(i10), true);
            this.f21542c.remove(i10);
        }

        public void G(View view) {
            F fU0 = RecyclerView.u0(view);
            if (fU0.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (fU0.isScrap()) {
                fU0.unScrap();
            } else if (fU0.wasReturnedFromScrap()) {
                fU0.clearReturnedFromScrapFlag();
            }
            H(fU0);
            if (RecyclerView.this.f21414k0 == null || fU0.isRecyclable()) {
                return;
            }
            RecyclerView.this.f21414k0.j(fU0);
        }

        void H(F f10) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (f10.isScrap() || f10.itemView.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(f10.isScrap());
                sb2.append(" isAttached:");
                sb2.append(f10.itemView.getParent() != null);
                sb2.append(RecyclerView.this.b0());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (f10.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + f10 + RecyclerView.this.b0());
            }
            if (f10.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.b0());
            }
            boolean zDoesTransientStatePreventRecycling = f10.doesTransientStatePreventRecycling();
            h hVar = RecyclerView.this.f21417m;
            if ((hVar != null && zDoesTransientStatePreventRecycling && hVar.onFailedToRecycleView(f10)) || f10.isRecyclable()) {
                if (this.f21545f <= 0 || f10.hasAnyOfTheFlags(526)) {
                    z10 = false;
                } else {
                    int size = this.f21542c.size();
                    if (size >= this.f21545f && size > 0) {
                        F(0);
                        size--;
                    }
                    if (RecyclerView.f21361b1 && size > 0 && !RecyclerView.this.f21370B0.d(f10.mPosition)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f21370B0.d(this.f21542c.get(i10).mPosition)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f21542c.add(size, f10);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    a(f10, true);
                }
                z11 = z10;
            } else {
                z12 = false;
            }
            RecyclerView.this.f21407g.q(f10);
            if (z11 || z12 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            p223r0.a.a(f10.itemView);
            f10.mBindingAdapter = null;
            f10.mOwnerRecyclerView = null;
        }

        void I(View view) {
            F fU0 = RecyclerView.u0(view);
            if (!fU0.hasAnyOfTheFlags(12) && fU0.isUpdated() && !RecyclerView.this.x(fU0)) {
                if (this.f21541b == null) {
                    this.f21541b = new ArrayList<>();
                }
                fU0.setScrapContainer(this, true);
                this.f21541b.add(fU0);
                return;
            }
            if (!fU0.isInvalid() || fU0.isRemoved() || RecyclerView.this.f21417m.hasStableIds()) {
                fU0.setScrapContainer(this, false);
                this.f21540a.add(fU0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.b0());
            }
        }

        void J(v vVar) {
            B(RecyclerView.this.f21417m);
            v vVar2 = this.f21546g;
            if (vVar2 != null) {
                vVar2.d();
            }
            this.f21546g = vVar;
            if (vVar != null && RecyclerView.this.getAdapter() != null) {
                this.f21546g.a();
            }
            u();
        }

        public void L(int i10) {
            this.f21544e = i10;
            P();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x014a  */
        /* JADX WARN: Code duplicated, block: B:73:0x0176  */
        /* JADX WARN: Code duplicated, block: B:75:0x017c  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:85:0x01af  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:91:0x01cc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:93:0x01cf  */
        F N(int i10, boolean z10, long j10) {
            F fCreateViewHolder;
            boolean z11;
            F f10;
            boolean z12;
            boolean zM;
            ViewGroup.LayoutParams layoutParams;
            q qVar;
            int iM;
            RecyclerView recyclerViewJ0;
            if (i10 < 0 || i10 >= RecyclerView.this.f21372C0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f21372C0.b() + RecyclerView.this.b0());
            }
            if (RecyclerView.this.f21372C0.e()) {
                fCreateViewHolder = h(i10);
                if (fCreateViewHolder != null) {
                    z11 = true;
                }
                if (fCreateViewHolder == null && (fCreateViewHolder = m(i10, z10)) != null) {
                    if (Q(fCreateViewHolder)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            fCreateViewHolder.addFlags(4);
                            if (fCreateViewHolder.isScrap()) {
                                RecyclerView.this.removeDetachedView(fCreateViewHolder.itemView, false);
                                fCreateViewHolder.unScrap();
                            } else if (fCreateViewHolder.wasReturnedFromScrap()) {
                                fCreateViewHolder.clearReturnedFromScrapFlag();
                            }
                            H(fCreateViewHolder);
                        }
                        fCreateViewHolder = null;
                    }
                }
                if (fCreateViewHolder == null) {
                    iM = RecyclerView.this.f21405e.m(i10);
                    if (iM >= 0 || iM >= RecyclerView.this.f21417m.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f21372C0.b() + RecyclerView.this.b0());
                    }
                    int itemViewType = RecyclerView.this.f21417m.getItemViewType(iM);
                    if (RecyclerView.this.f21417m.hasStableIds() && (fCreateViewHolder = l(RecyclerView.this.f21417m.getItemId(iM), itemViewType, z10)) != null) {
                        fCreateViewHolder.mPosition = iM;
                        z11 = true;
                    }
                    if (fCreateViewHolder == null) {
                        F fH = i().h(itemViewType);
                        if (fH != null) {
                            fH.resetInternal();
                            if (RecyclerView.f21358Y0) {
                                r(fH);
                            }
                        }
                        fCreateViewHolder = fH;
                    }
                    if (fCreateViewHolder == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.f21546g.n(itemViewType, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        fCreateViewHolder = recyclerView.f21417m.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.f21361b1 && (recyclerViewJ0 = RecyclerView.j0(fCreateViewHolder.itemView)) != null) {
                            fCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewJ0);
                        }
                        this.f21546g.g(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                f10 = fCreateViewHolder;
                z12 = z11;
                if (z12 && !RecyclerView.this.f21372C0.e() && f10.hasAnyOfTheFlags(8192)) {
                    f10.setFlags(0, 8192);
                    if (RecyclerView.this.f21372C0.f21470k) {
                        int iE = m.e(f10) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.j1(f10, recyclerView2.f21414k0.u(recyclerView2.f21372C0, f10, iE, f10.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.f21372C0.e() || !f10.isBound()) {
                    if (f10.isBound() || f10.needsUpdate() || f10.isInvalid()) {
                        zM = M(f10, RecyclerView.this.f21405e.m(i10), i10, j10);
                    }
                    layoutParams = f10.itemView.getLayoutParams();
                    if (layoutParams == null) {
                        qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                        f10.itemView.setLayoutParams(qVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        qVar = (q) layoutParams;
                    } else {
                        qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                        f10.itemView.setLayoutParams(qVar);
                    }
                    qVar.f21529a = f10;
                    qVar.f21532d = !z12 && zM;
                    return f10;
                }
                f10.mPreLayoutPosition = i10;
                zM = false;
                layoutParams = f10.itemView.getLayoutParams();
                if (layoutParams == null) {
                    qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                    f10.itemView.setLayoutParams(qVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                    f10.itemView.setLayoutParams(qVar);
                } else {
                    qVar = (q) layoutParams;
                }
                qVar.f21529a = f10;
                qVar.f21532d = !z12 && zM;
                return f10;
            }
            fCreateViewHolder = null;
            z11 = false;
            if (fCreateViewHolder == null) {
                if (Q(fCreateViewHolder)) {
                    if (!z10) {
                        fCreateViewHolder.addFlags(4);
                        if (fCreateViewHolder.isScrap()) {
                            RecyclerView.this.removeDetachedView(fCreateViewHolder.itemView, false);
                            fCreateViewHolder.unScrap();
                        } else if (fCreateViewHolder.wasReturnedFromScrap()) {
                            fCreateViewHolder.clearReturnedFromScrapFlag();
                        }
                        H(fCreateViewHolder);
                    }
                    fCreateViewHolder = null;
                } else {
                    z11 = true;
                }
            }
            if (fCreateViewHolder == null) {
                iM = RecyclerView.this.f21405e.m(i10);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f21372C0.b() + RecyclerView.this.b0());
            }
            f10 = fCreateViewHolder;
            z12 = z11;
            if (z12) {
                f10.setFlags(0, 8192);
                if (RecyclerView.this.f21372C0.f21470k) {
                    int iE2 = m.e(f10) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.j1(f10, recyclerView3.f21414k0.u(recyclerView3.f21372C0, f10, iE2, f10.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.f21372C0.e()) {
                if (f10.isBound()) {
                }
                zM = M(f10, RecyclerView.this.f21405e.m(i10), i10, j10);
            } else {
                if (f10.isBound()) {
                }
                zM = M(f10, RecyclerView.this.f21405e.m(i10), i10, j10);
            }
            layoutParams = f10.itemView.getLayoutParams();
            if (layoutParams == null) {
                qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                f10.itemView.setLayoutParams(qVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                f10.itemView.setLayoutParams(qVar);
            } else {
                qVar = (q) layoutParams;
            }
            qVar.f21529a = f10;
            qVar.f21532d = !z12 && zM;
            return f10;
        }

        void O(F f10) {
            if (f10.mInChangeScrap) {
                this.f21541b.remove(f10);
            } else {
                this.f21540a.remove(f10);
            }
            f10.mScrapContainer = null;
            f10.mInChangeScrap = false;
            f10.clearReturnedFromScrapFlag();
        }

        void P() {
            p pVar = RecyclerView.this.f21419n;
            this.f21545f = this.f21544e + (pVar != null ? pVar.f21517m : 0);
            for (int size = this.f21542c.size() - 1; size >= 0 && this.f21542c.size() > this.f21545f; size--) {
                F(size);
            }
        }

        boolean Q(F f10) {
            if (f10.isRemoved()) {
                return RecyclerView.this.f21372C0.e();
            }
            int i10 = f10.mPosition;
            if (i10 >= 0 && i10 < RecyclerView.this.f21417m.getItemCount()) {
                if (RecyclerView.this.f21372C0.e() || RecyclerView.this.f21417m.getItemViewType(f10.mPosition) == f10.getItemViewType()) {
                    return !RecyclerView.this.f21417m.hasStableIds() || f10.getItemId() == RecyclerView.this.f21417m.getItemId(f10.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + f10 + RecyclerView.this.b0());
        }

        void R(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f21542c.size() - 1; size >= 0; size--) {
                F f10 = this.f21542c.get(size);
                if (f10 != null && (i12 = f10.mPosition) >= i10 && i12 < i13) {
                    f10.addFlags(2);
                    F(size);
                }
            }
        }

        void a(F f10, boolean z10) {
            RecyclerView.z(f10);
            View view = f10.itemView;
            androidx.recyclerview.widget.v vVar = RecyclerView.this.f21386J0;
            if (vVar != null) {
                C4506a c4506aN = vVar.n();
                Q.k0(view, c4506aN instanceof androidx.recyclerview.widget.v.a ? ((androidx.recyclerview.widget.v.a) c4506aN).n(view) : null);
            }
            if (z10) {
                g(f10);
            }
            f10.mBindingAdapter = null;
            f10.mOwnerRecyclerView = null;
            i().k(f10);
        }

        public void c() {
            this.f21540a.clear();
            E();
        }

        void d() {
            int size = this.f21542c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f21542c.get(i10).clearOldPosition();
            }
            int size2 = this.f21540a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f21540a.get(i11).clearOldPosition();
            }
            ArrayList<F> arrayList = this.f21541b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f21541b.get(i12).clearOldPosition();
                }
            }
        }

        void e() {
            this.f21540a.clear();
            ArrayList<F> arrayList = this.f21541b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f21372C0.b()) {
                return !RecyclerView.this.f21372C0.e() ? i10 : RecyclerView.this.f21405e.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f21372C0.b() + RecyclerView.this.b0());
        }

        void g(F f10) {
            x xVar = RecyclerView.this.f21421o;
            if (xVar != null) {
                xVar.a(f10);
            }
            int size = RecyclerView.this.f21423p.size();
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView.this.f21423p.get(i10).a(f10);
            }
            h hVar = RecyclerView.this.f21417m;
            if (hVar != null) {
                hVar.onViewRecycled(f10);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f21372C0 != null) {
                recyclerView.f21407g.q(f10);
            }
        }

        F h(int i10) {
            int size;
            int iM;
            ArrayList<F> arrayList = this.f21541b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    F f10 = this.f21541b.get(i11);
                    if (!f10.wasReturnedFromScrap() && f10.getLayoutPosition() == i10) {
                        f10.addFlags(32);
                        return f10;
                    }
                }
                if (RecyclerView.this.f21417m.hasStableIds() && (iM = RecyclerView.this.f21405e.m(i10)) > 0 && iM < RecyclerView.this.f21417m.getItemCount()) {
                    long itemId = RecyclerView.this.f21417m.getItemId(iM);
                    for (int i12 = 0; i12 < size; i12++) {
                        F f11 = this.f21541b.get(i12);
                        if (!f11.wasReturnedFromScrap() && f11.getItemId() == itemId) {
                            f11.addFlags(32);
                            return f11;
                        }
                    }
                }
            }
            return null;
        }

        v i() {
            if (this.f21546g == null) {
                this.f21546g = new v();
                u();
            }
            return this.f21546g;
        }

        int j() {
            return this.f21540a.size();
        }

        public List<F> k() {
            return this.f21543d;
        }

        F l(long j10, int i10, boolean z10) {
            for (int size = this.f21540a.size() - 1; size >= 0; size--) {
                F f10 = this.f21540a.get(size);
                if (f10.getItemId() == j10 && !f10.wasReturnedFromScrap()) {
                    if (i10 == f10.getItemViewType()) {
                        f10.addFlags(32);
                        if (f10.isRemoved() && !RecyclerView.this.f21372C0.e()) {
                            f10.setFlags(2, 14);
                        }
                        return f10;
                    }
                    if (!z10) {
                        this.f21540a.remove(size);
                        RecyclerView.this.removeDetachedView(f10.itemView, false);
                        D(f10.itemView);
                    }
                }
            }
            int size2 = this.f21542c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                F f11 = this.f21542c.get(size2);
                if (f11.getItemId() == j10 && !f11.isAttachedToTransitionOverlay()) {
                    if (i10 == f11.getItemViewType()) {
                        if (!z10) {
                            this.f21542c.remove(size2);
                        }
                        return f11;
                    }
                    if (!z10) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        F m(int i10, boolean z10) {
            View viewE;
            int size = this.f21540a.size();
            for (int i11 = 0; i11 < size; i11++) {
                F f10 = this.f21540a.get(i11);
                if (!f10.wasReturnedFromScrap() && f10.getLayoutPosition() == i10 && !f10.isInvalid() && (RecyclerView.this.f21372C0.f21467h || !f10.isRemoved())) {
                    f10.addFlags(32);
                    return f10;
                }
            }
            if (z10 || (viewE = RecyclerView.this.f21406f.e(i10)) == null) {
                int size2 = this.f21542c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    F f11 = this.f21542c.get(i12);
                    if (!f11.isInvalid() && f11.getLayoutPosition() == i10 && !f11.isAttachedToTransitionOverlay()) {
                        if (!z10) {
                            this.f21542c.remove(i12);
                        }
                        return f11;
                    }
                }
                return null;
            }
            F fU0 = RecyclerView.u0(viewE);
            RecyclerView.this.f21406f.s(viewE);
            int iM = RecyclerView.this.f21406f.m(viewE);
            if (iM != -1) {
                RecyclerView.this.f21406f.d(iM);
                I(viewE);
                fU0.addFlags(8224);
                return fU0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + fU0 + RecyclerView.this.b0());
        }

        View n(int i10) {
            return this.f21540a.get(i10).itemView;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z10) {
            return N(i10, z10, Long.MAX_VALUE).itemView;
        }

        void s() {
            int size = this.f21542c.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) this.f21542c.get(i10).itemView.getLayoutParams();
                if (qVar != null) {
                    qVar.f21531c = true;
                }
            }
        }

        void t() {
            int size = this.f21542c.size();
            for (int i10 = 0; i10 < size; i10++) {
                F f10 = this.f21542c.get(i10);
                if (f10 != null) {
                    f10.addFlags(6);
                    f10.addChangePayload(null);
                }
            }
            h hVar = RecyclerView.this.f21417m;
            if (hVar == null || !hVar.hasStableIds()) {
                E();
            }
        }

        void v(int i10, int i11) {
            int size = this.f21542c.size();
            for (int i12 = 0; i12 < size; i12++) {
                F f10 = this.f21542c.get(i12);
                if (f10 != null && f10.mPosition >= i10) {
                    f10.offsetPosition(i11, false);
                }
            }
        }

        void w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f21542c.size();
            for (int i16 = 0; i16 < size; i16++) {
                F f10 = this.f21542c.get(i16);
                if (f10 != null && (i15 = f10.mPosition) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        f10.offsetPosition(i11 - i10, false);
                    } else {
                        f10.offsetPosition(i12, false);
                    }
                }
            }
        }

        void x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f21542c.size() - 1; size >= 0; size--) {
                F f10 = this.f21542c.get(size);
                if (f10 != null) {
                    int i13 = f10.mPosition;
                    if (i13 >= i12) {
                        f10.offsetPosition(-i11, z10);
                    } else if (i13 >= i10) {
                        f10.addFlags(8);
                        F(size);
                    }
                }
            }
        }

        void y(h<?> hVar, h<?> hVar2, boolean z10) {
            c();
            C(hVar, true);
            i().j(hVar, hVar2, z10);
            u();
        }

        void z() {
            u();
        }

        void K(D d10) {
        }
    }

    public void W0(View view) {
    }

    public void X0(View view) {
    }

    public void c1(int i10) {
    }

    public static abstract class u {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public void b(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    public void d1(int i10, int i11) {
    }
}
