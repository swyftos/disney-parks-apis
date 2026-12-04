package androidx.recyclerview.widget;

import Ta.C1292a;
import Ta.Q;
import Ta.U;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class RecyclerView extends ViewGroup implements Ta.B {

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private static final int[] f12004W0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private static final float f12005X0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    static final boolean f12006Y0 = false;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    static final boolean f12007Z0 = true;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    static final boolean f12008a1 = true;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    static final boolean f12009b1 = true;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final boolean f12010c1 = false;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final boolean f12011d1 = false;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final Class<?>[] f12012e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    static final Interpolator f12013f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    static final C f12014g1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f12015A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    androidx.recyclerview.widget.k f12016A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f12017B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    androidx.recyclerview.widget.k.b f12018B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f12019C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    final B f12020C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final AccessibilityManager f12021D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private u f12022D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List<r> f12023E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private List<u> f12024E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f12025F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    boolean f12026F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f12027G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    boolean f12028G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f12029H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private m.b f12030H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f12031I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    boolean f12032I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private l f12033J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    androidx.recyclerview.widget.v f12034J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private k f12035K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private final int[] f12036L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private Ta.C f12037M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private final int[] f12038N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private final int[] f12039O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    final int[] f12040P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    final List<F> f12041Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private Runnable f12042R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f12043S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f12044T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int f12045U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private EdgeEffect f12046V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private final androidx.recyclerview.widget.A.b f12047V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private EdgeEffect f12048W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f12050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f12051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    z f12052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    C0920a f12053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f f12054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final androidx.recyclerview.widget.A f12055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f12056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Runnable f12057i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private EdgeEffect f12058i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Rect f12059j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private EdgeEffect f12060j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f12061k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    m f12062k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f12063l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f12064l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    h f12065m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f12066m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    p f12067n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private VelocityTracker f12068n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    x f12069o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f12070o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final List<x> f12071p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f12072p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList<o> f12073q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f12074q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<t> f12075r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f12076r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t f12077s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f12078s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f12079t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private s f12080t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f12081u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final int f12082u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f12083v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final int f12084v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f12085w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private float f12086w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12087x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private float f12088x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f12089y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f12090y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f12091z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    final E f12092z0;

    public static abstract class A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f12094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f12095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12097e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f12098f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f12100h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12093a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f12099g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f12101a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f12102b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f12103c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f12104d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f12105e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f12106f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f12107g;

            public a(int i5, int i6) {
                this(i5, i6, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f12105e != null && this.f12103c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f12103c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f12104d >= 0;
            }

            public void b(int i5) {
                this.f12104d = i5;
            }

            void c(RecyclerView recyclerView) {
                int i5 = this.f12104d;
                if (i5 >= 0) {
                    this.f12104d = -1;
                    recyclerView.N0(i5);
                    this.f12106f = false;
                } else {
                    if (!this.f12106f) {
                        this.f12107g = 0;
                        return;
                    }
                    e();
                    recyclerView.f12092z0.e(this.f12101a, this.f12102b, this.f12103c, this.f12105e);
                    int i6 = this.f12107g + 1;
                    this.f12107g = i6;
                    if (i6 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f12106f = false;
                }
            }

            public void d(int i5, int i6, int i7, Interpolator interpolator) {
                this.f12101a = i5;
                this.f12102b = i6;
                this.f12103c = i7;
                this.f12105e = interpolator;
                this.f12106f = true;
            }

            public a(int i5, int i6, int i7, Interpolator interpolator) {
                this.f12104d = -1;
                this.f12106f = false;
                this.f12107g = 0;
                this.f12101a = i5;
                this.f12102b = i6;
                this.f12103c = i7;
                this.f12105e = interpolator;
            }
        }

        public interface b {
            PointF a(int i5);
        }

        public PointF a(int i5) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).a(i5);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i5) {
            return this.f12094b.f12067n.N(i5);
        }

        public int c() {
            return this.f12094b.f12067n.U();
        }

        public int d(View view) {
            return this.f12094b.q0(view);
        }

        public p e() {
            return this.f12095c;
        }

        public int f() {
            return this.f12093a;
        }

        public boolean g() {
            return this.f12096d;
        }

        public boolean h() {
            return this.f12097e;
        }

        protected void i(PointF pointF) {
            float f5 = pointF.x;
            float f6 = pointF.y;
            float fSqrt = (float) Math.sqrt((f5 * f5) + (f6 * f6));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i5, int i6) {
            PointF pointFA;
            RecyclerView recyclerView = this.f12094b;
            if (this.f12093a == -1 || recyclerView == null) {
                r();
            }
            if (this.f12096d && this.f12098f == null && this.f12095c != null && (pointFA = a(this.f12093a)) != null) {
                float f5 = pointFA.x;
                if (f5 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.B1((int) Math.signum(f5), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f12096d = false;
            View view = this.f12098f;
            if (view != null) {
                if (d(view) == this.f12093a) {
                    o(this.f12098f, recyclerView.f12020C0, this.f12099g);
                    this.f12099g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f12098f = null;
                }
            }
            if (this.f12097e) {
                l(i5, i6, recyclerView.f12020C0, this.f12099g);
                boolean zA = this.f12099g.a();
                this.f12099g.c(recyclerView);
                if (zA && this.f12097e) {
                    this.f12096d = true;
                    recyclerView.f12092z0.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f12098f = view;
            }
        }

        protected abstract void l(int i5, int i6, B b5, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, B b5, a aVar);

        public void p(int i5) {
            this.f12093a = i5;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.f12092z0.f();
            if (this.f12100h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f12094b = recyclerView;
            this.f12095c = pVar;
            int i5 = this.f12093a;
            if (i5 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f12020C0.f12108a = i5;
            this.f12097e = true;
            this.f12096d = true;
            this.f12098f = b(f());
            m();
            this.f12094b.f12092z0.d();
            this.f12100h = true;
        }

        protected final void r() {
            if (this.f12097e) {
                this.f12097e = false;
                n();
                this.f12094b.f12020C0.f12108a = -1;
                this.f12098f = null;
                this.f12093a = -1;
                this.f12096d = false;
                this.f12095c.n1(this);
                this.f12095c = null;
                this.f12094b = null;
            }
        }
    }

    public static class B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<Object> f12109b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f12120m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f12121n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12122o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f12123p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f12124q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12108a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12110c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12111d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12112e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12113f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f12114g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f12115h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f12116i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f12117j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f12118k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f12119l = false;

        void a(int i5) {
            if ((this.f12112e & i5) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i5) + " but it is " + Integer.toBinaryString(this.f12112e));
        }

        public int b() {
            return this.f12115h ? this.f12110c - this.f12111d : this.f12113f;
        }

        public int c() {
            return this.f12108a;
        }

        public boolean d() {
            return this.f12108a != -1;
        }

        public boolean e() {
            return this.f12115h;
        }

        void f(h hVar) {
            this.f12112e = 1;
            this.f12113f = hVar.getItemCount();
            this.f12115h = false;
            this.f12116i = false;
            this.f12117j = false;
        }

        public boolean g() {
            return this.f12119l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f12108a + ", mData=" + this.f12109b + ", mItemCount=" + this.f12113f + ", mIsMeasuring=" + this.f12117j + ", mPreviousLayoutItemCount=" + this.f12110c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f12111d + ", mStructureChanged=" + this.f12114g + ", mInPreLayout=" + this.f12115h + ", mRunSimpleAnimations=" + this.f12118k + ", mRunPredictiveAnimations=" + this.f12119l + '}';
        }
    }

    static class C extends l {
        C() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        protected EdgeEffect a(RecyclerView recyclerView, int i5) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class D {
    }

    class E implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        OverScroller f12127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Interpolator f12128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f12130f;

        E() {
            Interpolator interpolator = RecyclerView.f12013f1;
            this.f12128d = interpolator;
            this.f12129e = false;
            this.f12130f = false;
            this.f12127c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i5, int i6) {
            int iAbs = Math.abs(i5);
            int iAbs2 = Math.abs(i6);
            boolean z4 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z4 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z4) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            Q.c0(RecyclerView.this, this);
        }

        public void b(int i5, int i6) {
            RecyclerView.this.setScrollState(2);
            this.f12126b = 0;
            this.f12125a = 0;
            Interpolator interpolator = this.f12128d;
            Interpolator interpolator2 = RecyclerView.f12013f1;
            if (interpolator != interpolator2) {
                this.f12128d = interpolator2;
                this.f12127c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f12127c.fling(0, 0, i5, i6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f12129e) {
                this.f12130f = true;
            } else {
                c();
            }
        }

        public void e(int i5, int i6, int i7, Interpolator interpolator) {
            if (i7 == Integer.MIN_VALUE) {
                i7 = a(i5, i6);
            }
            int i8 = i7;
            if (interpolator == null) {
                interpolator = RecyclerView.f12013f1;
            }
            if (this.f12128d != interpolator) {
                this.f12128d = interpolator;
                this.f12127c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f12126b = 0;
            this.f12125a = 0;
            RecyclerView.this.setScrollState(2);
            this.f12127c.startScroll(0, 0, i5, i6, i8);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f12127c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i5;
            int i6;
            int i7;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f12067n == null) {
                f();
                return;
            }
            this.f12130f = false;
            this.f12129e = true;
            recyclerView.E();
            OverScroller overScroller = this.f12127c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i8 = currX - this.f12125a;
                int i9 = currY - this.f12126b;
                this.f12125a = currX;
                this.f12126b = currY;
                int iB = RecyclerView.this.B(i8);
                int iD = RecyclerView.this.D(i9);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f12040P0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.P(iB, iD, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f12040P0;
                    iB -= iArr2[0];
                    iD -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.A(iB, iD);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f12065m != null) {
                    int[] iArr3 = recyclerView3.f12040P0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.B1(iB, iD, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f12040P0;
                    int i10 = iArr4[0];
                    int i11 = iArr4[1];
                    iB -= i10;
                    iD -= i11;
                    A a5 = recyclerView4.f12067n.f12159g;
                    if (a5 != null && !a5.g() && a5.h()) {
                        int iB2 = RecyclerView.this.f12020C0.b();
                        if (iB2 == 0) {
                            a5.r();
                        } else if (a5.f() >= iB2) {
                            a5.p(iB2 - 1);
                            a5.j(i10, i11);
                        } else {
                            a5.j(i10, i11);
                        }
                    }
                    i6 = i11;
                    i5 = i10;
                } else {
                    i5 = 0;
                    i6 = 0;
                }
                int i12 = iB;
                int i13 = iD;
                if (!RecyclerView.this.f12073q.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f12040P0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.Q(i5, i6, i12, i13, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f12040P0;
                int i14 = i12 - iArr6[0];
                int i15 = i13 - iArr6[1];
                if (i5 != 0 || i6 != 0) {
                    recyclerView6.S(i5, i6);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z4 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i14 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i15 != 0));
                A a6 = RecyclerView.this.f12067n.f12159g;
                if ((a6 == null || !a6.g()) && z4) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i14 < 0) {
                            i7 = -currVelocity;
                        } else {
                            i7 = i14 > 0 ? currVelocity : 0;
                        }
                        if (i15 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i15 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.g(i7, currVelocity);
                    }
                    if (RecyclerView.f12009b1) {
                        RecyclerView.this.f12018B0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.k kVar = recyclerView7.f12016A0;
                    if (kVar != null) {
                        kVar.f(recyclerView7, i5, i6);
                    }
                }
            }
            A a7 = RecyclerView.this.f12067n.f12159g;
            if (a7 != null && a7.g()) {
                a7.j(0, 0);
            }
            this.f12129e = false;
            if (this.f12130f) {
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

        void addFlags(int i5) {
            this.mFlags = i5 | this.mFlags;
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

        void flagRemovedAndOffsetPosition(int i5, int i6, boolean z4) {
            addFlags(8);
            offsetPosition(i6, z4);
            this.mPosition = i5;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.n0(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            h adapter;
            int iN0;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (iN0 = this.mOwnerRecyclerView.n0(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, iN0);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i5 = this.mPreLayoutPosition;
            return i5 == -1 ? this.mPosition : i5;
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

        boolean hasAnyOfTheFlags(int i5) {
            return (this.mFlags & i5) != 0;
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

        void offsetPosition(int i5, boolean z4) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z4) {
                this.mPreLayoutPosition += i5;
            }
            this.mPosition += i5;
            if (this.itemView.getLayoutParams() != null) {
                ((q) this.itemView.getLayoutParams()).f12179c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i5 = this.mPendingAccessibilityState;
            if (i5 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i5;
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
            RecyclerView.y(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i5, int i6) {
            this.mFlags = (i5 & i6) | (this.mFlags & (~i6));
        }

        public final void setIsRecyclable(boolean z4) {
            int i5 = this.mIsRecyclableCount;
            int i6 = z4 ? i5 - 1 : i5 + 1;
            this.mIsRecyclableCount = i6;
            if (i6 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z4 && i6 == 1) {
                this.mFlags |= 16;
            } else if (z4 && i6 == 0) {
                this.mFlags &= -17;
            }
        }

        void setScrapContainer(w wVar, boolean z4) {
            this.mScrapContainer = wVar;
            this.mInChangeScrap = z4;
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        void unScrap() {
            this.mScrapContainer.O(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC0914a implements Runnable {
        RunnableC0914a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f12085w || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f12079t) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f12091z) {
                recyclerView2.f12089y = true;
            } else {
                recyclerView2.E();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC0915b implements Runnable {
        RunnableC0915b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.f12062k0;
            if (mVar != null) {
                mVar.v();
            }
            RecyclerView.this.f12032I0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c, reason: case insensitive filesystem */
    class InterpolatorC0916c implements Interpolator {
        InterpolatorC0916c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d, reason: case insensitive filesystem */
    class C0917d implements androidx.recyclerview.widget.A.b {
        C0917d() {
        }

        @Override // androidx.recyclerview.widget.A.b
        public void a(F f5, m.c cVar, m.c cVar2) {
            RecyclerView.this.s(f5, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.A.b
        public void b(F f5) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f12067n.v1(f5.itemView, recyclerView.f12051c);
        }

        @Override // androidx.recyclerview.widget.A.b
        public void c(F f5, m.c cVar, m.c cVar2) {
            RecyclerView.this.f12051c.O(f5);
            RecyclerView.this.u(f5, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.A.b
        public void d(F f5, m.c cVar, m.c cVar2) {
            f5.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f12025F) {
                if (recyclerView.f12062k0.b(f5, f5, cVar, cVar2)) {
                    RecyclerView.this.e1();
                }
            } else if (recyclerView.f12062k0.d(f5, cVar, cVar2)) {
                RecyclerView.this.e1();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e, reason: case insensitive filesystem */
    class C0918e implements f.b {
        C0918e() {
        }

        @Override // androidx.recyclerview.widget.f.b
        public View a(int i5) {
            return RecyclerView.this.getChildAt(i5);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void b(View view) {
            F fS0 = RecyclerView.s0(view);
            if (fS0 != null) {
                fS0.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.f.b
        public F d(View view) {
            return RecyclerView.s0(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void e(int i5) {
            F fS0;
            View viewA = a(i5);
            if (viewA != null && (fS0 = RecyclerView.s0(viewA)) != null) {
                if (fS0.isTmpDetached() && !fS0.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + fS0 + RecyclerView.this.Z());
                }
                fS0.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i5);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void f(View view, int i5) {
            RecyclerView.this.addView(view, i5);
            RecyclerView.this.I(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void g() {
            int iC = c();
            for (int i5 = 0; i5 < iC; i5++) {
                View viewA = a(i5);
                RecyclerView.this.J(viewA);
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
            F fS0 = RecyclerView.s0(view);
            if (fS0 != null) {
                fS0.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void j(int i5) {
            View childAt = RecyclerView.this.getChildAt(i5);
            if (childAt != null) {
                RecyclerView.this.J(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i5);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void k(View view, int i5, ViewGroup.LayoutParams layoutParams) {
            F fS0 = RecyclerView.s0(view);
            if (fS0 != null) {
                if (!fS0.isTmpDetached() && !fS0.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + fS0 + RecyclerView.this.Z());
                }
                fS0.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i5, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f, reason: case insensitive filesystem */
    class C0919f implements C0920a.InterfaceC0125a {
        C0919f() {
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void a(int i5, int i6) {
            RecyclerView.this.U0(i5, i6);
            RecyclerView.this.f12026F0 = true;
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void b(C0920a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void c(C0920a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void d(int i5, int i6) {
            RecyclerView.this.V0(i5, i6, false);
            RecyclerView.this.f12026F0 = true;
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void e(int i5, int i6, Object obj) {
            RecyclerView.this.T1(i5, i6, obj);
            RecyclerView.this.f12028G0 = true;
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public F f(int i5) {
            F fK0 = RecyclerView.this.k0(i5, true);
            if (fK0 == null || RecyclerView.this.f12054f.n(fK0.itemView)) {
                return null;
            }
            return fK0;
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void g(int i5, int i6) {
            RecyclerView.this.T0(i5, i6);
            RecyclerView.this.f12026F0 = true;
        }

        @Override // androidx.recyclerview.widget.C0920a.InterfaceC0125a
        public void h(int i5, int i6) {
            RecyclerView.this.V0(i5, i6, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f12026F0 = true;
            recyclerView.f12020C0.f12111d += i6;
        }

        void i(C0920a.b bVar) {
            int i5 = bVar.f12262a;
            if (i5 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f12067n.Z0(recyclerView, bVar.f12263b, bVar.f12265d);
                return;
            }
            if (i5 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f12067n.c1(recyclerView2, bVar.f12263b, bVar.f12265d);
            } else if (i5 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f12067n.e1(recyclerView3, bVar.f12263b, bVar.f12265d, bVar.f12264c);
            } else {
                if (i5 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f12067n.b1(recyclerView4, bVar.f12263b, bVar.f12265d, 1);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12137a;

        static {
            int[] iArr = new int[h.a.values().length];
            f12137a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12137a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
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
        public final void bindViewHolder(VH vh, int i5) {
            boolean z4 = vh.mBindingAdapter == null;
            if (z4) {
                vh.mPosition = i5;
                if (hasStableIds()) {
                    vh.mItemId = getItemId(i5);
                }
                vh.setFlags(1, 519);
                p047j0.k.a("RV OnBindView");
            }
            vh.mBindingAdapter = this;
            onBindViewHolder(vh, i5, vh.getUnmodifiedPayloads());
            if (z4) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof q) {
                    ((q) layoutParams).f12179c = true;
                }
                p047j0.k.b();
            }
        }

        boolean canRestoreState() {
            int i5 = g.f12137a[this.mStateRestorationPolicy.ordinal()];
            return i5 != 1 && (i5 != 2 || getItemCount() > 0);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i5) {
            try {
                p047j0.k.a("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i5);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i5;
                p047j0.k.b();
                return vh;
            } catch (Throwable th) {
                p047j0.k.b();
                throw th;
            }
        }

        public int findRelativeAdapterPositionIn(h<? extends F> hVar, F f5, int i5) {
            if (hVar == this) {
                return i5;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i5) {
            return -1L;
        }

        public int getItemViewType(int i5) {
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

        public final void notifyItemChanged(int i5) {
            this.mObservable.d(i5, 1);
        }

        public final void notifyItemMoved(int i5, int i6) {
            this.mObservable.c(i5, i6);
        }

        public final void notifyItemRangeChanged(int i5, int i6) {
            this.mObservable.d(i5, i6);
        }

        public final void notifyItemRangeInserted(int i5, int i6) {
            this.mObservable.f(i5, i6);
        }

        public final void notifyItemRangeRemoved(int i5, int i6) {
            this.mObservable.g(i5, i6);
        }

        public final void notifyItemRemoved(int i5) {
            this.mObservable.g(i5, 1);
        }

        public abstract void onBindViewHolder(VH vh, int i5);

        public void onBindViewHolder(VH vh, int i5, List<Object> list) {
            onBindViewHolder(vh, i5);
        }

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i5);

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void registerAdapterDataObserver(j jVar) {
            this.mObservable.registerObserver(jVar);
        }

        public void setHasStableIds(boolean z4) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z4;
        }

        public void unregisterAdapterDataObserver(j jVar) {
            this.mObservable.unregisterObserver(jVar);
        }

        public final void notifyItemChanged(int i5, Object obj) {
            this.mObservable.e(i5, 1, obj);
        }

        public final void notifyItemRangeChanged(int i5, int i6, Object obj) {
            this.mObservable.e(i5, i6, obj);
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

        public void c(int i5, int i6) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).e(i5, i6, 1);
            }
        }

        public void d(int i5, int i6) {
            e(i5, i6, null);
        }

        public void e(int i5, int i6, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i5, i6, obj);
            }
        }

        public void f(int i5, int i6) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).d(i5, i6);
            }
        }

        public void g(int i5, int i6) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).f(i5, i6);
            }
        }
    }

    public interface k {
        int a(int i5, int i6);
    }

    public static class l {
        protected EdgeEffect a(RecyclerView recyclerView, int i5) {
            throw null;
        }
    }

    private class n implements m.b {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.b
        public void a(F f5) {
            f5.setIsRecyclable(true);
            if (f5.mShadowedHolder != null && f5.mShadowingHolder == null) {
                f5.mShadowedHolder = null;
            }
            f5.mShadowingHolder = null;
            if (f5.shouldBeKeptAsChild() || RecyclerView.this.p1(f5.itemView) || !f5.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(f5.itemView, false);
        }
    }

    public static abstract class o {
        @Deprecated
        public void getItemOffsets(Rect rect, int i5, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, B b5) {
            getItemOffsets(rect, ((q) view.getLayoutParams()).a(), recyclerView);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, B b5) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, B b5) {
            onDrawOver(canvas, recyclerView);
        }
    }

    public interface r {
        void b(View view);

        void d(View view);
    }

    public static abstract class s {
        public abstract boolean a(int i5, int i6);
    }

    public interface t {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean c(RecyclerView recyclerView, MotionEvent motionEvent);

        void e(boolean z4);
    }

    public static class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f12181a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12182b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set<h<?>> f12183c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<F> f12184a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f12185b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f12186c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f12187d = 0;

            a() {
            }
        }

        private a i(int i5) {
            a aVar = this.f12181a.get(i5);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f12181a.put(i5, aVar2);
            return aVar2;
        }

        void a() {
            this.f12182b++;
        }

        void b(h<?> hVar) {
            this.f12183c.add(hVar);
        }

        public void c() {
            for (int i5 = 0; i5 < this.f12181a.size(); i5++) {
                a aVarValueAt = this.f12181a.valueAt(i5);
                Iterator<F> it = aVarValueAt.f12184a.iterator();
                while (it.hasNext()) {
                    p090s0.a.a(it.next().itemView);
                }
                aVarValueAt.f12184a.clear();
            }
        }

        void d() {
            this.f12182b--;
        }

        void e(h<?> hVar, boolean z4) {
            this.f12183c.remove(hVar);
            if (this.f12183c.size() != 0 || z4) {
                return;
            }
            for (int i5 = 0; i5 < this.f12181a.size(); i5++) {
                SparseArray<a> sparseArray = this.f12181a;
                ArrayList<F> arrayList = sparseArray.get(sparseArray.keyAt(i5)).f12184a;
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    p090s0.a.a(arrayList.get(i6).itemView);
                }
            }
        }

        void f(int i5, long j5) {
            a aVarI = i(i5);
            aVarI.f12187d = l(aVarI.f12187d, j5);
        }

        void g(int i5, long j5) {
            a aVarI = i(i5);
            aVarI.f12186c = l(aVarI.f12186c, j5);
        }

        public F h(int i5) {
            a aVar = this.f12181a.get(i5);
            if (aVar == null || aVar.f12184a.isEmpty()) {
                return null;
            }
            ArrayList<F> arrayList = aVar.f12184a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void j(h<?> hVar, h<?> hVar2, boolean z4) {
            if (hVar != null) {
                d();
            }
            if (!z4 && this.f12182b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void k(F f5) {
            int itemViewType = f5.getItemViewType();
            ArrayList<F> arrayList = i(itemViewType).f12184a;
            if (this.f12181a.get(itemViewType).f12185b <= arrayList.size()) {
                p090s0.a.a(f5.itemView);
            } else {
                f5.resetInternal();
                arrayList.add(f5);
            }
        }

        long l(long j5, long j6) {
            return j5 == 0 ? j6 : ((j5 / 4) * 3) + (j6 / 4);
        }

        boolean m(int i5, long j5, long j6) {
            long j7 = i(i5).f12187d;
            return j7 == 0 || j5 + j7 < j6;
        }

        boolean n(int i5, long j5, long j6) {
            long j7 = i(i5).f12186c;
            return j7 == 0 || j5 + j7 < j6;
        }
    }

    public interface x {
        void a(F f5);
    }

    private class y extends j {
        y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.v(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f12020C0.f12114g = true;
            recyclerView.h1(true);
            if (RecyclerView.this.f12053e.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i5, int i6, Object obj) {
            RecyclerView.this.v(null);
            if (RecyclerView.this.f12053e.r(i5, i6, obj)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i5, int i6) {
            RecyclerView.this.v(null);
            if (RecyclerView.this.f12053e.s(i5, i6)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i5, int i6, int i7) {
            RecyclerView.this.v(null);
            if (RecyclerView.this.f12053e.t(i5, i6, i7)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i5, int i6) {
            RecyclerView.this.v(null);
            if (RecyclerView.this.f12053e.u(i5, i6)) {
                g();
            }
        }

        void g() {
            if (RecyclerView.f12008a1) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f12081u && recyclerView.f12079t) {
                    Q.c0(recyclerView, recyclerView.f12057i);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f12019C = true;
            recyclerView2.requestLayout();
        }
    }

    static {
        Class cls = Integer.TYPE;
        f12012e1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f12013f1 = new InterpolatorC0916c();
        f12014g1 = new C();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.recyclerViewStyle);
    }

    private float B0(int i5) {
        double dLog = Math.log((Math.abs(i5) * 0.35f) / (this.f12049a * 0.015f));
        float f5 = f12005X0;
        return (float) (((double) (this.f12049a * 0.015f)) * Math.exp((((double) f5) / (((double) f5) - 1.0d)) * dLog));
    }

    private int C(int i5, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i6) {
        if (i5 > 0 && edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i6) / 4.0f) * androidx.core.widget.d.d(edgeEffect, ((-i5) * 4.0f) / i6, 0.5f));
            if (iRound != i5) {
                edgeEffect.finish();
            }
            return i5 - iRound;
        }
        if (i5 >= 0 || edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
            return i5;
        }
        float f5 = i6;
        int iRound2 = Math.round((f5 / 4.0f) * androidx.core.widget.d.d(edgeEffect2, (i5 * 4.0f) / f5, 0.5f));
        if (iRound2 != i5) {
            edgeEffect2.finish();
        }
        return i5 - iRound2;
    }

    private void C0(long j5, F f5, F f6) {
        int iG = this.f12054f.g();
        for (int i5 = 0; i5 < iG; i5++) {
            F fS0 = s0(this.f12054f.f(i5));
            if (fS0 != f5 && o0(fS0) == j5) {
                h hVar = this.f12065m;
                if (hVar == null || !hVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + fS0 + " \n View Holder 2:" + f5 + Z());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + fS0 + " \n View Holder 2:" + f5 + Z());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + f6 + " cannot be found but it is necessary for " + f5 + Z());
    }

    private void D1(h<?> hVar, boolean z4, boolean z5) {
        h hVar2 = this.f12065m;
        if (hVar2 != null) {
            hVar2.unregisterAdapterDataObserver(this.f12050b);
            this.f12065m.onDetachedFromRecyclerView(this);
        }
        if (!z4 || z5) {
            o1();
        }
        this.f12053e.y();
        h<?> hVar3 = this.f12065m;
        this.f12065m = hVar;
        if (hVar != null) {
            hVar.registerAdapterDataObserver(this.f12050b);
            hVar.onAttachedToRecyclerView(this);
        }
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.M0(hVar3, this.f12065m);
        }
        this.f12051c.y(hVar3, this.f12065m, z4);
        this.f12020C0.f12114g = true;
    }

    private boolean E0() {
        int iG = this.f12054f.g();
        for (int i5 = 0; i5 < iG; i5++) {
            F fS0 = s0(this.f12054f.f(i5));
            if (fS0 != null && !fS0.shouldIgnore() && fS0.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private void F(Context context, String str, AttributeSet attributeSet, int i5, int i6) {
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strW0 = w0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strW0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f12012e1);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i5), Integer.valueOf(i6)};
                } catch (NoSuchMethodException e5) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e6) {
                        e6.initCause(e5);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strW0, e6);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((p) constructor.newInstance(objArr));
            } catch (ClassCastException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strW0, e7);
            } catch (ClassNotFoundException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strW0, e8);
            } catch (IllegalAccessException e9) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strW0, e9);
            } catch (InstantiationException e10) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strW0, e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strW0, e11);
            }
        }
    }

    private boolean F1(EdgeEffect edgeEffect, int i5, int i6) {
        if (i5 > 0) {
            return true;
        }
        return B0(-i5) < androidx.core.widget.d.b(edgeEffect) * ((float) i6);
    }

    @SuppressLint({"InlinedApi"})
    private void G0() {
        if (Q.x(this) == 0) {
            Q.x0(this, 8);
        }
    }

    private boolean H(int i5, int i6) {
        f0(this.f12036L0);
        int[] iArr = this.f12036L0;
        return (iArr[0] == i5 && iArr[1] == i6) ? false : true;
    }

    private void H0() {
        this.f12054f = new f(new C0918e());
    }

    private void K() {
        int i5 = this.f12017B;
        this.f12017B = 0;
        if (i5 == 0 || !K0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        p071o0.b.b(accessibilityEventObtain, i5);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void M() {
        this.f12020C0.a(1);
        a0(this.f12020C0);
        this.f12020C0.f12117j = false;
        M1();
        this.f12055g.f();
        Y0();
        g1();
        y1();
        B b5 = this.f12020C0;
        b5.f12116i = b5.f12118k && this.f12028G0;
        this.f12028G0 = false;
        this.f12026F0 = false;
        b5.f12115h = b5.f12119l;
        b5.f12113f = this.f12065m.getItemCount();
        f0(this.f12036L0);
        if (this.f12020C0.f12118k) {
            int iG = this.f12054f.g();
            for (int i5 = 0; i5 < iG; i5++) {
                F fS0 = s0(this.f12054f.f(i5));
                if (!fS0.shouldIgnore() && (!fS0.isInvalid() || this.f12065m.hasStableIds())) {
                    this.f12055g.e(fS0, this.f12062k0.u(this.f12020C0, fS0, m.e(fS0), fS0.getUnmodifiedPayloads()));
                    if (this.f12020C0.f12116i && fS0.isUpdated() && !fS0.isRemoved() && !fS0.shouldIgnore() && !fS0.isInvalid()) {
                        this.f12055g.c(o0(fS0), fS0);
                    }
                }
            }
        }
        if (this.f12020C0.f12119l) {
            z1();
            B b6 = this.f12020C0;
            boolean z4 = b6.f12114g;
            b6.f12114g = false;
            this.f12067n.f1(this.f12051c, b6);
            this.f12020C0.f12114g = z4;
            for (int i6 = 0; i6 < this.f12054f.g(); i6++) {
                F fS1 = s0(this.f12054f.f(i6));
                if (!fS1.shouldIgnore() && !this.f12055g.i(fS1)) {
                    int iE = m.e(fS1);
                    boolean zHasAnyOfTheFlags = fS1.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iE |= 4096;
                    }
                    m.c cVarU = this.f12062k0.u(this.f12020C0, fS1, iE, fS1.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        j1(fS1, cVarU);
                    } else {
                        this.f12055g.a(fS1, cVarU);
                    }
                }
            }
            z();
        } else {
            z();
        }
        Z0();
        P1(false);
        this.f12020C0.f12112e = 2;
    }

    private boolean M0(View view, View view2, int i5) {
        int i6;
        if (view2 == null || view2 == this || view2 == view || c0(view2) == null) {
            return false;
        }
        if (view == null || c0(view) == null) {
            return true;
        }
        this.f12059j.set(0, 0, view.getWidth(), view.getHeight());
        this.f12061k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f12059j);
        offsetDescendantRectToMyCoords(view2, this.f12061k);
        byte b5 = -1;
        int i7 = this.f12067n.k0() == 1 ? -1 : 1;
        Rect rect = this.f12059j;
        int i8 = rect.left;
        Rect rect2 = this.f12061k;
        int i9 = rect2.left;
        if ((i8 < i9 || rect.right <= i9) && rect.right < rect2.right) {
            i6 = 1;
        } else {
            int i10 = rect.right;
            int i11 = rect2.right;
            i6 = ((i10 > i11 || i8 >= i11) && i8 > i9) ? -1 : 0;
        }
        int i12 = rect.top;
        int i13 = rect2.top;
        if ((i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom) {
            b5 = 1;
        } else {
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if ((i14 <= i15 && i12 < i15) || i12 <= i13) {
                b5 = 0;
            }
        }
        if (i5 == 1) {
            return b5 < 0 || (b5 == 0 && i6 * i7 < 0);
        }
        if (i5 == 2) {
            return b5 > 0 || (b5 == 0 && i6 * i7 > 0);
        }
        if (i5 == 17) {
            return i6 < 0;
        }
        if (i5 == 33) {
            return b5 < 0;
        }
        if (i5 == 66) {
            return i6 > 0;
        }
        if (i5 == 130) {
            return b5 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i5 + Z());
    }

    private void N() {
        M1();
        Y0();
        this.f12020C0.a(6);
        this.f12053e.j();
        this.f12020C0.f12113f = this.f12065m.getItemCount();
        this.f12020C0.f12111d = 0;
        if (this.f12052d != null && this.f12065m.canRestoreState()) {
            Parcelable parcelable = this.f12052d.f12197c;
            if (parcelable != null) {
                this.f12067n.k1(parcelable);
            }
            this.f12052d = null;
        }
        B b5 = this.f12020C0;
        b5.f12115h = false;
        this.f12067n.f1(this.f12051c, b5);
        B b6 = this.f12020C0;
        b6.f12114g = false;
        b6.f12118k = b6.f12118k && this.f12062k0 != null;
        b6.f12112e = 4;
        Z0();
        P1(false);
    }

    private void O() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.f12020C0.a(4);
        M1();
        Y0();
        B b5 = this.f12020C0;
        b5.f12112e = 1;
        if (b5.f12118k) {
            int iG = this.f12054f.g() - 1;
            while (iG >= 0) {
                F fS0 = s0(this.f12054f.f(iG));
                if (fS0.shouldIgnore()) {
                    recyclerView2 = this;
                } else {
                    long jO0 = this.o0(fS0);
                    m.c cVarT = this.f12062k0.t(this.f12020C0, fS0);
                    F fG = this.f12055g.g(jO0);
                    if (fG == null || fG.shouldIgnore()) {
                        recyclerView2 = this;
                        recyclerView2.f12055g.d(fS0, cVarT);
                    } else {
                        boolean zH = this.f12055g.h(fG);
                        boolean zH2 = this.f12055g.h(fS0);
                        if (zH && fG == fS0) {
                            this.f12055g.d(fS0, cVarT);
                        } else {
                            m.c cVarN = this.f12055g.n(fG);
                            this.f12055g.d(fS0, cVarT);
                            m.c cVarM = this.f12055g.m(fS0);
                            if (cVarN == null) {
                                this.C0(jO0, fS0, fG);
                            } else {
                                recyclerView2 = this;
                                recyclerView2.t(fG, fS0, cVarN, cVarM, zH, zH2);
                            }
                        }
                        recyclerView2 = this;
                    }
                }
                iG--;
                this = recyclerView2;
            }
            recyclerView = this;
            recyclerView.f12055g.o(recyclerView.f12047V0);
        } else {
            recyclerView = this;
        }
        recyclerView.f12067n.u1(recyclerView.f12051c);
        B b6 = recyclerView.f12020C0;
        b6.f12110c = b6.f12113f;
        recyclerView.f12025F = false;
        recyclerView.f12027G = false;
        b6.f12118k = false;
        b6.f12119l = false;
        recyclerView.f12067n.f12160h = false;
        ArrayList<F> arrayList = recyclerView.f12051c.f12189b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = recyclerView.f12067n;
        if (pVar.f12166n) {
            pVar.f12165m = 0;
            pVar.f12166n = false;
            recyclerView.f12051c.P();
        }
        recyclerView.f12067n.g1(recyclerView.f12020C0);
        recyclerView.Z0();
        recyclerView.P1(false);
        recyclerView.f12055g.f();
        int[] iArr = recyclerView.f12036L0;
        if (recyclerView.H(iArr[0], iArr[1])) {
            recyclerView.S(0, 0);
        }
        recyclerView.k1();
        recyclerView.w1();
    }

    private boolean O1(MotionEvent motionEvent) {
        boolean z4;
        EdgeEffect edgeEffect = this.f12046V;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z4 = false;
        } else {
            androidx.core.widget.d.d(this.f12046V, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z4 = true;
        }
        EdgeEffect edgeEffect2 = this.f12058i0;
        if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.d.d(this.f12058i0, 0.0f, motionEvent.getY() / getHeight());
            z4 = true;
        }
        EdgeEffect edgeEffect3 = this.f12048W;
        if (edgeEffect3 != null && androidx.core.widget.d.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.d.d(this.f12048W, 0.0f, motionEvent.getX() / getWidth());
            z4 = true;
        }
        EdgeEffect edgeEffect4 = this.f12060j0;
        if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z4;
        }
        androidx.core.widget.d.d(this.f12060j0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void Q0(int i5, int i6, MotionEvent motionEvent, int i7) {
        p pVar = this.f12067n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f12091z) {
            return;
        }
        int[] iArr = this.f12040P0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zV = pVar.v();
        boolean zW = this.f12067n.w();
        int i8 = zW ? (zV ? 1 : 0) | 2 : zV ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iM1 = i5 - m1(i5, height);
        int iN1 = i6 - n1(i6, width);
        N1(i8, i7);
        if (P(zV ? iM1 : 0, zW ? iN1 : 0, this.f12040P0, this.f12038N0, i7)) {
            int[] iArr2 = this.f12040P0;
            iM1 -= iArr2[0];
            iN1 -= iArr2[1];
        }
        A1(zV ? iM1 : 0, zW ? iN1 : 0, motionEvent, i7);
        androidx.recyclerview.widget.k kVar = this.f12016A0;
        if (kVar != null && (iM1 != 0 || iN1 != 0)) {
            kVar.f(this, iM1, iN1);
        }
        Q1(i7);
    }

    private void S1() {
        this.f12092z0.f();
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.T1();
        }
    }

    private boolean U(MotionEvent motionEvent) {
        t tVar = this.f12077s;
        if (tVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return e0(motionEvent);
        }
        tVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f12077s = null;
        }
        return true;
    }

    private void b1(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f12066m0) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f12066m0 = motionEvent.getPointerId(i5);
            int x4 = (int) (motionEvent.getX(i5) + 0.5f);
            this.f12074q0 = x4;
            this.f12070o0 = x4;
            int y4 = (int) (motionEvent.getY(i5) + 0.5f);
            this.f12076r0 = y4;
            this.f12072p0 = y4;
        }
    }

    private boolean e0(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f12075r.size();
        for (int i5 = 0; i5 < size; i5++) {
            t tVar = this.f12075r.get(i5);
            if (tVar.c(this, motionEvent) && action != 3) {
                this.f12077s = tVar;
                return true;
            }
        }
        return false;
    }

    private void f0(int[] iArr) {
        int iG = this.f12054f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < iG; i7++) {
            F fS0 = s0(this.f12054f.f(i7));
            if (!fS0.shouldIgnore()) {
                int layoutPosition = fS0.getLayoutPosition();
                if (layoutPosition < i5) {
                    i5 = layoutPosition;
                }
                if (layoutPosition > i6) {
                    i6 = layoutPosition;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
    }

    private boolean f1() {
        return this.f12062k0 != null && this.f12067n.U1();
    }

    static RecyclerView g0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            RecyclerView recyclerViewG0 = g0(viewGroup.getChildAt(i5));
            if (recyclerViewG0 != null) {
                return recyclerViewG0;
            }
        }
        return null;
    }

    private void g1() {
        boolean z4;
        if (this.f12025F) {
            this.f12053e.y();
            if (this.f12027G) {
                this.f12067n.a1(this);
            }
        }
        if (f1()) {
            this.f12053e.w();
        } else {
            this.f12053e.j();
        }
        boolean z5 = this.f12026F0 || this.f12028G0;
        this.f12020C0.f12118k = this.f12085w && this.f12062k0 != null && ((z4 = this.f12025F) || z5 || this.f12067n.f12160h) && (!z4 || this.f12065m.hasStableIds());
        B b5 = this.f12020C0;
        b5.f12119l = b5.f12118k && z5 && !this.f12025F && f1();
    }

    private Ta.C getScrollingChildHelper() {
        if (this.f12037M0 == null) {
            this.f12037M0 = new Ta.C(this);
        }
        return this.f12037M0;
    }

    private View h0() {
        F fI0;
        B b5 = this.f12020C0;
        int i5 = b5.f12120m;
        if (i5 == -1) {
            i5 = 0;
        }
        int iB = b5.b();
        for (int i6 = i5; i6 < iB; i6++) {
            F fI1 = i0(i6);
            if (fI1 == null) {
                break;
            }
            if (fI1.itemView.hasFocusable()) {
                return fI1.itemView;
            }
        }
        int iMin = Math.min(iB, i5);
        do {
            iMin--;
            if (iMin < 0 || (fI0 = i0(iMin)) == null) {
                return null;
            }
        } while (!fI0.itemView.hasFocusable());
        return fI0.itemView;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void i1(float f5, float f6, float f7, float f8) {
        boolean z4;
        boolean z5 = true;
        if (f6 >= 0.0f) {
            if (f6 > 0.0f) {
                X();
                androidx.core.widget.d.d(this.f12058i0, f6 / getWidth(), f7 / getHeight());
            } else {
                z4 = false;
            }
            if (f8 < 0.0f) {
                Y();
                androidx.core.widget.d.d(this.f12048W, (-f8) / getHeight(), f5 / getWidth());
            } else if (f8 > 0.0f) {
                V();
                androidx.core.widget.d.d(this.f12060j0, f8 / getHeight(), 1.0f - (f5 / getWidth()));
            } else {
                z5 = z4;
            }
            if (z5 && f6 == 0.0f && f8 == 0.0f) {
                return;
            }
            Q.b0(this);
        }
        W();
        androidx.core.widget.d.d(this.f12046V, (-f6) / getWidth(), 1.0f - (f7 / getHeight()));
        z4 = true;
        if (f8 < 0.0f) {
            Y();
            androidx.core.widget.d.d(this.f12048W, (-f8) / getHeight(), f5 / getWidth());
        } else if (f8 > 0.0f) {
            V();
            androidx.core.widget.d.d(this.f12060j0, f8 / getHeight(), 1.0f - (f5 / getWidth()));
        } else {
            z5 = z4;
        }
        if (z5) {
        }
        Q.b0(this);
    }

    private void k1() {
        View viewFindViewById;
        if (!this.f12090y0 || this.f12065m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f12011d1 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f12054f.n(focusedChild)) {
                    return;
                }
            } else if (this.f12054f.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewH0 = null;
        F fJ0 = (this.f12020C0.f12121n == -1 || !this.f12065m.hasStableIds()) ? null : j0(this.f12020C0.f12121n);
        if (fJ0 != null && !this.f12054f.n(fJ0.itemView) && fJ0.itemView.hasFocusable()) {
            viewH0 = fJ0.itemView;
        } else if (this.f12054f.g() > 0) {
            viewH0 = h0();
        }
        if (viewH0 != null) {
            int i5 = this.f12020C0.f12122o;
            if (i5 != -1 && (viewFindViewById = viewH0.findViewById(i5)) != null && viewFindViewById.isFocusable()) {
                viewH0 = viewFindViewById;
            }
            viewH0.requestFocus();
        }
    }

    private void l1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f12046V;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f12046V.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f12048W;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f12048W.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f12058i0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f12058i0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f12060j0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f12060j0.isFinished();
        }
        if (zIsFinished) {
            Q.b0(this);
        }
    }

    private void m(F f5) {
        View view = f5.itemView;
        boolean z4 = view.getParent() == this;
        this.f12051c.O(r0(view));
        if (f5.isTmpDetached()) {
            this.f12054f.c(view, -1, view.getLayoutParams(), true);
        } else if (z4) {
            this.f12054f.k(view);
        } else {
            this.f12054f.b(view, true);
        }
    }

    private int m1(int i5, float f5) {
        float height = f5 / getHeight();
        float width = i5 / getWidth();
        EdgeEffect edgeEffect = this.f12046V;
        float f6 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f12058i0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f12058i0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f12058i0, width, height);
                    if (androidx.core.widget.d.b(this.f12058i0) == 0.0f) {
                        this.f12058i0.onRelease();
                    }
                    f6 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f12046V.onRelease();
            } else {
                float f7 = -androidx.core.widget.d.d(this.f12046V, -width, 1.0f - height);
                if (androidx.core.widget.d.b(this.f12046V) == 0.0f) {
                    this.f12046V.onRelease();
                }
                f6 = f7;
            }
            invalidate();
        }
        return Math.round(f6 * getWidth());
    }

    private int n1(int i5, float f5) {
        float width = f5 / getWidth();
        float height = i5 / getHeight();
        EdgeEffect edgeEffect = this.f12048W;
        float f6 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f12060j0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f12060j0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f12060j0, height, 1.0f - width);
                    if (androidx.core.widget.d.b(this.f12060j0) == 0.0f) {
                        this.f12060j0.onRelease();
                    }
                    f6 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f12048W.onRelease();
            } else {
                float f7 = -androidx.core.widget.d.d(this.f12048W, -height, width);
                if (androidx.core.widget.d.b(this.f12048W) == 0.0f) {
                    this.f12048W.onRelease();
                }
                f6 = f7;
            }
            invalidate();
        }
        return Math.round(f6 * getHeight());
    }

    static F s0(View view) {
        if (view == null) {
            return null;
        }
        return ((q) view.getLayoutParams()).f12177a;
    }

    private void t(F f5, F f6, m.c cVar, m.c cVar2, boolean z4, boolean z5) {
        f5.setIsRecyclable(false);
        if (z4) {
            m(f5);
        }
        if (f5 != f6) {
            if (z5) {
                m(f6);
            }
            f5.mShadowedHolder = f6;
            m(f5);
            this.f12051c.O(f5);
            f6.setIsRecyclable(false);
            f6.mShadowingHolder = f5;
        }
        if (this.f12062k0.b(f5, f6, cVar, cVar2)) {
            e1();
        }
    }

    static void u0(View view, Rect rect) {
        q qVar = (q) view.getLayoutParams();
        Rect rect2 = qVar.f12178b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
    }

    private int v0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private void v1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f12059j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof q) {
            q qVar = (q) layoutParams;
            if (!qVar.f12179c) {
                Rect rect = qVar.f12178b;
                Rect rect2 = this.f12059j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f12059j);
            offsetRectIntoDescendantCoords(view, this.f12059j);
        }
        this.f12067n.B1(this, view, this.f12059j, !this.f12085w, view2 == null);
    }

    private String w0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void w1() {
        B b5 = this.f12020C0;
        b5.f12121n = -1L;
        b5.f12120m = -1;
        b5.f12122o = -1;
    }

    private void x() {
        x1();
        setScrollState(0);
    }

    private void x1() {
        VelocityTracker velocityTracker = this.f12068n0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        Q1(0);
        l1();
    }

    static void y(F f5) {
        WeakReference<RecyclerView> weakReference = f5.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == f5.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            f5.mNestedRecyclerView = null;
        }
    }

    private void y1() {
        int absoluteAdapterPosition;
        View focusedChild = (this.f12090y0 && hasFocus() && this.f12065m != null) ? getFocusedChild() : null;
        F fD0 = focusedChild != null ? d0(focusedChild) : null;
        if (fD0 == null) {
            w1();
            return;
        }
        this.f12020C0.f12121n = this.f12065m.hasStableIds() ? fD0.getItemId() : -1L;
        B b5 = this.f12020C0;
        if (this.f12025F) {
            absoluteAdapterPosition = -1;
        } else {
            absoluteAdapterPosition = fD0.isRemoved() ? fD0.mOldPosition : fD0.getAbsoluteAdapterPosition();
        }
        b5.f12120m = absoluteAdapterPosition;
        this.f12020C0.f12122o = v0(fD0.itemView);
    }

    void A(int i5, int i6) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f12046V;
        if (edgeEffect == null || edgeEffect.isFinished() || i5 <= 0) {
            zIsFinished = false;
        } else {
            this.f12046V.onRelease();
            zIsFinished = this.f12046V.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f12058i0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i5 < 0) {
            this.f12058i0.onRelease();
            zIsFinished |= this.f12058i0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f12048W;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i6 > 0) {
            this.f12048W.onRelease();
            zIsFinished |= this.f12048W.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f12060j0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i6 < 0) {
            this.f12060j0.onRelease();
            zIsFinished |= this.f12060j0.isFinished();
        }
        if (zIsFinished) {
            Q.b0(this);
        }
    }

    boolean A1(int i5, int i6, MotionEvent motionEvent, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        E();
        if (this.f12065m != null) {
            int[] iArr = this.f12040P0;
            iArr[0] = 0;
            iArr[1] = 0;
            B1(i5, i6, iArr);
            int[] iArr2 = this.f12040P0;
            int i12 = iArr2[0];
            int i13 = iArr2[1];
            i10 = i5 - i12;
            i11 = i6 - i13;
            i9 = i13;
            i8 = i12;
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
        }
        if (!this.f12073q.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f12040P0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        Q(i8, i9, i10, i11, this.f12038N0, i7, iArr3);
        int[] iArr4 = this.f12040P0;
        int i14 = iArr4[0];
        int i15 = i10 - i14;
        int i16 = iArr4[1];
        int i17 = i11 - i16;
        boolean z4 = (i14 == 0 && i16 == 0) ? false : true;
        int i18 = this.f12074q0;
        int[] iArr5 = this.f12038N0;
        int i19 = iArr5[0];
        this.f12074q0 = i18 - i19;
        int i20 = this.f12076r0;
        int i21 = iArr5[1];
        this.f12076r0 = i20 - i21;
        int[] iArr6 = this.f12039O0;
        iArr6[0] = iArr6[0] + i19;
        iArr6[1] = iArr6[1] + i21;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !Ta.A.a(motionEvent, 8194)) {
                i1(motionEvent.getX(), i15, motionEvent.getY(), i17);
            }
            A(i5, i6);
        }
        if (i8 != 0 || i9 != 0) {
            S(i8, i9);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z4 && i8 == 0 && i9 == 0) ? false : true;
    }

    int B(int i5) {
        return C(i5, this.f12046V, this.f12058i0, getWidth());
    }

    void B1(int i5, int i6, int[] iArr) {
        M1();
        Y0();
        p047j0.k.a("RV Scroll");
        a0(this.f12020C0);
        int iF1 = i5 != 0 ? this.f12067n.F1(i5, this.f12051c, this.f12020C0) : 0;
        int iH1 = i6 != 0 ? this.f12067n.H1(i6, this.f12051c, this.f12020C0) : 0;
        p047j0.k.b();
        u1();
        Z0();
        P1(false);
        if (iArr != null) {
            iArr[0] = iF1;
            iArr[1] = iH1;
        }
    }

    public void C1(int i5) {
        if (this.f12091z) {
            return;
        }
        R1();
        p pVar = this.f12067n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.G1(i5);
            awakenScrollBars();
        }
    }

    int D(int i5) {
        return C(i5, this.f12048W, this.f12060j0, getHeight());
    }

    public boolean D0() {
        return !this.f12085w || this.f12025F || this.f12053e.p();
    }

    void E() {
        if (!this.f12085w || this.f12025F) {
            p047j0.k.a("RV FullInvalidate");
            L();
            p047j0.k.b();
            return;
        }
        if (this.f12053e.p()) {
            if (!this.f12053e.o(4) || this.f12053e.o(11)) {
                if (this.f12053e.p()) {
                    p047j0.k.a("RV FullInvalidate");
                    L();
                    p047j0.k.b();
                    return;
                }
                return;
            }
            p047j0.k.a("RV PartialInvalidate");
            M1();
            Y0();
            this.f12053e.w();
            if (!this.f12089y) {
                if (E0()) {
                    L();
                } else {
                    this.f12053e.i();
                }
            }
            P1(true);
            Z0();
            p047j0.k.b();
        }
    }

    boolean E1(F f5, int i5) {
        if (!L0()) {
            Q.v0(f5.itemView, i5);
            return true;
        }
        f5.mPendingAccessibilityState = i5;
        this.f12041Q0.add(f5);
        return false;
    }

    void F0() {
        this.f12053e = new C0920a(new C0919f());
    }

    void G(int i5, int i6) {
        setMeasuredDimension(p.y(i5, getPaddingLeft() + getPaddingRight(), Q.A(this)), p.y(i6, getPaddingTop() + getPaddingBottom(), Q.z(this)));
    }

    boolean G1(AccessibilityEvent accessibilityEvent) {
        if (!L0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? p071o0.b.a(accessibilityEvent) : 0;
        this.f12017B |= iA != 0 ? iA : 0;
        return true;
    }

    public void H1(int i5, int i6) {
        I1(i5, i6, null);
    }

    void I(View view) {
        F fS0 = s0(view);
        W0(view);
        h hVar = this.f12065m;
        if (hVar != null && fS0 != null) {
            hVar.onViewAttachedToWindow(fS0);
        }
        List<r> list = this.f12023E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f12023E.get(size).d(view);
            }
        }
    }

    void I0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R$dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R$dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R$dimen.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + Z());
        }
    }

    public void I1(int i5, int i6, Interpolator interpolator) {
        J1(i5, i6, interpolator, Integer.MIN_VALUE);
    }

    void J(View view) {
        F fS0 = s0(view);
        X0(view);
        h hVar = this.f12065m;
        if (hVar != null && fS0 != null) {
            hVar.onViewDetachedFromWindow(fS0);
        }
        List<r> list = this.f12023E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f12023E.get(size).b(view);
            }
        }
    }

    void J0() {
        this.f12060j0 = null;
        this.f12048W = null;
        this.f12058i0 = null;
        this.f12046V = null;
    }

    public void J1(int i5, int i6, Interpolator interpolator, int i7) {
        K1(i5, i6, interpolator, i7, false);
    }

    boolean K0() {
        AccessibilityManager accessibilityManager = this.f12021D;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    void K1(int i5, int i6, Interpolator interpolator, int i7, boolean z4) {
        p pVar = this.f12067n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f12091z) {
            return;
        }
        if (!pVar.v()) {
            i5 = 0;
        }
        if (!this.f12067n.w()) {
            i6 = 0;
        }
        if (i5 == 0 && i6 == 0) {
            return;
        }
        if (i7 != Integer.MIN_VALUE && i7 <= 0) {
            scrollBy(i5, i6);
            return;
        }
        if (z4) {
            int i8 = i5 != 0 ? 1 : 0;
            if (i6 != 0) {
                i8 |= 2;
            }
            N1(i8, 1);
        }
        this.f12092z0.e(i5, i6, i7, interpolator);
    }

    void L() {
        if (this.f12065m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f12067n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f12020C0.f12117j = false;
        boolean z4 = this.f12043S0 && !(this.f12044T0 == getWidth() && this.f12045U0 == getHeight());
        this.f12044T0 = 0;
        this.f12045U0 = 0;
        this.f12043S0 = false;
        if (this.f12020C0.f12112e == 1) {
            M();
            this.f12067n.I1(this);
            N();
        } else if (this.f12053e.q() || z4 || this.f12067n.v0() != getWidth() || this.f12067n.h0() != getHeight()) {
            this.f12067n.I1(this);
            N();
        } else {
            this.f12067n.I1(this);
        }
        O();
    }

    public boolean L0() {
        return this.f12029H > 0;
    }

    public void L1(int i5) {
        if (this.f12091z) {
            return;
        }
        p pVar = this.f12067n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.R1(this, this.f12020C0, i5);
        }
    }

    void M1() {
        int i5 = this.f12087x + 1;
        this.f12087x = i5;
        if (i5 != 1 || this.f12091z) {
            return;
        }
        this.f12089y = false;
    }

    void N0(int i5) {
        if (this.f12067n == null) {
            return;
        }
        setScrollState(2);
        this.f12067n.G1(i5);
        awakenScrollBars();
    }

    public boolean N1(int i5, int i6) {
        return getScrollingChildHelper().p(i5, i6);
    }

    void O0() {
        int iJ = this.f12054f.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            ((q) this.f12054f.i(i5).getLayoutParams()).f12179c = true;
        }
        this.f12051c.s();
    }

    public boolean P(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        return getScrollingChildHelper().d(i5, i6, iArr, iArr2, i7);
    }

    void P0() {
        int iJ = this.f12054f.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            F fS0 = s0(this.f12054f.i(i5));
            if (fS0 != null && !fS0.shouldIgnore()) {
                fS0.addFlags(6);
            }
        }
        O0();
        this.f12051c.t();
    }

    void P1(boolean z4) {
        if (this.f12087x < 1) {
            this.f12087x = 1;
        }
        if (!z4 && !this.f12091z) {
            this.f12089y = false;
        }
        if (this.f12087x == 1) {
            if (z4 && this.f12089y && !this.f12091z && this.f12067n != null && this.f12065m != null) {
                L();
            }
            if (!this.f12091z) {
                this.f12089y = false;
            }
        }
        this.f12087x--;
    }

    public final void Q(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        getScrollingChildHelper().e(i5, i6, i7, i8, iArr, i9, iArr2);
    }

    public void Q1(int i5) {
        getScrollingChildHelper().r(i5);
    }

    void R(int i5) {
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.m1(i5);
        }
        c1(i5);
        u uVar = this.f12022D0;
        if (uVar != null) {
            uVar.a(this, i5);
        }
        List<u> list = this.f12024E0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f12024E0.get(size).a(this, i5);
            }
        }
    }

    public void R0(int i5) {
        int iG = this.f12054f.g();
        for (int i6 = 0; i6 < iG; i6++) {
            this.f12054f.f(i6).offsetLeftAndRight(i5);
        }
    }

    public void R1() {
        setScrollState(0);
        S1();
    }

    void S(int i5, int i6) {
        this.f12031I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i5, scrollY - i6);
        d1(i5, i6);
        u uVar = this.f12022D0;
        if (uVar != null) {
            uVar.b(this, i5, i6);
        }
        List<u> list = this.f12024E0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f12024E0.get(size).b(this, i5, i6);
            }
        }
        this.f12031I--;
    }

    public void S0(int i5) {
        int iG = this.f12054f.g();
        for (int i6 = 0; i6 < iG; i6++) {
            this.f12054f.f(i6).offsetTopAndBottom(i5);
        }
    }

    void T() {
        int i5;
        for (int size = this.f12041Q0.size() - 1; size >= 0; size--) {
            F f5 = this.f12041Q0.get(size);
            if (f5.itemView.getParent() == this && !f5.shouldIgnore() && (i5 = f5.mPendingAccessibilityState) != -1) {
                Q.v0(f5.itemView, i5);
                f5.mPendingAccessibilityState = -1;
            }
        }
        this.f12041Q0.clear();
    }

    void T0(int i5, int i6) {
        int iJ = this.f12054f.j();
        for (int i7 = 0; i7 < iJ; i7++) {
            F fS0 = s0(this.f12054f.i(i7));
            if (fS0 != null && !fS0.shouldIgnore() && fS0.mPosition >= i5) {
                fS0.offsetPosition(i6, false);
                this.f12020C0.f12114g = true;
            }
        }
        this.f12051c.v(i5, i6);
        requestLayout();
    }

    void T1(int i5, int i6, Object obj) {
        int i7;
        int iJ = this.f12054f.j();
        int i8 = i5 + i6;
        for (int i9 = 0; i9 < iJ; i9++) {
            View viewI = this.f12054f.i(i9);
            F fS0 = s0(viewI);
            if (fS0 != null && !fS0.shouldIgnore() && (i7 = fS0.mPosition) >= i5 && i7 < i8) {
                fS0.addFlags(2);
                fS0.addChangePayload(obj);
                ((q) viewI.getLayoutParams()).f12179c = true;
            }
        }
        this.f12051c.R(i5, i6);
    }

    void U0(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int iJ = this.f12054f.j();
        if (i5 < i6) {
            i9 = -1;
            i8 = i5;
            i7 = i6;
        } else {
            i7 = i5;
            i8 = i6;
            i9 = 1;
        }
        for (int i11 = 0; i11 < iJ; i11++) {
            F fS0 = s0(this.f12054f.i(i11));
            if (fS0 != null && (i10 = fS0.mPosition) >= i8 && i10 <= i7) {
                if (i10 == i5) {
                    fS0.offsetPosition(i6 - i5, false);
                } else {
                    fS0.offsetPosition(i9, false);
                }
                this.f12020C0.f12114g = true;
            }
        }
        this.f12051c.w(i5, i6);
        requestLayout();
    }

    void V() {
        if (this.f12060j0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f12033J.a(this, 3);
        this.f12060j0 = edgeEffectA;
        if (this.f12056h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void V0(int i5, int i6, boolean z4) {
        int i7 = i5 + i6;
        int iJ = this.f12054f.j();
        for (int i8 = 0; i8 < iJ; i8++) {
            F fS0 = s0(this.f12054f.i(i8));
            if (fS0 != null && !fS0.shouldIgnore()) {
                int i9 = fS0.mPosition;
                if (i9 >= i7) {
                    fS0.offsetPosition(-i6, z4);
                    this.f12020C0.f12114g = true;
                } else if (i9 >= i5) {
                    fS0.flagRemovedAndOffsetPosition(i5 - 1, -i6, z4);
                    this.f12020C0.f12114g = true;
                }
            }
        }
        this.f12051c.x(i5, i6, z4);
        requestLayout();
    }

    void W() {
        if (this.f12046V != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f12033J.a(this, 0);
        this.f12046V = edgeEffectA;
        if (this.f12056h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void X() {
        if (this.f12058i0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f12033J.a(this, 2);
        this.f12058i0 = edgeEffectA;
        if (this.f12056h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Y() {
        if (this.f12048W != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f12033J.a(this, 1);
        this.f12048W = edgeEffectA;
        if (this.f12056h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void Y0() {
        this.f12029H++;
    }

    String Z() {
        return " " + super.toString() + ", adapter:" + this.f12065m + ", layout:" + this.f12067n + ", context:" + getContext();
    }

    void Z0() {
        a1(true);
    }

    final void a0(B b5) {
        if (getScrollState() != 2) {
            b5.f12123p = 0;
            b5.f12124q = 0;
        } else {
            OverScroller overScroller = this.f12092z0.f12127c;
            b5.f12123p = overScroller.getFinalX() - overScroller.getCurrX();
            b5.f12124q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void a1(boolean z4) {
        int i5 = this.f12029H - 1;
        this.f12029H = i5;
        if (i5 < 1) {
            this.f12029H = 0;
            if (z4) {
                K();
                T();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i5, int i6) {
        p pVar = this.f12067n;
        if (pVar == null || !pVar.N0(this, arrayList, i5, i6)) {
            super.addFocusables(arrayList, i5, i6);
        }
    }

    public View b0(float f5, float f6) {
        for (int iG = this.f12054f.g() - 1; iG >= 0; iG--) {
            View viewF = this.f12054f.f(iG);
            float translationX = viewF.getTranslationX();
            float translationY = viewF.getTranslationY();
            if (f5 >= viewF.getLeft() + translationX && f5 <= viewF.getRight() + translationX && f6 >= viewF.getTop() + translationY && f6 <= viewF.getBottom() + translationY) {
                return viewF;
            }
        }
        return null;
    }

    public View c0(View view) {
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

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof q) && this.f12067n.x((q) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        p pVar = this.f12067n;
        if (pVar != null && pVar.v()) {
            return this.f12067n.B(this.f12020C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        p pVar = this.f12067n;
        if (pVar != null && pVar.v()) {
            return this.f12067n.C(this.f12020C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        p pVar = this.f12067n;
        if (pVar != null && pVar.v()) {
            return this.f12067n.D(this.f12020C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        p pVar = this.f12067n;
        if (pVar != null && pVar.w()) {
            return this.f12067n.E(this.f12020C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        p pVar = this.f12067n;
        if (pVar != null && pVar.w()) {
            return this.f12067n.F(this.f12020C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        p pVar = this.f12067n;
        if (pVar != null && pVar.w()) {
            return this.f12067n.G(this.f12020C0);
        }
        return 0;
    }

    public F d0(View view) {
        View viewC0 = c0(view);
        if (viewC0 == null) {
            return null;
        }
        return r0(viewC0);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z4) {
        return getScrollingChildHelper().a(f5, f6, z4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return getScrollingChildHelper().b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i5, i6, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return getScrollingChildHelper().f(i5, i6, i7, i8, iArr);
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
        boolean z4;
        super.draw(canvas);
        int size = this.f12073q.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            this.f12073q.get(i5).onDrawOver(canvas, this, this.f12020C0);
        }
        EdgeEffect edgeEffect = this.f12046V;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z4 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f12056h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f12046V;
            z4 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f12048W;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f12056h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f12048W;
            z4 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f12058i0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f12056h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f12058i0;
            z4 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f12060j0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f12056h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f12060j0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z5 = true;
            }
            z4 |= z5;
            canvas.restoreToCount(iSave4);
        }
        if ((z4 || this.f12062k0 == null || this.f12073q.size() <= 0 || !this.f12062k0.p()) ? z4 : true) {
            Q.b0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j5) {
        return super.drawChild(canvas, view, j5);
    }

    void e1() {
        if (this.f12032I0 || !this.f12079t) {
            return;
        }
        Q.c0(this, this.f12042R0);
        this.f12032I0 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i5) {
        View viewR0;
        boolean z4;
        View viewY0 = this.f12067n.Y0(view, i5);
        if (viewY0 != null) {
            return viewY0;
        }
        boolean z5 = (this.f12065m == null || this.f12067n == null || L0() || this.f12091z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z5 && (i5 == 2 || i5 == 1)) {
            if (this.f12067n.w()) {
                int i6 = i5 == 2 ? 130 : 33;
                z4 = focusFinder.findNextFocus(this, view, i6) == null;
                if (f12010c1) {
                    i5 = i6;
                }
            } else {
                z4 = false;
            }
            if (!z4 && this.f12067n.v()) {
                int i7 = (this.f12067n.k0() == 1) ^ (i5 == 2) ? 66 : 17;
                boolean z6 = focusFinder.findNextFocus(this, view, i7) == null;
                if (f12010c1) {
                    i5 = i7;
                }
                z4 = z6;
            }
            if (z4) {
                E();
                if (c0(view) == null) {
                    return null;
                }
                M1();
                this.f12067n.R0(view, i5, this.f12051c, this.f12020C0);
                P1(false);
            }
            viewR0 = focusFinder.findNextFocus(this, view, i5);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i5);
            if (viewFindNextFocus == null && z5) {
                E();
                if (c0(view) == null) {
                    return null;
                }
                M1();
                viewR0 = this.f12067n.R0(view, i5, this.f12051c, this.f12020C0);
                P1(false);
            } else {
                viewR0 = viewFindNextFocus;
            }
        }
        if (viewR0 == null || viewR0.hasFocusable()) {
            return M0(view, viewR0, i5) ? viewR0 : super.focusSearch(view, i5);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i5);
        }
        v1(viewR0, null);
        return view;
    }

    void g(int i5, int i6) {
        if (i5 < 0) {
            W();
            if (this.f12046V.isFinished()) {
                this.f12046V.onAbsorb(-i5);
            }
        } else if (i5 > 0) {
            X();
            if (this.f12058i0.isFinished()) {
                this.f12058i0.onAbsorb(i5);
            }
        }
        if (i6 < 0) {
            Y();
            if (this.f12048W.isFinished()) {
                this.f12048W.onAbsorb(-i6);
            }
        } else if (i6 > 0) {
            V();
            if (this.f12060j0.isFinished()) {
                this.f12060j0.onAbsorb(i6);
            }
        }
        if (i5 == 0 && i6 == 0) {
            return;
        }
        Q.b0(this);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.f12067n;
        if (pVar != null) {
            return pVar.O();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Z());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.f12067n;
        if (pVar != null) {
            return pVar.P(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Z());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f12065m;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.f12067n;
        return pVar != null ? pVar.R() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i5, int i6) {
        k kVar = this.f12035K0;
        return kVar == null ? super.getChildDrawingOrder(i5, i6) : kVar.a(i5, i6);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f12056h;
    }

    public androidx.recyclerview.widget.v getCompatAccessibilityDelegate() {
        return this.f12034J0;
    }

    public l getEdgeEffectFactory() {
        return this.f12033J;
    }

    public m getItemAnimator() {
        return this.f12062k0;
    }

    public int getItemDecorationCount() {
        return this.f12073q.size();
    }

    public p getLayoutManager() {
        return this.f12067n;
    }

    public int getMaxFlingVelocity() {
        return this.f12084v0;
    }

    public int getMinFlingVelocity() {
        return this.f12082u0;
    }

    long getNanoTime() {
        if (f12009b1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public s getOnFlingListener() {
        return this.f12080t0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f12090y0;
    }

    public v getRecycledViewPool() {
        return this.f12051c.i();
    }

    public int getScrollState() {
        return this.f12064l0;
    }

    void h1(boolean z4) {
        this.f12027G = z4 | this.f12027G;
        this.f12025F = true;
        P0();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public F i0(int i5) {
        F f5 = null;
        if (this.f12025F) {
            return null;
        }
        int iJ = this.f12054f.j();
        for (int i6 = 0; i6 < iJ; i6++) {
            F fS0 = s0(this.f12054f.i(i6));
            if (fS0 != null && !fS0.isRemoved() && n0(fS0) == i5) {
                if (!this.f12054f.n(fS0.itemView)) {
                    return fS0;
                }
                f5 = fS0;
            }
        }
        return f5;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f12079t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f12091z;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public F j0(long j5) {
        h hVar = this.f12065m;
        F f5 = null;
        if (hVar != null && hVar.hasStableIds()) {
            int iJ = this.f12054f.j();
            for (int i5 = 0; i5 < iJ; i5++) {
                F fS0 = s0(this.f12054f.i(i5));
                if (fS0 != null && !fS0.isRemoved() && fS0.getItemId() == j5) {
                    if (!this.f12054f.n(fS0.itemView)) {
                        return fS0;
                    }
                    f5 = fS0;
                }
            }
        }
        return f5;
    }

    void j1(F f5, m.c cVar) {
        f5.setFlags(0, 8192);
        if (this.f12020C0.f12116i && f5.isUpdated() && !f5.isRemoved() && !f5.shouldIgnore()) {
            this.f12055g.c(o0(f5), f5);
        }
        this.f12055g.e(f5, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    F k0(int i5, boolean z4) {
        int iJ = this.f12054f.j();
        F f5 = null;
        for (int i6 = 0; i6 < iJ; i6++) {
            F fS0 = s0(this.f12054f.i(i6));
            if (fS0 != null && !fS0.isRemoved()) {
                if (z4) {
                    if (fS0.mPosition != i5) {
                        continue;
                    } else {
                        if (this.f12054f.n(fS0.itemView)) {
                            return fS0;
                        }
                        f5 = fS0;
                    }
                } else if (fS0.getLayoutPosition() != i5) {
                    continue;
                } else {
                    if (this.f12054f.n(fS0.itemView)) {
                        return fS0;
                    }
                    f5 = fS0;
                }
            }
        }
        return f5;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public boolean m0(int i5, int i6) {
        int iMax;
        int i7;
        p pVar = this.f12067n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f12091z) {
            return false;
        }
        int iV = pVar.v();
        boolean zW = this.f12067n.w();
        if (iV == 0 || Math.abs(i5) < this.f12082u0) {
            i5 = 0;
        }
        if (!zW || Math.abs(i6) < this.f12082u0) {
            i6 = 0;
        }
        if (i5 == 0 && i6 == 0) {
            return false;
        }
        if (i5 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f12046V;
            if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f12058i0;
                if (edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (F1(this.f12058i0, i5, getWidth())) {
                    this.f12058i0.onAbsorb(i5);
                    i5 = 0;
                }
            } else {
                int i8 = -i5;
                if (F1(this.f12046V, i8, getWidth())) {
                    this.f12046V.onAbsorb(i8);
                    i5 = 0;
                }
            }
            iMax = i5;
            i5 = 0;
        }
        if (i6 == 0) {
            i7 = i6;
            i6 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f12048W;
            if (edgeEffect3 == null || androidx.core.widget.d.b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f12060j0;
                if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f) {
                    i7 = i6;
                    i6 = 0;
                } else if (F1(this.f12060j0, i6, getHeight())) {
                    this.f12060j0.onAbsorb(i6);
                    i6 = 0;
                }
            } else {
                int i9 = -i6;
                if (F1(this.f12048W, i9, getHeight())) {
                    this.f12048W.onAbsorb(i9);
                    i6 = 0;
                }
            }
            i7 = 0;
        }
        if (iMax != 0 || i6 != 0) {
            int i10 = this.f12084v0;
            iMax = Math.max(-i10, Math.min(iMax, i10));
            int i11 = this.f12084v0;
            i6 = Math.max(-i11, Math.min(i6, i11));
            this.f12092z0.b(iMax, i6);
        }
        if (i5 == 0 && i7 == 0) {
            return (iMax == 0 && i6 == 0) ? false : true;
        }
        float f5 = i5;
        float f6 = i7;
        if (!dispatchNestedPreFling(f5, f6)) {
            boolean z4 = iV != 0 || zW;
            dispatchNestedFling(f5, f6, z4);
            s sVar = this.f12080t0;
            if (sVar != null && sVar.a(i5, i7)) {
                return true;
            }
            if (z4) {
                if (zW) {
                    iV = (iV == true ? 1 : 0) | 2;
                }
                N1(iV, 1);
                int i12 = this.f12084v0;
                int iMax2 = Math.max(-i12, Math.min(i5, i12));
                int i13 = this.f12084v0;
                this.f12092z0.b(iMax2, Math.max(-i13, Math.min(i7, i13)));
                return true;
            }
        }
        return false;
    }

    public void n(o oVar) {
        o(oVar, -1);
    }

    int n0(F f5) {
        if (f5.hasAnyOfTheFlags(524) || !f5.isBound()) {
            return -1;
        }
        return this.f12053e.e(f5.mPosition);
    }

    public void o(o oVar, int i5) {
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.r("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f12073q.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i5 < 0) {
            this.f12073q.add(oVar);
        } else {
            this.f12073q.add(i5, oVar);
        }
        O0();
        requestLayout();
    }

    long o0(F f5) {
        return this.f12065m.hasStableIds() ? f5.getItemId() : f5.mPosition;
    }

    void o1() {
        m mVar = this.f12062k0;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.t1(this.f12051c);
            this.f12067n.u1(this.f12051c);
        }
        this.f12051c.c();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f12029H = 0;
        this.f12079t = true;
        this.f12085w = this.f12085w && !isLayoutRequested();
        this.f12051c.z();
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.K(this);
        }
        this.f12032I0 = false;
        if (f12009b1) {
            ThreadLocal<androidx.recyclerview.widget.k> threadLocal = androidx.recyclerview.widget.k.f12418e;
            androidx.recyclerview.widget.k kVar = threadLocal.get();
            this.f12016A0 = kVar;
            if (kVar == null) {
                this.f12016A0 = new androidx.recyclerview.widget.k();
                Display displayS = Q.s(this);
                if (isInEditMode() || displayS == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayS.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.k kVar2 = this.f12016A0;
                kVar2.f12422c = (long) (1.0E9f / refreshRate);
                threadLocal.set(kVar2);
            }
            this.f12016A0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.k kVar;
        super.onDetachedFromWindow();
        m mVar = this.f12062k0;
        if (mVar != null) {
            mVar.k();
        }
        R1();
        this.f12079t = false;
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.L(this, this.f12051c);
        }
        this.f12041Q0.clear();
        removeCallbacks(this.f12042R0);
        this.f12055g.j();
        this.f12051c.A();
        p090s0.a.b(this);
        if (!f12009b1 || (kVar = this.f12016A0) == null) {
            return;
        }
        kVar.j(this);
        this.f12016A0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f12073q.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f12073q.get(i5).onDraw(canvas, this, this.f12020C0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f5;
        float axisValue;
        if (this.f12067n != null && !this.f12091z && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f5 = this.f12067n.w() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f12067n.v() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f12067n.w()) {
                    f5 = -axisValue2;
                } else if (this.f12067n.v()) {
                    axisValue = axisValue2;
                    f5 = 0.0f;
                } else {
                    f5 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f5 = 0.0f;
                axisValue = 0.0f;
            }
            if (f5 != 0.0f || axisValue != 0.0f) {
                Q0((int) (axisValue * this.f12086w0), (int) (f5 * this.f12088x0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        if (this.f12091z) {
            return false;
        }
        this.f12077s = null;
        if (e0(motionEvent)) {
            x();
            return true;
        }
        p pVar = this.f12067n;
        if (pVar == null) {
            return false;
        }
        boolean zV = pVar.v();
        boolean zW = this.f12067n.w();
        if (this.f12068n0 == null) {
            this.f12068n0 = VelocityTracker.obtain();
        }
        this.f12068n0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f12015A) {
                this.f12015A = false;
            }
            this.f12066m0 = motionEvent.getPointerId(0);
            int x4 = (int) (motionEvent.getX() + 0.5f);
            this.f12074q0 = x4;
            this.f12070o0 = x4;
            int y4 = (int) (motionEvent.getY() + 0.5f);
            this.f12076r0 = y4;
            this.f12072p0 = y4;
            if (O1(motionEvent) || this.f12064l0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                Q1(1);
            }
            int[] iArr = this.f12039O0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i5 = zV;
            if (zW) {
                i5 = (zV ? 1 : 0) | 2;
            }
            N1(i5, 0);
        } else if (actionMasked == 1) {
            this.f12068n0.clear();
            Q1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f12066m0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f12066m0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f12064l0 != 1) {
                int i6 = x5 - this.f12070o0;
                int i7 = y5 - this.f12072p0;
                if (!zV || Math.abs(i6) <= this.f12078s0) {
                    z4 = false;
                } else {
                    this.f12074q0 = x5;
                    z4 = true;
                }
                if (zW && Math.abs(i7) > this.f12078s0) {
                    this.f12076r0 = y5;
                    z4 = true;
                }
                if (z4) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            x();
        } else if (actionMasked == 5) {
            this.f12066m0 = motionEvent.getPointerId(actionIndex);
            int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f12074q0 = x6;
            this.f12070o0 = x6;
            int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f12076r0 = y6;
            this.f12072p0 = y6;
        } else if (actionMasked == 6) {
            b1(motionEvent);
        }
        return this.f12064l0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        p047j0.k.a("RV OnLayout");
        L();
        p047j0.k.b();
        this.f12085w = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        p pVar = this.f12067n;
        if (pVar == null) {
            G(i5, i6);
            return;
        }
        boolean z4 = false;
        if (pVar.z0()) {
            int mode = View.MeasureSpec.getMode(i5);
            int mode2 = View.MeasureSpec.getMode(i6);
            this.f12067n.h1(this.f12051c, this.f12020C0, i5, i6);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z4 = true;
            }
            this.f12043S0 = z4;
            if (z4 || this.f12065m == null) {
                return;
            }
            if (this.f12020C0.f12112e == 1) {
                M();
            }
            this.f12067n.J1(i5, i6);
            this.f12020C0.f12117j = true;
            N();
            this.f12067n.M1(i5, i6);
            if (this.f12067n.P1()) {
                this.f12067n.J1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f12020C0.f12117j = true;
                N();
                this.f12067n.M1(i5, i6);
            }
            this.f12044T0 = getMeasuredWidth();
            this.f12045U0 = getMeasuredHeight();
            return;
        }
        if (this.f12081u) {
            this.f12067n.h1(this.f12051c, this.f12020C0, i5, i6);
            return;
        }
        if (this.f12019C) {
            M1();
            Y0();
            g1();
            Z0();
            B b5 = this.f12020C0;
            if (b5.f12119l) {
                b5.f12115h = true;
            } else {
                this.f12053e.j();
                this.f12020C0.f12115h = false;
            }
            this.f12019C = false;
            P1(false);
        } else if (this.f12020C0.f12119l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f12065m;
        if (hVar != null) {
            this.f12020C0.f12113f = hVar.getItemCount();
        } else {
            this.f12020C0.f12113f = 0;
        }
        M1();
        this.f12067n.h1(this.f12051c, this.f12020C0, i5, i6);
        P1(false);
        this.f12020C0.f12115h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (L0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i5, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        this.f12052d = zVar;
        super.onRestoreInstanceState(zVar.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        z zVar2 = this.f12052d;
        if (zVar2 != null) {
            zVar.b(zVar2);
            return zVar;
        }
        p pVar = this.f12067n;
        if (pVar != null) {
            zVar.f12197c = pVar.l1();
            return zVar;
        }
        zVar.f12197c = null;
        return zVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        if (i5 == i7 && i6 == i8) {
            return;
        }
        J0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v45 int) = (r1v25 int), (r1v49 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i5;
        boolean z4;
        if (this.f12091z || this.f12015A) {
            return false;
        }
        if (U(motionEvent)) {
            x();
            return true;
        }
        p pVar = this.f12067n;
        if (pVar == null) {
            return false;
        }
        boolean zV = pVar.v();
        boolean zW = this.f12067n.w();
        if (this.f12068n0 == null) {
            this.f12068n0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f12039O0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f12039O0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f12068n0.addMovement(motionEventObtain);
                this.f12068n0.computeCurrentVelocity(1000, this.f12084v0);
                float f5 = zV ? -this.f12068n0.getXVelocity(this.f12066m0) : 0.0f;
                float f6 = zW ? -this.f12068n0.getYVelocity(this.f12066m0) : 0.0f;
                if ((f5 == 0.0f && f6 == 0.0f) || !m0((int) f5, (int) f6)) {
                    setScrollState(0);
                }
                x1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f12066m0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f12066m0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x4 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y4 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f12074q0 - x4;
                int iMax2 = this.f12076r0 - y4;
                if (this.f12064l0 != 1) {
                    if (zV) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f12078s0) : Math.min(0, iMax + this.f12078s0);
                        if (iMax != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    if (zW) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f12078s0) : Math.min(0, iMax2 + this.f12078s0);
                        if (iMax2 != 0) {
                            z4 = true;
                        }
                    }
                    if (z4) {
                        setScrollState(1);
                    }
                }
                if (this.f12064l0 == 1) {
                    int[] iArr3 = this.f12040P0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iM1 = iMax - m1(iMax, motionEvent.getY());
                    int iN1 = iMax2 - n1(iMax2, motionEvent.getX());
                    if (P(zV ? iM1 : 0, zW ? iN1 : 0, this.f12040P0, this.f12038N0, 0)) {
                        int[] iArr4 = this.f12040P0;
                        iM1 -= iArr4[0];
                        iN1 -= iArr4[1];
                        int[] iArr5 = this.f12039O0;
                        int i6 = iArr5[0];
                        int[] iArr6 = this.f12038N0;
                        iArr5[0] = i6 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f12038N0;
                    this.f12074q0 = x4 - iArr7[0];
                    this.f12076r0 = y4 - iArr7[1];
                    if (A1(zV ? iM1 : 0, zW ? iN1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.k kVar = this.f12016A0;
                    if (kVar != null && (iM1 != 0 || iN1 != 0)) {
                        kVar.f(this, iM1, iN1);
                    }
                }
            } else if (actionMasked == 3) {
                x();
            } else if (actionMasked == 5) {
                this.f12066m0 = motionEvent.getPointerId(actionIndex);
                int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f12074q0 = x5;
                this.f12070o0 = x5;
                int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f12076r0 = y5;
                this.f12072p0 = y5;
            } else if (actionMasked == 6) {
                b1(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f12066m0 = motionEvent.getPointerId(0);
        int x6 = (int) (motionEvent.getX() + 0.5f);
        this.f12074q0 = x6;
        this.f12070o0 = x6;
        int y6 = (int) (motionEvent.getY() + 0.5f);
        this.f12076r0 = y6;
        this.f12072p0 = y6;
        if (zW) {
            i5 = zV;
            i5 = (zV ? 1 : 0) | 2;
        }
        i5 = zV;
        N1(i5, 0);
        this.f12068n0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void p(r rVar) {
        if (this.f12023E == null) {
            this.f12023E = new ArrayList();
        }
        this.f12023E.add(rVar);
    }

    public int p0(View view) {
        F fS0 = s0(view);
        if (fS0 != null) {
            return fS0.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    boolean p1(View view) {
        M1();
        boolean zR = this.f12054f.r(view);
        if (zR) {
            F fS0 = s0(view);
            this.f12051c.O(fS0);
            this.f12051c.H(fS0);
        }
        P1(!zR);
        return zR;
    }

    public void q(t tVar) {
        this.f12075r.add(tVar);
    }

    public int q0(View view) {
        F fS0 = s0(view);
        if (fS0 != null) {
            return fS0.getLayoutPosition();
        }
        return -1;
    }

    public void q1(o oVar) {
        p pVar = this.f12067n;
        if (pVar != null) {
            pVar.r("Cannot remove item decoration during a scroll  or layout");
        }
        this.f12073q.remove(oVar);
        if (this.f12073q.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        O0();
        requestLayout();
    }

    public void r(u uVar) {
        if (this.f12024E0 == null) {
            this.f12024E0 = new ArrayList();
        }
        this.f12024E0.add(uVar);
    }

    public F r0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return s0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public void r1(r rVar) {
        List<r> list = this.f12023E;
        if (list == null) {
            return;
        }
        list.remove(rVar);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z4) {
        F fS0 = s0(view);
        if (fS0 != null) {
            if (fS0.isTmpDetached()) {
                fS0.clearTmpDetachFlag();
            } else if (!fS0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + fS0 + Z());
            }
        }
        view.clearAnimation();
        J(view);
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f12067n.j1(this, this.f12020C0, view, view2) && view2 != null) {
            v1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        return this.f12067n.A1(this, view, rect, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        int size = this.f12075r.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f12075r.get(i5).e(z4);
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f12087x != 0 || this.f12091z) {
            this.f12089y = true;
        } else {
            super.requestLayout();
        }
    }

    void s(F f5, m.c cVar, m.c cVar2) {
        f5.setIsRecyclable(false);
        if (this.f12062k0.a(f5, cVar, cVar2)) {
            e1();
        }
    }

    public void s1(t tVar) {
        this.f12075r.remove(tVar);
        if (this.f12077s == tVar) {
            this.f12077s = null;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i5, int i6) {
        p pVar = this.f12067n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f12091z) {
            return;
        }
        boolean zV = pVar.v();
        boolean zW = this.f12067n.w();
        if (zV || zW) {
            if (!zV) {
                i5 = 0;
            }
            if (!zW) {
                i6 = 0;
            }
            A1(i5, i6, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i5, int i6) {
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
        this.f12034J0 = vVar;
        Q.k0(this, vVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        D1(hVar, false, true);
        h1(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar == this.f12035K0) {
            return;
        }
        this.f12035K0 = kVar;
        setChildrenDrawingOrderEnabled(kVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z4) {
        if (z4 != this.f12056h) {
            J0();
        }
        this.f12056h = z4;
        super.setClipToPadding(z4);
        if (this.f12085w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        p062m0.h.g(lVar);
        this.f12033J = lVar;
        J0();
    }

    public void setHasFixedSize(boolean z4) {
        this.f12081u = z4;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.f12062k0;
        if (mVar2 != null) {
            mVar2.k();
            this.f12062k0.w(null);
        }
        this.f12062k0 = mVar;
        if (mVar != null) {
            mVar.w(this.f12030H0);
        }
    }

    public void setItemViewCacheSize(int i5) {
        this.f12051c.L(i5);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z4) {
        suppressLayout(z4);
    }

    public void setLayoutManager(p pVar) {
        if (pVar == this.f12067n) {
            return;
        }
        R1();
        if (this.f12067n != null) {
            m mVar = this.f12062k0;
            if (mVar != null) {
                mVar.k();
            }
            this.f12067n.t1(this.f12051c);
            this.f12067n.u1(this.f12051c);
            this.f12051c.c();
            if (this.f12079t) {
                this.f12067n.L(this, this.f12051c);
            }
            this.f12067n.N1(null);
            this.f12067n = null;
        } else {
            this.f12051c.c();
        }
        this.f12054f.o();
        this.f12067n = pVar;
        if (pVar != null) {
            if (pVar.f12154b != null) {
                throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.f12154b.Z());
            }
            pVar.N1(this);
            if (this.f12079t) {
                this.f12067n.K(this);
            }
        }
        this.f12051c.P();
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
    public void setNestedScrollingEnabled(boolean z4) {
        getScrollingChildHelper().m(z4);
    }

    public void setOnFlingListener(s sVar) {
        this.f12080t0 = sVar;
    }

    @Deprecated
    public void setOnScrollListener(u uVar) {
        this.f12022D0 = uVar;
    }

    public void setPreserveFocusAfterLayout(boolean z4) {
        this.f12090y0 = z4;
    }

    public void setRecycledViewPool(v vVar) {
        this.f12051c.J(vVar);
    }

    @Deprecated
    public void setRecyclerListener(x xVar) {
        this.f12069o = xVar;
    }

    void setScrollState(int i5) {
        if (i5 == this.f12064l0) {
            return;
        }
        this.f12064l0 = i5;
        if (i5 != 2) {
            S1();
        }
        R(i5);
    }

    public void setScrollingTouchSlop(int i5) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i5 != 0) {
            if (i5 == 1) {
                this.f12078s0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i5 + "; using default value");
        }
        this.f12078s0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d5) {
        this.f12051c.K(d5);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i5) {
        return getScrollingChildHelper().o(i5);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z4) {
        if (z4 != this.f12091z) {
            v("Do not suppressLayout in layout or scroll");
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f12091z = true;
                this.f12015A = true;
                R1();
                return;
            }
            this.f12091z = false;
            if (this.f12089y && this.f12067n != null && this.f12065m != null) {
                requestLayout();
            }
            this.f12089y = false;
        }
    }

    public void t0(View view, Rect rect) {
        u0(view, rect);
    }

    public void t1(u uVar) {
        List<u> list = this.f12024E0;
        if (list != null) {
            list.remove(uVar);
        }
    }

    void u(F f5, m.c cVar, m.c cVar2) {
        m(f5);
        f5.setIsRecyclable(false);
        if (this.f12062k0.c(f5, cVar, cVar2)) {
            e1();
        }
    }

    void u1() {
        F f5;
        int iG = this.f12054f.g();
        for (int i5 = 0; i5 < iG; i5++) {
            View viewF = this.f12054f.f(i5);
            F fR0 = r0(viewF);
            if (fR0 != null && (f5 = fR0.mShadowingHolder) != null) {
                View view = f5.itemView;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    void v(String str) {
        if (L0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + Z());
        }
        if (this.f12031I > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + Z()));
        }
    }

    boolean w(F f5) {
        m mVar = this.f12062k0;
        return mVar == null || mVar.g(f5, f5.getUnmodifiedPayloads());
    }

    Rect x0(View view) {
        q qVar = (q) view.getLayoutParams();
        if (!qVar.f12179c) {
            return qVar.f12178b;
        }
        if (this.f12020C0.e() && (qVar.b() || qVar.d())) {
            return qVar.f12178b;
        }
        Rect rect = qVar.f12178b;
        rect.set(0, 0, 0, 0);
        int size = this.f12073q.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f12059j.set(0, 0, 0, 0);
            this.f12073q.get(i5).getItemOffsets(this.f12059j, view, this, this.f12020C0);
            int i6 = rect.left;
            Rect rect2 = this.f12059j;
            rect.left = i6 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        qVar.f12179c = false;
        return rect;
    }

    public o y0(int i5) {
        int itemDecorationCount = getItemDecorationCount();
        if (i5 >= 0 && i5 < itemDecorationCount) {
            return this.f12073q.get(i5);
        }
        throw new IndexOutOfBoundsException(i5 + " is an invalid index for size " + itemDecorationCount);
    }

    void z() {
        int iJ = this.f12054f.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            F fS0 = s0(this.f12054f.i(i5));
            if (!fS0.shouldIgnore()) {
                fS0.clearOldPosition();
            }
        }
        this.f12051c.d();
    }

    void z1() {
        int iJ = this.f12054f.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            F fS0 = s0(this.f12054f.i(i5));
            if (!fS0.shouldIgnore()) {
                fS0.saveOldPosition();
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f12050b = new y();
        this.f12051c = new w();
        this.f12055g = new androidx.recyclerview.widget.A();
        this.f12057i = new RunnableC0914a();
        this.f12059j = new Rect();
        this.f12061k = new Rect();
        this.f12063l = new RectF();
        this.f12071p = new ArrayList();
        this.f12073q = new ArrayList<>();
        this.f12075r = new ArrayList<>();
        this.f12087x = 0;
        this.f12025F = false;
        this.f12027G = false;
        this.f12029H = 0;
        this.f12031I = 0;
        this.f12033J = f12014g1;
        this.f12062k0 = new androidx.recyclerview.widget.g();
        this.f12064l0 = 0;
        this.f12066m0 = -1;
        this.f12086w0 = Float.MIN_VALUE;
        this.f12088x0 = Float.MIN_VALUE;
        this.f12090y0 = true;
        this.f12092z0 = new E();
        this.f12018B0 = f12009b1 ? new androidx.recyclerview.widget.k.b() : null;
        this.f12020C0 = new B();
        this.f12026F0 = false;
        this.f12028G0 = false;
        this.f12030H0 = new n();
        this.f12032I0 = false;
        this.f12036L0 = new int[2];
        this.f12038N0 = new int[2];
        this.f12039O0 = new int[2];
        this.f12040P0 = new int[2];
        this.f12041Q0 = new ArrayList();
        this.f12042R0 = new RunnableC0915b();
        this.f12044T0 = 0;
        this.f12045U0 = 0;
        this.f12047V0 = new C0917d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f12078s0 = viewConfiguration.getScaledTouchSlop();
        this.f12086w0 = U.e(viewConfiguration, context);
        this.f12088x0 = U.h(viewConfiguration, context);
        this.f12082u0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12084v0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f12049a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f12062k0.w(this.f12030H0);
        F0();
        H0();
        G0();
        if (Q.w(this) == 0) {
            Q.v0(this, 1);
        }
        this.f12021D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.v(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i5, 0);
        Q.i0(this, context, R$styleable.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i5, 0);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f12056h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_android_clipToPadding, true);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_fastScrollEnabled, false);
        this.f12083v = z4;
        if (z4) {
            I0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        F(context, string, attributeSet, i5, 0);
        int[] iArr = f12004W0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i5, 0);
        Q.i0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i5, 0);
        boolean z5 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z5);
        p090s0.a.d(this, true);
    }

    public static class z extends p095t0.a {
        public static final Parcelable.Creator<z> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f12197c;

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
            public z[] newArray(int i5) {
                return new z[i5];
            }
        }

        z(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f12197c = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        void b(z zVar) {
            this.f12197c = zVar.f12197c;
        }

        @Override // p095t0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeParcelable(this.f12197c, 0);
        }

        z(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        F f12177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f12178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12179c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12180d;

        public q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f12178b = new Rect();
            this.f12179c = true;
            this.f12180d = false;
        }

        public int a() {
            return this.f12177a.getLayoutPosition();
        }

        public boolean b() {
            return this.f12177a.isUpdated();
        }

        public boolean c() {
            return this.f12177a.isRemoved();
        }

        public boolean d() {
            return this.f12177a.isInvalid();
        }

        public q(int i5, int i6) {
            super(i5, i6);
            this.f12178b = new Rect();
            this.f12179c = true;
            this.f12180d = false;
        }

        public q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f12178b = new Rect();
            this.f12179c = true;
            this.f12180d = false;
        }

        public q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f12178b = new Rect();
            this.f12179c = true;
            this.f12180d = false;
        }

        public q(q qVar) {
            super((ViewGroup.LayoutParams) qVar);
            this.f12178b = new Rect();
            this.f12179c = true;
            this.f12180d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f12067n;
        if (pVar != null) {
            return pVar.Q(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Z());
    }

    public static abstract class j {
        public void c(int i5, int i6, Object obj) {
            b(i5, i6);
        }

        public void a() {
        }

        public void b(int i5, int i6) {
        }

        public void d(int i5, int i6) {
        }

        public void f(int i5, int i6) {
        }

        public void e(int i5, int i6, int i7) {
        }
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f12142a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<a> f12143b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f12144c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f12145d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f12146e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f12147f = 250;

        public interface a {
            void a();
        }

        interface b {
            void a(F f5);
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f12148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f12149b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f12150c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f12151d;

            public c a(F f5) {
                return b(f5, 0);
            }

            public c b(F f5, int i5) {
                View view = f5.itemView;
                this.f12148a = view.getLeft();
                this.f12149b = view.getTop();
                this.f12150c = view.getRight();
                this.f12151d = view.getBottom();
                return this;
            }
        }

        static int e(F f5) {
            int i5 = f5.mFlags;
            int i6 = i5 & 14;
            if (f5.isInvalid()) {
                return 4;
            }
            if ((i5 & 4) == 0) {
                int oldPosition = f5.getOldPosition();
                int absoluteAdapterPosition = f5.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i6 | 2048;
                }
            }
            return i6;
        }

        public abstract boolean a(F f5, c cVar, c cVar2);

        public abstract boolean b(F f5, F f6, c cVar, c cVar2);

        public abstract boolean c(F f5, c cVar, c cVar2);

        public abstract boolean d(F f5, c cVar, c cVar2);

        public abstract boolean f(F f5);

        public boolean g(F f5, List<Object> list) {
            return f(f5);
        }

        public final void h(F f5) {
            s(f5);
            b bVar = this.f12142a;
            if (bVar != null) {
                bVar.a(f5);
            }
        }

        public final void i() {
            int size = this.f12143b.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f12143b.get(i5).a();
            }
            this.f12143b.clear();
        }

        public abstract void j(F f5);

        public abstract void k();

        public long l() {
            return this.f12144c;
        }

        public long m() {
            return this.f12147f;
        }

        public long n() {
            return this.f12146e;
        }

        public long o() {
            return this.f12145d;
        }

        public abstract boolean p();

        public final boolean q(a aVar) {
            boolean zP = p();
            if (aVar != null) {
                if (!zP) {
                    aVar.a();
                    return zP;
                }
                this.f12143b.add(aVar);
            }
            return zP;
        }

        public c r() {
            return new c();
        }

        public c t(B b5, F f5) {
            return r().a(f5);
        }

        public c u(B b5, F f5, int i5, List<Object> list) {
            return r().a(f5);
        }

        public abstract void v();

        void w(b bVar) {
            this.f12142a = bVar;
        }

        public void s(F f5) {
        }
    }

    public static abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f12153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f12154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.z.b f12155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.z.b f12156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.z f12157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.z f12158f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        A f12159g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f12160h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f12161i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f12162j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f12163k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f12164l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f12165m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f12166n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f12167o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f12168p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f12169q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f12170r;

        class a implements androidx.recyclerview.widget.z.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.z.b
            public View a(int i5) {
                return p.this.T(i5);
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
            public View a(int i5) {
                return p.this.T(i5);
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
            void a(int i5, int i6);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f12173a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f12174b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f12175c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f12176d;
        }

        public p() {
            a aVar = new a();
            this.f12155c = aVar;
            b bVar = new b();
            this.f12156d = bVar;
            this.f12157e = new androidx.recyclerview.widget.z(aVar);
            this.f12158f = new androidx.recyclerview.widget.z(bVar);
            this.f12160h = false;
            this.f12161i = false;
            this.f12162j = false;
            this.f12163k = true;
            this.f12164l = true;
        }

        private boolean A0(RecyclerView recyclerView, int i5, int i6) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int iV0 = v0() - getPaddingRight();
            int iH0 = h0() - getPaddingBottom();
            Rect rect = this.f12154b.f12059j;
            a0(focusedChild, rect);
            return rect.left - i5 < iV0 && rect.right - i5 > paddingLeft && rect.top - i6 < iH0 && rect.bottom - i6 > paddingTop;
        }

        private static boolean E0(int i5, int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (i7 > 0 && i5 != i7) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i5;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i5;
            }
            return true;
        }

        private void E1(w wVar, int i5, View view) {
            F fS0 = RecyclerView.s0(view);
            if (fS0.shouldIgnore()) {
                return;
            }
            if (fS0.isInvalid() && !fS0.isRemoved() && !this.f12154b.f12065m.hasStableIds()) {
                z1(i5);
                wVar.H(fS0);
            } else {
                I(i5);
                wVar.I(view);
                this.f12154b.f12055g.k(fS0);
            }
        }

        private void J(int i5, View view) {
            this.f12153a.d(i5);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int V(int i5, int i6, int i7, int i8, boolean z4) {
            int iMax = Math.max(0, i5 - i7);
            if (z4) {
                if (i8 >= 0) {
                    i6 = 1073741824;
                } else if (i8 != -1 || (i6 != Integer.MIN_VALUE && (i6 == 0 || i6 != 1073741824))) {
                    i6 = 0;
                    i8 = 0;
                } else {
                    i8 = iMax;
                }
            } else if (i8 >= 0) {
                i6 = 1073741824;
            } else if (i8 == -1) {
                i8 = iMax;
            } else if (i8 != -2) {
                i6 = 0;
                i8 = 0;
            } else if (i6 == Integer.MIN_VALUE || i6 == 1073741824) {
                i8 = iMax;
                i6 = Integer.MIN_VALUE;
            } else {
                i8 = iMax;
                i6 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i8, i6);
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
            int i5 = left - paddingLeft;
            int iMin = Math.min(0, i5);
            int i6 = top - paddingTop;
            int iMin2 = Math.min(0, i6);
            int i7 = iWidth - iV0;
            int iMax = Math.max(0, i7);
            int iMax2 = Math.max(0, iHeight - iH0);
            if (k0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i5, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i7);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i6, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public static d p0(Context context, AttributeSet attributeSet, int i5, int i6) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i5, i6);
            dVar.f12173a = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 1);
            dVar.f12174b = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_spanCount, 1);
            dVar.f12175c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_reverseLayout, false);
            dVar.f12176d = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        private void q(View view, int i5, boolean z4) {
            F fS0 = RecyclerView.s0(view);
            if (z4 || fS0.isRemoved()) {
                this.f12154b.f12055g.b(fS0);
            } else {
                this.f12154b.f12055g.p(fS0);
            }
            q qVar = (q) view.getLayoutParams();
            if (fS0.wasReturnedFromScrap() || fS0.isScrap()) {
                if (fS0.isScrap()) {
                    fS0.unScrap();
                } else {
                    fS0.clearReturnedFromScrapFlag();
                }
                this.f12153a.c(view, i5, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f12154b) {
                int iM = this.f12153a.m(view);
                if (i5 == -1) {
                    i5 = this.f12153a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f12154b.indexOfChild(view) + this.f12154b.Z());
                }
                if (iM != i5) {
                    this.f12154b.f12067n.J0(iM, i5);
                }
            } else {
                this.f12153a.a(view, i5, false);
                qVar.f12179c = true;
                A a5 = this.f12159g;
                if (a5 != null && a5.h()) {
                    this.f12159g.k(view);
                }
            }
            if (qVar.f12180d) {
                fS0.itemView.invalidate();
                qVar.f12180d = false;
            }
        }

        public static int y(int i5, int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i6, i7) : size;
            }
            return Math.min(size, Math.max(i6, i7));
        }

        public boolean A1(RecyclerView recyclerView, View view, Rect rect, boolean z4) {
            return B1(recyclerView, view, rect, z4, false);
        }

        public int B(B b5) {
            return 0;
        }

        public final boolean B0() {
            return this.f12164l;
        }

        public boolean B1(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z5) {
            int[] iArrW = W(view, rect);
            int i5 = iArrW[0];
            int i6 = iArrW[1];
            if ((z5 && !A0(recyclerView, i5, i6)) || (i5 == 0 && i6 == 0)) {
                return false;
            }
            if (z4) {
                recyclerView.scrollBy(i5, i6);
            } else {
                recyclerView.H1(i5, i6);
            }
            return true;
        }

        public int C(B b5) {
            return 0;
        }

        public boolean C0(w wVar, B b5) {
            return false;
        }

        public void C1() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int D(B b5) {
            return 0;
        }

        public boolean D0() {
            return this.f12163k;
        }

        public void D1() {
            this.f12160h = true;
        }

        public int E(B b5) {
            return 0;
        }

        public int F(B b5) {
            return 0;
        }

        public boolean F0() {
            A a5 = this.f12159g;
            return a5 != null && a5.h();
        }

        @SuppressLint({"UnknownNullness"})
        public int F1(int i5, w wVar, B b5) {
            return 0;
        }

        public int G(B b5) {
            return 0;
        }

        public boolean G0(View view, boolean z4, boolean z5) {
            boolean z6 = this.f12157e.b(view, 24579) && this.f12158f.b(view, 24579);
            return z4 ? z6 : !z6;
        }

        public void H(w wVar) {
            for (int iU = U() - 1; iU >= 0; iU--) {
                E1(wVar, iU, T(iU));
            }
        }

        public void H0(View view, int i5, int i6, int i7, int i8) {
            q qVar = (q) view.getLayoutParams();
            Rect rect = qVar.f12178b;
            view.layout(i5 + rect.left + ((ViewGroup.MarginLayoutParams) qVar).leftMargin, i6 + rect.top + ((ViewGroup.MarginLayoutParams) qVar).topMargin, (i7 - rect.right) - ((ViewGroup.MarginLayoutParams) qVar).rightMargin, (i8 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
        }

        @SuppressLint({"UnknownNullness"})
        public int H1(int i5, w wVar, B b5) {
            return 0;
        }

        public void I(int i5) {
            J(i5, T(i5));
        }

        public void I0(View view, int i5, int i6) {
            q qVar = (q) view.getLayoutParams();
            Rect rectX0 = this.f12154b.x0(view);
            int i7 = i5 + rectX0.left + rectX0.right;
            int i8 = i6 + rectX0.top + rectX0.bottom;
            int iV = V(v0(), w0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i7, ((ViewGroup.MarginLayoutParams) qVar).width, v());
            int iV2 = V(h0(), i0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i8, ((ViewGroup.MarginLayoutParams) qVar).height, w());
            if (O1(view, iV, iV2, qVar)) {
                view.measure(iV, iV2);
            }
        }

        void I1(RecyclerView recyclerView) {
            J1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void J0(int i5, int i6) {
            View viewT = T(i5);
            if (viewT != null) {
                I(i5);
                s(viewT, i6);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i5 + this.f12154b.toString());
            }
        }

        void J1(int i5, int i6) {
            this.f12169q = View.MeasureSpec.getSize(i5);
            int mode = View.MeasureSpec.getMode(i5);
            this.f12167o = mode;
            if (mode == 0 && !RecyclerView.f12007Z0) {
                this.f12169q = 0;
            }
            this.f12170r = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i6);
            this.f12168p = mode2;
            if (mode2 != 0 || RecyclerView.f12007Z0) {
                return;
            }
            this.f12170r = 0;
        }

        void K(RecyclerView recyclerView) {
            this.f12161i = true;
            O0(recyclerView);
        }

        public void K0(int i5) {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                recyclerView.R0(i5);
            }
        }

        public void K1(int i5, int i6) {
            this.f12154b.setMeasuredDimension(i5, i6);
        }

        void L(RecyclerView recyclerView, w wVar) {
            this.f12161i = false;
            Q0(recyclerView, wVar);
        }

        public void L0(int i5) {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                recyclerView.S0(i5);
            }
        }

        public void L1(Rect rect, int i5, int i6) {
            K1(y(i5, rect.width() + getPaddingLeft() + getPaddingRight(), n0()), y(i6, rect.height() + getPaddingTop() + getPaddingBottom(), m0()));
        }

        public View M(View view) {
            View viewC0;
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView == null || (viewC0 = recyclerView.c0(view)) == null || this.f12153a.n(viewC0)) {
                return null;
            }
            return viewC0;
        }

        void M1(int i5, int i6) {
            int iU = U();
            if (iU == 0) {
                this.f12154b.G(i5, i6);
                return;
            }
            int i7 = Integer.MIN_VALUE;
            int i8 = Integer.MAX_VALUE;
            int i9 = Integer.MIN_VALUE;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < iU; i11++) {
                View viewT = T(i11);
                Rect rect = this.f12154b.f12059j;
                a0(viewT, rect);
                int i12 = rect.left;
                if (i12 < i10) {
                    i10 = i12;
                }
                int i13 = rect.right;
                if (i13 > i7) {
                    i7 = i13;
                }
                int i14 = rect.top;
                if (i14 < i8) {
                    i8 = i14;
                }
                int i15 = rect.bottom;
                if (i15 > i9) {
                    i9 = i15;
                }
            }
            this.f12154b.f12059j.set(i10, i8, i7, i9);
            L1(this.f12154b.f12059j, i5, i6);
        }

        public View N(int i5) {
            int iU = U();
            for (int i6 = 0; i6 < iU; i6++) {
                View viewT = T(i6);
                F fS0 = RecyclerView.s0(viewT);
                if (fS0 != null && fS0.getLayoutPosition() == i5 && !fS0.shouldIgnore() && (this.f12154b.f12020C0.e() || !fS0.isRemoved())) {
                    return viewT;
                }
            }
            return null;
        }

        public boolean N0(RecyclerView recyclerView, ArrayList<View> arrayList, int i5, int i6) {
            return false;
        }

        void N1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f12154b = null;
                this.f12153a = null;
                this.f12169q = 0;
                this.f12170r = 0;
            } else {
                this.f12154b = recyclerView;
                this.f12153a = recyclerView.f12054f;
                this.f12169q = recyclerView.getWidth();
                this.f12170r = recyclerView.getHeight();
            }
            this.f12167o = 1073741824;
            this.f12168p = 1073741824;
        }

        @SuppressLint({"UnknownNullness"})
        public abstract q O();

        boolean O1(View view, int i5, int i6, q qVar) {
            return (!view.isLayoutRequested() && this.f12163k && E0(view.getWidth(), i5, ((ViewGroup.MarginLayoutParams) qVar).width) && E0(view.getHeight(), i6, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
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

        boolean Q1(View view, int i5, int i6, q qVar) {
            return (this.f12163k && E0(view.getMeasuredWidth(), i5, ((ViewGroup.MarginLayoutParams) qVar).width) && E0(view.getMeasuredHeight(), i6, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public int R() {
            return -1;
        }

        public View R0(View view, int i5, w wVar, B b5) {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public void R1(RecyclerView recyclerView, B b5, int i5) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int S(View view) {
            return ((q) view.getLayoutParams()).f12178b.bottom;
        }

        public void S0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f12154b;
            T0(recyclerView.f12051c, recyclerView.f12020C0, accessibilityEvent);
        }

        @SuppressLint({"UnknownNullness"})
        public void S1(A a5) {
            A a6 = this.f12159g;
            if (a6 != null && a5 != a6 && a6.h()) {
                this.f12159g.r();
            }
            this.f12159g = a5;
            a5.q(this.f12154b, this);
        }

        public View T(int i5) {
            f fVar = this.f12153a;
            if (fVar != null) {
                return fVar.f(i5);
            }
            return null;
        }

        public void T0(w wVar, B b5, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z4 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f12154b.canScrollVertically(-1) && !this.f12154b.canScrollHorizontally(-1) && !this.f12154b.canScrollHorizontally(1)) {
                z4 = false;
            }
            accessibilityEvent.setScrollable(z4);
            h hVar = this.f12154b.f12065m;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.getItemCount());
            }
        }

        void T1() {
            A a5 = this.f12159g;
            if (a5 != null) {
                a5.r();
            }
        }

        public int U() {
            f fVar = this.f12153a;
            if (fVar != null) {
                return fVar.g();
            }
            return 0;
        }

        public void U0(w wVar, B b5, p071o0.h hVar) {
            if (this.f12154b.canScrollVertically(-1) || this.f12154b.canScrollHorizontally(-1)) {
                hVar.a(8192);
                hVar.x0(true);
            }
            if (this.f12154b.canScrollVertically(1) || this.f12154b.canScrollHorizontally(1)) {
                hVar.a(4096);
                hVar.x0(true);
            }
            hVar.f0(o0.h.e.a(r0(wVar, b5), Y(wVar, b5), C0(wVar, b5), s0(wVar, b5)));
        }

        public boolean U1() {
            return false;
        }

        void V0(p071o0.h hVar) {
            RecyclerView recyclerView = this.f12154b;
            U0(recyclerView.f12051c, recyclerView.f12020C0, hVar);
        }

        void W0(View view, p071o0.h hVar) {
            F fS0 = RecyclerView.s0(view);
            if (fS0 == null || fS0.isRemoved() || this.f12153a.n(fS0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f12154b;
            X0(recyclerView.f12051c, recyclerView.f12020C0, view, hVar);
        }

        public boolean X() {
            RecyclerView recyclerView = this.f12154b;
            return recyclerView != null && recyclerView.f12056h;
        }

        public int Y(w wVar, B b5) {
            return -1;
        }

        public View Y0(View view, int i5) {
            return null;
        }

        public int Z(View view) {
            return view.getBottom() + S(view);
        }

        public void a0(View view, Rect rect) {
            RecyclerView.u0(view, rect);
        }

        public int b0(View view) {
            return view.getLeft() - l0(view);
        }

        public int c0(View view) {
            Rect rect = ((q) view.getLayoutParams()).f12178b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int d0(View view) {
            Rect rect = ((q) view.getLayoutParams()).f12178b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int e0(View view) {
            return view.getRight() + q0(view);
        }

        public void e1(RecyclerView recyclerView, int i5, int i6, Object obj) {
            d1(recyclerView, i5, i6);
        }

        public int f0(View view) {
            return view.getTop() - t0(view);
        }

        @SuppressLint({"UnknownNullness"})
        public void f1(w wVar, B b5) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public View g0() {
            View focusedChild;
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f12153a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return Q.C(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return Q.D(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int h0() {
            return this.f12170r;
        }

        public void h1(w wVar, B b5, int i5, int i6) {
            this.f12154b.G(i5, i6);
        }

        public int i0() {
            return this.f12168p;
        }

        @Deprecated
        public boolean i1(RecyclerView recyclerView, View view, View view2) {
            return F0() || recyclerView.L0();
        }

        public int j0() {
            RecyclerView recyclerView = this.f12154b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public boolean j1(RecyclerView recyclerView, B b5, View view, View view2) {
            return i1(recyclerView, view, view2);
        }

        public int k0() {
            return Q.y(this.f12154b);
        }

        public int l0(View view) {
            return ((q) view.getLayoutParams()).f12178b.left;
        }

        public Parcelable l1() {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public void m(View view) {
            n(view, -1);
        }

        public int m0() {
            return Q.z(this.f12154b);
        }

        @SuppressLint({"UnknownNullness"})
        public void n(View view, int i5) {
            q(view, i5, true);
        }

        public int n0() {
            return Q.A(this.f12154b);
        }

        void n1(A a5) {
            if (this.f12159g == a5) {
                this.f12159g = null;
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void o(View view) {
            p(view, -1);
        }

        public int o0(View view) {
            return ((q) view.getLayoutParams()).a();
        }

        boolean o1(int i5, Bundle bundle) {
            RecyclerView recyclerView = this.f12154b;
            return p1(recyclerView.f12051c, recyclerView.f12020C0, i5, bundle);
        }

        @SuppressLint({"UnknownNullness"})
        public void p(View view, int i5) {
            q(view, i5, false);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
  0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean p1(w wVar, B b5, int i5, Bundle bundle) {
            int paddingTop;
            int paddingLeft;
            int i6;
            int i7;
            if (this.f12154b == null) {
                return false;
            }
            int iH0 = h0();
            int iV0 = v0();
            Rect rect = new Rect();
            if (this.f12154b.getMatrix().isIdentity() && this.f12154b.getGlobalVisibleRect(rect)) {
                iH0 = rect.height();
                iV0 = rect.width();
            }
            if (i5 == 4096) {
                paddingTop = this.f12154b.canScrollVertically(1) ? (iH0 - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.f12154b.canScrollHorizontally(1)) {
                    paddingLeft = (iV0 - getPaddingLeft()) - getPaddingRight();
                    i6 = paddingTop;
                    i7 = paddingLeft;
                } else {
                    i6 = paddingTop;
                    i7 = 0;
                }
            } else if (i5 != 8192) {
                i7 = 0;
                i6 = 0;
            } else {
                paddingTop = this.f12154b.canScrollVertically(-1) ? -((iH0 - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.f12154b.canScrollHorizontally(-1)) {
                    paddingLeft = -((iV0 - getPaddingLeft()) - getPaddingRight());
                    i6 = paddingTop;
                    i7 = paddingLeft;
                } else {
                    i6 = paddingTop;
                    i7 = 0;
                }
            }
            if (i6 == 0 && i7 == 0) {
                return false;
            }
            this.f12154b.K1(i7, i6, null, Integer.MIN_VALUE, true);
            return true;
        }

        public int q0(View view) {
            return ((q) view.getLayoutParams()).f12178b.right;
        }

        boolean q1(View view, int i5, Bundle bundle) {
            RecyclerView recyclerView = this.f12154b;
            return r1(recyclerView.f12051c, recyclerView.f12020C0, view, i5, bundle);
        }

        @SuppressLint({"UnknownNullness"})
        public void r(String str) {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                recyclerView.v(str);
            }
        }

        public int r0(w wVar, B b5) {
            return -1;
        }

        public boolean r1(w wVar, B b5, View view, int i5, Bundle bundle) {
            return false;
        }

        public void s(View view, int i5) {
            t(view, i5, (q) view.getLayoutParams());
        }

        public int s0(w wVar, B b5) {
            return 0;
        }

        public void s1() {
            for (int iU = U() - 1; iU >= 0; iU--) {
                this.f12153a.q(iU);
            }
        }

        public void t(View view, int i5, q qVar) {
            F fS0 = RecyclerView.s0(view);
            if (fS0.isRemoved()) {
                this.f12154b.f12055g.b(fS0);
            } else {
                this.f12154b.f12055g.p(fS0);
            }
            this.f12153a.c(view, i5, qVar, fS0.isRemoved());
        }

        public int t0(View view) {
            return ((q) view.getLayoutParams()).f12178b.top;
        }

        public void t1(w wVar) {
            for (int iU = U() - 1; iU >= 0; iU--) {
                if (!RecyclerView.s0(T(iU)).shouldIgnore()) {
                    w1(iU, wVar);
                }
            }
        }

        public void u(View view, Rect rect) {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.x0(view));
            }
        }

        public void u0(View view, boolean z4, Rect rect) {
            Matrix matrix;
            if (z4) {
                Rect rect2 = ((q) view.getLayoutParams()).f12178b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f12154b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f12154b.f12063l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        void u1(w wVar) {
            int iJ = wVar.j();
            for (int i5 = iJ - 1; i5 >= 0; i5--) {
                View viewN = wVar.n(i5);
                F fS0 = RecyclerView.s0(viewN);
                if (!fS0.shouldIgnore()) {
                    fS0.setIsRecyclable(false);
                    if (fS0.isTmpDetached()) {
                        this.f12154b.removeDetachedView(viewN, false);
                    }
                    m mVar = this.f12154b.f12062k0;
                    if (mVar != null) {
                        mVar.j(fS0);
                    }
                    fS0.setIsRecyclable(true);
                    wVar.D(viewN);
                }
            }
            wVar.e();
            if (iJ > 0) {
                this.f12154b.invalidate();
            }
        }

        public boolean v() {
            return false;
        }

        public int v0() {
            return this.f12169q;
        }

        public void v1(View view, w wVar) {
            y1(view);
            wVar.G(view);
        }

        public boolean w() {
            return false;
        }

        public int w0() {
            return this.f12167o;
        }

        public void w1(int i5, w wVar) {
            View viewT = T(i5);
            z1(i5);
            wVar.G(viewT);
        }

        public boolean x(q qVar) {
            return qVar != null;
        }

        boolean x0() {
            int iU = U();
            for (int i5 = 0; i5 < iU; i5++) {
                ViewGroup.LayoutParams layoutParams = T(i5).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean x1(Runnable runnable) {
            RecyclerView recyclerView = this.f12154b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public boolean y0() {
            return this.f12161i;
        }

        @SuppressLint({"UnknownNullness"})
        public void y1(View view) {
            this.f12153a.p(view);
        }

        public boolean z0() {
            return this.f12162j;
        }

        public void z1(int i5) {
            if (T(i5) != null) {
                this.f12153a.q(i5);
            }
        }

        public void G1(int i5) {
        }

        public void O0(RecyclerView recyclerView) {
        }

        @Deprecated
        public void P0(RecyclerView recyclerView) {
        }

        public void a1(RecyclerView recyclerView) {
        }

        @SuppressLint({"UnknownNullness"})
        public void g1(B b5) {
        }

        @SuppressLint({"UnknownNullness"})
        public void k1(Parcelable parcelable) {
        }

        public void m1(int i5) {
        }

        @SuppressLint({"UnknownNullness"})
        public void A(int i5, c cVar) {
        }

        public void M0(h hVar, h hVar2) {
        }

        public void Z0(RecyclerView recyclerView, int i5, int i6) {
        }

        public void c1(RecyclerView recyclerView, int i5, int i6) {
        }

        public void d1(RecyclerView recyclerView, int i5, int i6) {
        }

        public void X0(w wVar, B b5, View view, p071o0.h hVar) {
        }

        public void b1(RecyclerView recyclerView, int i5, int i6, int i7) {
        }

        @SuppressLint({"UnknownNullness"})
        public void z(int i5, int i6, B b5, c cVar) {
        }
    }

    public final class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<F> f12188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<F> f12189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<F> f12190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<F> f12191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        v f12194g;

        public w() {
            ArrayList<F> arrayList = new ArrayList<>();
            this.f12188a = arrayList;
            this.f12189b = null;
            this.f12190c = new ArrayList<>();
            this.f12191d = Collections.unmodifiableList(arrayList);
            this.f12192e = 2;
            this.f12193f = 2;
        }

        private void B(h<?> hVar) {
            C(hVar, false);
        }

        private void C(h<?> hVar, boolean z4) {
            v vVar = this.f12194g;
            if (vVar != null) {
                vVar.e(hVar, z4);
            }
        }

        private boolean M(F f5, int i5, int i6, long j5) {
            f5.mBindingAdapter = null;
            f5.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = f5.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j5 != Long.MAX_VALUE && !this.f12194g.m(itemViewType, nanoTime, j5)) {
                return false;
            }
            RecyclerView.this.f12065m.bindViewHolder(f5, i5);
            this.f12194g.f(f5.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            b(f5);
            if (!RecyclerView.this.f12020C0.e()) {
                return true;
            }
            f5.mPreLayoutPosition = i6;
            return true;
        }

        private void b(F f5) {
            if (RecyclerView.this.K0()) {
                View view = f5.itemView;
                if (Q.w(view) == 0) {
                    Q.v0(view, 1);
                }
                androidx.recyclerview.widget.v vVar = RecyclerView.this.f12034J0;
                if (vVar == null) {
                    return;
                }
                C1292a c1292aN = vVar.n();
                if (c1292aN instanceof androidx.recyclerview.widget.v.a) {
                    ((androidx.recyclerview.widget.v.a) c1292aN).o(view);
                }
                Q.k0(view, c1292aN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z4) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z4) {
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

        private void r(F f5) {
            View view = f5.itemView;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f12194g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f12065m == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f12194g.b(RecyclerView.this.f12065m);
            }
        }

        void A() {
            for (int i5 = 0; i5 < this.f12190c.size(); i5++) {
                p090s0.a.a(this.f12190c.get(i5).itemView);
            }
            B(RecyclerView.this.f12065m);
        }

        void D(View view) {
            F fS0 = RecyclerView.s0(view);
            fS0.mScrapContainer = null;
            fS0.mInChangeScrap = false;
            fS0.clearReturnedFromScrapFlag();
            H(fS0);
        }

        void E() {
            for (int size = this.f12190c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f12190c.clear();
            if (RecyclerView.f12009b1) {
                RecyclerView.this.f12018B0.b();
            }
        }

        void F(int i5) {
            a(this.f12190c.get(i5), true);
            this.f12190c.remove(i5);
        }

        public void G(View view) {
            F fS0 = RecyclerView.s0(view);
            if (fS0.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (fS0.isScrap()) {
                fS0.unScrap();
            } else if (fS0.wasReturnedFromScrap()) {
                fS0.clearReturnedFromScrapFlag();
            }
            H(fS0);
            if (RecyclerView.this.f12062k0 == null || fS0.isRecyclable()) {
                return;
            }
            RecyclerView.this.f12062k0.j(fS0);
        }

        void H(F f5) {
            boolean z4;
            boolean z5 = false;
            boolean z6 = true;
            if (f5.isScrap() || f5.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(f5.isScrap());
                sb.append(" isAttached:");
                sb.append(f5.itemView.getParent() != null);
                sb.append(RecyclerView.this.Z());
                throw new IllegalArgumentException(sb.toString());
            }
            if (f5.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + f5 + RecyclerView.this.Z());
            }
            if (f5.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.Z());
            }
            boolean zDoesTransientStatePreventRecycling = f5.doesTransientStatePreventRecycling();
            h hVar = RecyclerView.this.f12065m;
            if ((hVar != null && zDoesTransientStatePreventRecycling && hVar.onFailedToRecycleView(f5)) || f5.isRecyclable()) {
                if (this.f12193f <= 0 || f5.hasAnyOfTheFlags(526)) {
                    z4 = false;
                } else {
                    int size = this.f12190c.size();
                    if (size >= this.f12193f && size > 0) {
                        F(0);
                        size--;
                    }
                    if (RecyclerView.f12009b1 && size > 0 && !RecyclerView.this.f12018B0.d(f5.mPosition)) {
                        int i5 = size - 1;
                        while (i5 >= 0) {
                            if (!RecyclerView.this.f12018B0.d(this.f12190c.get(i5).mPosition)) {
                                break;
                            } else {
                                i5--;
                            }
                        }
                        size = i5 + 1;
                    }
                    this.f12190c.add(size, f5);
                    z4 = true;
                }
                if (z4) {
                    z6 = false;
                } else {
                    a(f5, true);
                }
                z5 = z4;
            } else {
                z6 = false;
            }
            RecyclerView.this.f12055g.q(f5);
            if (z5 || z6 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            p090s0.a.a(f5.itemView);
            f5.mBindingAdapter = null;
            f5.mOwnerRecyclerView = null;
        }

        void I(View view) {
            F fS0 = RecyclerView.s0(view);
            if (!fS0.hasAnyOfTheFlags(12) && fS0.isUpdated() && !RecyclerView.this.w(fS0)) {
                if (this.f12189b == null) {
                    this.f12189b = new ArrayList<>();
                }
                fS0.setScrapContainer(this, true);
                this.f12189b.add(fS0);
                return;
            }
            if (!fS0.isInvalid() || fS0.isRemoved() || RecyclerView.this.f12065m.hasStableIds()) {
                fS0.setScrapContainer(this, false);
                this.f12188a.add(fS0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.Z());
            }
        }

        void J(v vVar) {
            B(RecyclerView.this.f12065m);
            v vVar2 = this.f12194g;
            if (vVar2 != null) {
                vVar2.d();
            }
            this.f12194g = vVar;
            if (vVar != null && RecyclerView.this.getAdapter() != null) {
                this.f12194g.a();
            }
            u();
        }

        public void L(int i5) {
            this.f12192e = i5;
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
        F N(int i5, boolean z4, long j5) {
            F fCreateViewHolder;
            boolean z5;
            F f5;
            boolean z6;
            boolean zM;
            ViewGroup.LayoutParams layoutParams;
            q qVar;
            int iM;
            RecyclerView recyclerViewG0;
            if (i5 < 0 || i5 >= RecyclerView.this.f12020C0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i5 + "(" + i5 + "). Item count:" + RecyclerView.this.f12020C0.b() + RecyclerView.this.Z());
            }
            if (RecyclerView.this.f12020C0.e()) {
                fCreateViewHolder = h(i5);
                if (fCreateViewHolder != null) {
                    z5 = true;
                }
                if (fCreateViewHolder == null && (fCreateViewHolder = m(i5, z4)) != null) {
                    if (Q(fCreateViewHolder)) {
                        z5 = true;
                    } else {
                        if (!z4) {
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
                    iM = RecyclerView.this.f12053e.m(i5);
                    if (iM >= 0 || iM >= RecyclerView.this.f12065m.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i5 + "(offset:" + iM + ").state:" + RecyclerView.this.f12020C0.b() + RecyclerView.this.Z());
                    }
                    int itemViewType = RecyclerView.this.f12065m.getItemViewType(iM);
                    if (RecyclerView.this.f12065m.hasStableIds() && (fCreateViewHolder = l(RecyclerView.this.f12065m.getItemId(iM), itemViewType, z4)) != null) {
                        fCreateViewHolder.mPosition = iM;
                        z5 = true;
                    }
                    if (fCreateViewHolder == null) {
                        F fH = i().h(itemViewType);
                        if (fH != null) {
                            fH.resetInternal();
                            if (RecyclerView.f12006Y0) {
                                r(fH);
                            }
                        }
                        fCreateViewHolder = fH;
                    }
                    if (fCreateViewHolder == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j5 != Long.MAX_VALUE && !this.f12194g.n(itemViewType, nanoTime, j5)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        fCreateViewHolder = recyclerView.f12065m.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.f12009b1 && (recyclerViewG0 = RecyclerView.g0(fCreateViewHolder.itemView)) != null) {
                            fCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewG0);
                        }
                        this.f12194g.g(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                f5 = fCreateViewHolder;
                z6 = z5;
                if (z6 && !RecyclerView.this.f12020C0.e() && f5.hasAnyOfTheFlags(8192)) {
                    f5.setFlags(0, 8192);
                    if (RecyclerView.this.f12020C0.f12118k) {
                        int iE = m.e(f5) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.j1(f5, recyclerView2.f12062k0.u(recyclerView2.f12020C0, f5, iE, f5.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.f12020C0.e() || !f5.isBound()) {
                    if (f5.isBound() || f5.needsUpdate() || f5.isInvalid()) {
                        zM = M(f5, RecyclerView.this.f12053e.m(i5), i5, j5);
                    }
                    layoutParams = f5.itemView.getLayoutParams();
                    if (layoutParams == null) {
                        qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                        f5.itemView.setLayoutParams(qVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        qVar = (q) layoutParams;
                    } else {
                        qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                        f5.itemView.setLayoutParams(qVar);
                    }
                    qVar.f12177a = f5;
                    qVar.f12180d = !z6 && zM;
                    return f5;
                }
                f5.mPreLayoutPosition = i5;
                zM = false;
                layoutParams = f5.itemView.getLayoutParams();
                if (layoutParams == null) {
                    qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                    f5.itemView.setLayoutParams(qVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                    f5.itemView.setLayoutParams(qVar);
                } else {
                    qVar = (q) layoutParams;
                }
                qVar.f12177a = f5;
                qVar.f12180d = !z6 && zM;
                return f5;
            }
            fCreateViewHolder = null;
            z5 = false;
            if (fCreateViewHolder == null) {
                if (Q(fCreateViewHolder)) {
                    if (!z4) {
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
                    z5 = true;
                }
            }
            if (fCreateViewHolder == null) {
                iM = RecyclerView.this.f12053e.m(i5);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i5 + "(offset:" + iM + ").state:" + RecyclerView.this.f12020C0.b() + RecyclerView.this.Z());
            }
            f5 = fCreateViewHolder;
            z6 = z5;
            if (z6) {
                f5.setFlags(0, 8192);
                if (RecyclerView.this.f12020C0.f12118k) {
                    int iE2 = m.e(f5) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.j1(f5, recyclerView3.f12062k0.u(recyclerView3.f12020C0, f5, iE2, f5.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.f12020C0.e()) {
                if (f5.isBound()) {
                }
                zM = M(f5, RecyclerView.this.f12053e.m(i5), i5, j5);
            } else {
                if (f5.isBound()) {
                }
                zM = M(f5, RecyclerView.this.f12053e.m(i5), i5, j5);
            }
            layoutParams = f5.itemView.getLayoutParams();
            if (layoutParams == null) {
                qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                f5.itemView.setLayoutParams(qVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                f5.itemView.setLayoutParams(qVar);
            } else {
                qVar = (q) layoutParams;
            }
            qVar.f12177a = f5;
            qVar.f12180d = !z6 && zM;
            return f5;
        }

        void O(F f5) {
            if (f5.mInChangeScrap) {
                this.f12189b.remove(f5);
            } else {
                this.f12188a.remove(f5);
            }
            f5.mScrapContainer = null;
            f5.mInChangeScrap = false;
            f5.clearReturnedFromScrapFlag();
        }

        void P() {
            p pVar = RecyclerView.this.f12067n;
            this.f12193f = this.f12192e + (pVar != null ? pVar.f12165m : 0);
            for (int size = this.f12190c.size() - 1; size >= 0 && this.f12190c.size() > this.f12193f; size--) {
                F(size);
            }
        }

        boolean Q(F f5) {
            if (f5.isRemoved()) {
                return RecyclerView.this.f12020C0.e();
            }
            int i5 = f5.mPosition;
            if (i5 >= 0 && i5 < RecyclerView.this.f12065m.getItemCount()) {
                if (RecyclerView.this.f12020C0.e() || RecyclerView.this.f12065m.getItemViewType(f5.mPosition) == f5.getItemViewType()) {
                    return !RecyclerView.this.f12065m.hasStableIds() || f5.getItemId() == RecyclerView.this.f12065m.getItemId(f5.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + f5 + RecyclerView.this.Z());
        }

        void R(int i5, int i6) {
            int i7;
            int i8 = i6 + i5;
            for (int size = this.f12190c.size() - 1; size >= 0; size--) {
                F f5 = this.f12190c.get(size);
                if (f5 != null && (i7 = f5.mPosition) >= i5 && i7 < i8) {
                    f5.addFlags(2);
                    F(size);
                }
            }
        }

        void a(F f5, boolean z4) {
            RecyclerView.y(f5);
            View view = f5.itemView;
            androidx.recyclerview.widget.v vVar = RecyclerView.this.f12034J0;
            if (vVar != null) {
                C1292a c1292aN = vVar.n();
                Q.k0(view, c1292aN instanceof androidx.recyclerview.widget.v.a ? ((androidx.recyclerview.widget.v.a) c1292aN).n(view) : null);
            }
            if (z4) {
                g(f5);
            }
            f5.mBindingAdapter = null;
            f5.mOwnerRecyclerView = null;
            i().k(f5);
        }

        public void c() {
            this.f12188a.clear();
            E();
        }

        void d() {
            int size = this.f12190c.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f12190c.get(i5).clearOldPosition();
            }
            int size2 = this.f12188a.size();
            for (int i6 = 0; i6 < size2; i6++) {
                this.f12188a.get(i6).clearOldPosition();
            }
            ArrayList<F> arrayList = this.f12189b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    this.f12189b.get(i7).clearOldPosition();
                }
            }
        }

        void e() {
            this.f12188a.clear();
            ArrayList<F> arrayList = this.f12189b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i5) {
            if (i5 >= 0 && i5 < RecyclerView.this.f12020C0.b()) {
                return !RecyclerView.this.f12020C0.e() ? i5 : RecyclerView.this.f12053e.m(i5);
            }
            throw new IndexOutOfBoundsException("invalid position " + i5 + ". State item count is " + RecyclerView.this.f12020C0.b() + RecyclerView.this.Z());
        }

        void g(F f5) {
            x xVar = RecyclerView.this.f12069o;
            if (xVar != null) {
                xVar.a(f5);
            }
            int size = RecyclerView.this.f12071p.size();
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.this.f12071p.get(i5).a(f5);
            }
            h hVar = RecyclerView.this.f12065m;
            if (hVar != null) {
                hVar.onViewRecycled(f5);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f12020C0 != null) {
                recyclerView.f12055g.q(f5);
            }
        }

        F h(int i5) {
            int size;
            int iM;
            ArrayList<F> arrayList = this.f12189b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i6 = 0; i6 < size; i6++) {
                    F f5 = this.f12189b.get(i6);
                    if (!f5.wasReturnedFromScrap() && f5.getLayoutPosition() == i5) {
                        f5.addFlags(32);
                        return f5;
                    }
                }
                if (RecyclerView.this.f12065m.hasStableIds() && (iM = RecyclerView.this.f12053e.m(i5)) > 0 && iM < RecyclerView.this.f12065m.getItemCount()) {
                    long itemId = RecyclerView.this.f12065m.getItemId(iM);
                    for (int i7 = 0; i7 < size; i7++) {
                        F f6 = this.f12189b.get(i7);
                        if (!f6.wasReturnedFromScrap() && f6.getItemId() == itemId) {
                            f6.addFlags(32);
                            return f6;
                        }
                    }
                }
            }
            return null;
        }

        v i() {
            if (this.f12194g == null) {
                this.f12194g = new v();
                u();
            }
            return this.f12194g;
        }

        int j() {
            return this.f12188a.size();
        }

        public List<F> k() {
            return this.f12191d;
        }

        F l(long j5, int i5, boolean z4) {
            for (int size = this.f12188a.size() - 1; size >= 0; size--) {
                F f5 = this.f12188a.get(size);
                if (f5.getItemId() == j5 && !f5.wasReturnedFromScrap()) {
                    if (i5 == f5.getItemViewType()) {
                        f5.addFlags(32);
                        if (f5.isRemoved() && !RecyclerView.this.f12020C0.e()) {
                            f5.setFlags(2, 14);
                        }
                        return f5;
                    }
                    if (!z4) {
                        this.f12188a.remove(size);
                        RecyclerView.this.removeDetachedView(f5.itemView, false);
                        D(f5.itemView);
                    }
                }
            }
            int size2 = this.f12190c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                F f6 = this.f12190c.get(size2);
                if (f6.getItemId() == j5 && !f6.isAttachedToTransitionOverlay()) {
                    if (i5 == f6.getItemViewType()) {
                        if (!z4) {
                            this.f12190c.remove(size2);
                        }
                        return f6;
                    }
                    if (!z4) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        F m(int i5, boolean z4) {
            View viewE;
            int size = this.f12188a.size();
            for (int i6 = 0; i6 < size; i6++) {
                F f5 = this.f12188a.get(i6);
                if (!f5.wasReturnedFromScrap() && f5.getLayoutPosition() == i5 && !f5.isInvalid() && (RecyclerView.this.f12020C0.f12115h || !f5.isRemoved())) {
                    f5.addFlags(32);
                    return f5;
                }
            }
            if (z4 || (viewE = RecyclerView.this.f12054f.e(i5)) == null) {
                int size2 = this.f12190c.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    F f6 = this.f12190c.get(i7);
                    if (!f6.isInvalid() && f6.getLayoutPosition() == i5 && !f6.isAttachedToTransitionOverlay()) {
                        if (!z4) {
                            this.f12190c.remove(i7);
                        }
                        return f6;
                    }
                }
                return null;
            }
            F fS0 = RecyclerView.s0(viewE);
            RecyclerView.this.f12054f.s(viewE);
            int iM = RecyclerView.this.f12054f.m(viewE);
            if (iM != -1) {
                RecyclerView.this.f12054f.d(iM);
                I(viewE);
                fS0.addFlags(8224);
                return fS0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + fS0 + RecyclerView.this.Z());
        }

        View n(int i5) {
            return this.f12188a.get(i5).itemView;
        }

        public View o(int i5) {
            return p(i5, false);
        }

        View p(int i5, boolean z4) {
            return N(i5, z4, Long.MAX_VALUE).itemView;
        }

        void s() {
            int size = this.f12190c.size();
            for (int i5 = 0; i5 < size; i5++) {
                q qVar = (q) this.f12190c.get(i5).itemView.getLayoutParams();
                if (qVar != null) {
                    qVar.f12179c = true;
                }
            }
        }

        void t() {
            int size = this.f12190c.size();
            for (int i5 = 0; i5 < size; i5++) {
                F f5 = this.f12190c.get(i5);
                if (f5 != null) {
                    f5.addFlags(6);
                    f5.addChangePayload(null);
                }
            }
            h hVar = RecyclerView.this.f12065m;
            if (hVar == null || !hVar.hasStableIds()) {
                E();
            }
        }

        void v(int i5, int i6) {
            int size = this.f12190c.size();
            for (int i7 = 0; i7 < size; i7++) {
                F f5 = this.f12190c.get(i7);
                if (f5 != null && f5.mPosition >= i5) {
                    f5.offsetPosition(i6, false);
                }
            }
        }

        void w(int i5, int i6) {
            int i7;
            int i8;
            int i9;
            int i10;
            if (i5 < i6) {
                i7 = -1;
                i9 = i5;
                i8 = i6;
            } else {
                i7 = 1;
                i8 = i5;
                i9 = i6;
            }
            int size = this.f12190c.size();
            for (int i11 = 0; i11 < size; i11++) {
                F f5 = this.f12190c.get(i11);
                if (f5 != null && (i10 = f5.mPosition) >= i9 && i10 <= i8) {
                    if (i10 == i5) {
                        f5.offsetPosition(i6 - i5, false);
                    } else {
                        f5.offsetPosition(i7, false);
                    }
                }
            }
        }

        void x(int i5, int i6, boolean z4) {
            int i7 = i5 + i6;
            for (int size = this.f12190c.size() - 1; size >= 0; size--) {
                F f5 = this.f12190c.get(size);
                if (f5 != null) {
                    int i8 = f5.mPosition;
                    if (i8 >= i7) {
                        f5.offsetPosition(-i6, z4);
                    } else if (i8 >= i5) {
                        f5.addFlags(8);
                        F(size);
                    }
                }
            }
        }

        void y(h<?> hVar, h<?> hVar2, boolean z4) {
            c();
            C(hVar, true);
            i().j(hVar, hVar2, z4);
            u();
        }

        void z() {
            u();
        }

        void K(D d5) {
        }
    }

    public void W0(View view) {
    }

    public void X0(View view) {
    }

    public void c1(int i5) {
    }

    public static abstract class u {
        public void a(RecyclerView recyclerView, int i5) {
        }

        public void b(RecyclerView recyclerView, int i5, int i6) {
        }
    }

    public void d1(int i5, int i6) {
    }
}
