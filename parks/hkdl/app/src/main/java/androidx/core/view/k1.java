package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k1 f7539b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f7540a;

    private static class c extends b {
        c() {
        }

        @Override // androidx.core.view.k1.h
        void d(int i6, i4.e eVar) {
            this.f7542f.setInsets(s.a(i6), eVar.f());
        }

        c(k1 k1Var) {
            super(k1Var);
        }
    }

    private static class d extends c {
        d() {
        }

        d(k1 k1Var) {
            super(k1Var);
        }
    }

    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.k1.c, androidx.core.view.k1.h
        void d(int i6, i4.e eVar) {
            this.f7542f.setInsets(t.a(i6), eVar.f());
        }

        e(k1 k1Var) {
            super(k1Var);
        }
    }

    private static class g extends f {
        g() {
        }

        g(k1 k1Var) {
            super(k1Var);
        }
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k1 f7545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i4.e[] f7546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.core.view.l f7547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Rect[][] f7548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Rect[][] f7549e;

        h() {
            this(new k1((k1) null));
        }

        protected final void a() {
            i4.e[] eVarArr = this.f7546b;
            if (eVarArr != null) {
                i4.e eVarG = eVarArr[r.e(1)];
                i4.e eVarG2 = this.f7546b[r.e(2)];
                if (eVarG2 == null) {
                    eVarG2 = this.f7545a.g(2);
                }
                if (eVarG == null) {
                    eVarG = this.f7545a.g(1);
                }
                h(i4.e.a(eVarG, eVarG2));
                i4.e eVar = this.f7546b[r.e(16)];
                if (eVar != null) {
                    g(eVar);
                }
                i4.e eVar2 = this.f7546b[r.e(32)];
                if (eVar2 != null) {
                    e(eVar2);
                }
                i4.e eVar3 = this.f7546b[r.e(64)];
                if (eVar3 != null) {
                    i(eVar3);
                }
            }
        }

        k1 b() {
            throw null;
        }

        void c(k1 k1Var) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                List<Rect> listD = k1Var.d(i6);
                int iE = r.e(i6);
                this.f7548d[iE] = (Rect[]) listD.toArray(new Rect[listD.size()]);
                if (i6 != 8) {
                    List<Rect> listE = k1Var.e(i6);
                    this.f7549e[iE] = (Rect[]) listE.toArray(new Rect[listE.size()]);
                }
            }
        }

        void d(int i6, i4.e eVar) {
            if (this.f7546b == null) {
                this.f7546b = new i4.e[10];
            }
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    this.f7546b[r.e(i7)] = eVar;
                }
            }
        }

        void e(i4.e eVar) {
            throw null;
        }

        void f(i4.e eVar) {
            throw null;
        }

        void g(i4.e eVar) {
            throw null;
        }

        void h(i4.e eVar) {
            throw null;
        }

        void i(i4.e eVar) {
            throw null;
        }

        h(k1 k1Var) {
            this.f7548d = new Rect[10][];
            this.f7549e = new Rect[10][];
            this.f7545a = k1Var;
            c(k1Var);
        }
    }

    private static class k extends j {
        k(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        @Override // androidx.core.view.k1.q
        k1 a() {
            return k1.E(this.f7555c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Objects.equals(this.f7555c, kVar.f7555c) && Objects.equals(this.f7559g, kVar.f7559g) && i.L(this.f7560h, kVar.f7560h);
        }

        @Override // androidx.core.view.k1.q
        androidx.core.view.k h() {
            return androidx.core.view.k.g(this.f7555c.getDisplayCutout());
        }

        @Override // androidx.core.view.k1.q
        public int hashCode() {
            return this.f7555c.hashCode();
        }

        k(k1 k1Var, k kVar) {
            super(k1Var, kVar);
        }
    }

    private static class m extends l {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final k1 f7570w = k1.E(WindowInsets.CONSUMED);

        m(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        final void d(View view) {
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        public i4.e i(int i6) {
            return i4.e.e(this.f7555c.getInsets(s.a(i6)));
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        public i4.e j(int i6) {
            return i4.e.e(this.f7555c.getInsetsIgnoringVisibility(s.a(i6)));
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        public boolean u(int i6) {
            return this.f7555c.isVisible(s.a(i6));
        }

        m(k1 k1Var, m mVar) {
            super(k1Var, mVar);
        }
    }

    private static class n extends m {
        n(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        n(k1 k1Var, n nVar) {
            super(k1Var, nVar);
        }
    }

    private static class o extends n {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final k1 f7571x = k1.E(WindowInsets.CONSUMED);

        o(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        @Override // androidx.core.view.k1.m, androidx.core.view.k1.i, androidx.core.view.k1.q
        public i4.e i(int i6) {
            return i4.e.e(this.f7555c.getInsets(t.a(i6)));
        }

        @Override // androidx.core.view.k1.m, androidx.core.view.k1.i, androidx.core.view.k1.q
        public i4.e j(int i6) {
            return i4.e.e(this.f7555c.getInsetsIgnoringVisibility(t.a(i6)));
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        void p(View view) {
        }

        @Override // androidx.core.view.k1.m, androidx.core.view.k1.i, androidx.core.view.k1.q
        public boolean u(int i6) {
            return this.f7555c.isVisible(t.a(i6));
        }

        o(k1 k1Var, o oVar) {
            super(k1Var, oVar);
        }
    }

    private static class p extends o {
        p(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        List<Rect> f(int i6) {
            return this.f7555c.getBoundingRects(t.a(i6));
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        List<Rect> g(int i6) {
            return this.f7555c.getBoundingRectsIgnoringVisibility(t.a(i6));
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        void q() {
        }

        p(k1 k1Var, p pVar) {
            super(k1Var, pVar);
        }
    }

    private static class q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final k1 f7572b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k1 f7573a;

        q(k1 k1Var) {
            this.f7573a = k1Var;
        }

        void A(Rect[][] rectArr) {
        }

        void B(Rect[][] rectArr) {
        }

        k1 a() {
            return this.f7573a;
        }

        k1 b() {
            return this.f7573a;
        }

        k1 c() {
            return this.f7573a;
        }

        void d(View view) {
        }

        void e(k1 k1Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return t() == qVar.t() && s() == qVar.s() && t4.d.a(n(), qVar.n()) && t4.d.a(l(), qVar.l()) && t4.d.a(h(), qVar.h());
        }

        List<Rect> f(int i6) {
            return Collections.EMPTY_LIST;
        }

        List<Rect> g(int i6) {
            return Collections.EMPTY_LIST;
        }

        androidx.core.view.k h() {
            return null;
        }

        public int hashCode() {
            return t4.d.b(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
        }

        i4.e i(int i6) {
            return i4.e.f17352e;
        }

        i4.e j(int i6) {
            if ((i6 & 8) == 0) {
                return i4.e.f17352e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        i4.e k() {
            return n();
        }

        i4.e l() {
            return i4.e.f17352e;
        }

        i4.e m() {
            return n();
        }

        i4.e n() {
            return i4.e.f17352e;
        }

        i4.e o() {
            return n();
        }

        void p(View view) {
        }

        void q() {
        }

        k1 r(int i6, int i7, int i8, int i9) {
            return f7572b;
        }

        boolean s() {
            return false;
        }

        boolean t() {
            return false;
        }

        boolean u(int i6) {
            return true;
        }

        public void v(androidx.core.view.l lVar) {
        }

        public void w(i4.e[] eVarArr) {
        }

        void x(i4.e eVar) {
        }

        void y(k1 k1Var) {
        }

        void z(int i6) {
        }
    }

    public static final class r {
        @SuppressLint({"WrongConstant"})
        static int a() {
            return -1;
        }

        public static int b() {
            return 4;
        }

        public static int c() {
            return 128;
        }

        public static int d() {
            return 8;
        }

        static int e(int i6) {
            if (i6 == 1) {
                return 0;
            }
            if (i6 == 2) {
                return 1;
            }
            if (i6 == 4) {
                return 2;
            }
            if (i6 == 8) {
                return 3;
            }
            if (i6 == 16) {
                return 4;
            }
            if (i6 == 32) {
                return 5;
            }
            if (i6 == 64) {
                return 6;
            }
            if (i6 == 128) {
                return 7;
            }
            if (i6 == 256) {
                return 8;
            }
            if (i6 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i6);
        }

        public static int f() {
            return 32;
        }

        public static int g() {
            return 2;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 519;
        }

        public static int j() {
            return 16;
        }

        public static int k() {
            return 64;
        }
    }

    private static final class s {
        static int a(int i6) {
            int iStatusBars;
            int i7 = 0;
            for (int i8 = 1; i8 <= 512; i8 <<= 1) {
                if ((i6 & i8) != 0) {
                    if (i8 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i8 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i8 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i8 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i8 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i8 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i8 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i8 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i7 |= iStatusBars;
                }
            }
            return i7;
        }
    }

    private static final class t {
        static int a(int i6) {
            int iStatusBars;
            int i7 = 0;
            for (int i8 = 1; i8 <= 512; i8 <<= 1) {
                if ((i6 & i8) != 0) {
                    if (i8 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i8 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i8 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i8 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i8 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i8 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i8 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i8 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i8 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i7 |= iStatusBars;
                }
            }
            return i7;
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f7539b = o.f7571x;
        } else if (i6 >= 30) {
            f7539b = m.f7570w;
        } else {
            f7539b = q.f7572b;
        }
    }

    private k1(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            this.f7540a = new p(this, windowInsets);
            return;
        }
        if (i6 >= 34) {
            this.f7540a = new o(this, windowInsets);
            return;
        }
        if (i6 >= 31) {
            this.f7540a = new n(this, windowInsets);
        } else if (i6 >= 30) {
            this.f7540a = new m(this, windowInsets);
        } else {
            this.f7540a = new l(this, windowInsets);
        }
    }

    public static k1 E(WindowInsets windowInsets) {
        return F(windowInsets, null);
    }

    public static k1 F(WindowInsets windowInsets, View view) {
        k1 k1Var = new k1((WindowInsets) t4.j.j(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            k1Var.z(q0.E(view));
            k1Var.o(view.getRootView());
            k1Var.A(view.getWindowSystemUiVisibility());
        }
        return k1Var;
    }

    static i4.e r(i4.e eVar, int i6, int i7, int i8, int i9) {
        int iMax = Math.max(0, eVar.f17353a - i6);
        int iMax2 = Math.max(0, eVar.f17354b - i7);
        int iMax3 = Math.max(0, eVar.f17355c - i8);
        int iMax4 = Math.max(0, eVar.f17356d - i9);
        return (iMax == i6 && iMax2 == i7 && iMax3 == i8 && iMax4 == i9) ? eVar : i4.e.c(iMax, iMax2, iMax3, iMax4);
    }

    void A(int i6) {
        this.f7540a.z(i6);
    }

    void B(Rect[][] rectArr) {
        this.f7540a.A(rectArr);
    }

    void C(Rect[][] rectArr) {
        this.f7540a.B(rectArr);
    }

    public WindowInsets D() {
        q qVar = this.f7540a;
        if (qVar instanceof i) {
            return ((i) qVar).f7555c;
        }
        return null;
    }

    @Deprecated
    public k1 a() {
        return this.f7540a.a();
    }

    @Deprecated
    public k1 b() {
        return this.f7540a.b();
    }

    @Deprecated
    public k1 c() {
        return this.f7540a.c();
    }

    public List<Rect> d(int i6) {
        return this.f7540a.f(i6);
    }

    public List<Rect> e(int i6) {
        return this.f7540a.g(i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k1) {
            return t4.d.a(this.f7540a, ((k1) obj).f7540a);
        }
        return false;
    }

    public androidx.core.view.k f() {
        return this.f7540a.h();
    }

    public i4.e g(int i6) {
        return this.f7540a.i(i6);
    }

    public i4.e h(int i6) {
        return this.f7540a.j(i6);
    }

    public int hashCode() {
        q qVar = this.f7540a;
        if (qVar == null) {
            return 0;
        }
        return qVar.hashCode();
    }

    @Deprecated
    public i4.e i() {
        return this.f7540a.l();
    }

    @Deprecated
    public int j() {
        return this.f7540a.n().f17356d;
    }

    @Deprecated
    public int k() {
        return this.f7540a.n().f17353a;
    }

    @Deprecated
    public int l() {
        return this.f7540a.n().f17355c;
    }

    @Deprecated
    public int m() {
        return this.f7540a.n().f17354b;
    }

    public boolean n() {
        i4.e eVarG = g(r.a());
        i4.e eVar = i4.e.f17352e;
        return (eVarG.equals(eVar) && h(r.a() ^ r.d()).equals(eVar) && f() == null) ? false : true;
    }

    void o(View view) {
        this.f7540a.d(view);
        this.f7540a.p(view);
        this.f7540a.q();
    }

    public k1 p(int i6, int i7, int i8, int i9) {
        return this.f7540a.r(i6, i7, i8, i9);
    }

    public k1 q(i4.e eVar) {
        return p(eVar.f17353a, eVar.f17354b, eVar.f17355c, eVar.f17356d);
    }

    public boolean s() {
        return this.f7540a.s();
    }

    public boolean t() {
        return this.f7540a.t();
    }

    public boolean u(int i6) {
        return this.f7540a.u(i6);
    }

    @Deprecated
    public k1 v(int i6, int i7, int i8, int i9) {
        return new a(this).d(i4.e.c(i6, i7, i8, i9)).a();
    }

    void w(androidx.core.view.l lVar) {
        this.f7540a.v(lVar);
    }

    void x(i4.e[] eVarArr) {
        this.f7540a.w(eVarArr);
    }

    void y(i4.e eVar) {
        this.f7540a.x(eVar);
    }

    void z(k1 k1Var) {
        this.f7540a.y(k1Var);
    }

    private static class b extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final WindowInsets.Builder f7542f;

        b() {
            this.f7542f = new WindowInsets.Builder();
        }

        @Override // androidx.core.view.k1.h
        k1 b() {
            a();
            k1 k1VarE = k1.E(this.f7542f.build());
            k1VarE.x(this.f7546b);
            k1VarE.w(this.f7547c);
            k1VarE.B(this.f7548d);
            k1VarE.C(this.f7549e);
            return k1VarE;
        }

        @Override // androidx.core.view.k1.h
        void e(i4.e eVar) {
            this.f7542f.setMandatorySystemGestureInsets(eVar.f());
        }

        @Override // androidx.core.view.k1.h
        void f(i4.e eVar) {
            this.f7542f.setStableInsets(eVar.f());
        }

        @Override // androidx.core.view.k1.h
        void g(i4.e eVar) {
            this.f7542f.setSystemGestureInsets(eVar.f());
        }

        @Override // androidx.core.view.k1.h
        void h(i4.e eVar) {
            this.f7542f.setSystemWindowInsets(eVar.f());
        }

        @Override // androidx.core.view.k1.h
        void i(i4.e eVar) {
            this.f7542f.setTappableElementInsets(eVar.f());
        }

        b(k1 k1Var) {
            WindowInsets.Builder builder;
            super(k1Var);
            WindowInsets windowInsetsD = k1Var.D();
            if (windowInsetsD != null) {
                builder = new WindowInsets.Builder(windowInsetsD);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f7542f = builder;
        }
    }

    private static class j extends i {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private i4.e f7566s;

        j(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
            this.f7566s = null;
        }

        @Override // androidx.core.view.k1.q
        k1 b() {
            return k1.E(this.f7555c.consumeStableInsets());
        }

        @Override // androidx.core.view.k1.q
        k1 c() {
            return k1.E(this.f7555c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.k1.q
        final i4.e l() {
            if (this.f7566s == null) {
                this.f7566s = i4.e.c(this.f7555c.getStableInsetLeft(), this.f7555c.getStableInsetTop(), this.f7555c.getStableInsetRight(), this.f7555c.getStableInsetBottom());
            }
            return this.f7566s;
        }

        @Override // androidx.core.view.k1.q
        boolean s() {
            return this.f7555c.isConsumed();
        }

        j(k1 k1Var, j jVar) {
            super(k1Var, jVar);
            this.f7566s = null;
            this.f7566s = jVar.f7566s;
        }
    }

    private static class f extends e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f7543g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7544h;

        f() {
            this.f7543g = false;
            this.f7544h = false;
        }

        @Override // androidx.core.view.k1.h
        void c(k1 k1Var) {
        }

        @Override // androidx.core.view.k1.e, androidx.core.view.k1.c, androidx.core.view.k1.h
        void d(int i6, i4.e eVar) {
            super.d(i6, eVar);
            this.f7543g = true;
        }

        f(k1 k1Var) {
            super(k1Var);
            this.f7543g = false;
            this.f7544h = false;
            if (k1Var.s()) {
                return;
            }
            this.f7543g = true;
            this.f7544h = true;
        }
    }

    private static class l extends k {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private i4.e f7567t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private i4.e f7568u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private i4.e f7569v;

        l(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
            this.f7567t = null;
            this.f7568u = null;
            this.f7569v = null;
        }

        @Override // androidx.core.view.k1.q
        i4.e k() {
            if (this.f7568u == null) {
                this.f7568u = i4.e.e(this.f7555c.getMandatorySystemGestureInsets());
            }
            return this.f7568u;
        }

        @Override // androidx.core.view.k1.q
        i4.e m() {
            if (this.f7567t == null) {
                this.f7567t = i4.e.e(this.f7555c.getSystemGestureInsets());
            }
            return this.f7567t;
        }

        @Override // androidx.core.view.k1.q
        i4.e o() {
            if (this.f7569v == null) {
                this.f7569v = i4.e.e(this.f7555c.getTappableElementInsets());
            }
            return this.f7569v;
        }

        @Override // androidx.core.view.k1.i, androidx.core.view.k1.q
        k1 r(int i6, int i7, int i8, int i9) {
            return k1.E(this.f7555c.inset(i6, i7, i8, i9));
        }

        l(k1 k1Var, l lVar) {
            super(k1Var, lVar);
            this.f7567t = null;
            this.f7568u = null;
            this.f7569v = null;
        }
    }

    private static class i extends q {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static boolean f7550n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static Method f7551o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static Class<?> f7552p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static Field f7553q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static Field f7554r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f7555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i4.e[] f7556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private i4.e f7557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k1 f7558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        i4.e f7559g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7560h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        androidx.core.view.l f7561i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f7562j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f7563k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Rect[][] f7564l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Rect[][] f7565m;

        i(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var);
            this.f7557e = null;
            this.f7564l = new Rect[10][];
            this.f7565m = new Rect[10][];
            this.f7555c = windowInsets;
        }

        private androidx.core.view.l C(View view) {
            Display display;
            if (view == null || (display = view.getDisplay()) == null) {
                return null;
            }
            Point point = new Point();
            display.getRealSize(point);
            if (this.f7573a.t()) {
                return androidx.core.view.l.a(point.x, point.y, true, 0, 0, 0, 0);
            }
            h0 h0VarA = androidx.core.view.j.a(display, 0);
            h0 h0VarA2 = androidx.core.view.j.a(display, 1);
            h0 h0VarA3 = androidx.core.view.j.a(display, 2);
            h0 h0VarA4 = androidx.core.view.j.a(display, 3);
            return androidx.core.view.l.a(point.x, point.y, false, h0VarA != null ? h0VarA.b() : 0, h0VarA2 != null ? h0VarA2.b() : 0, h0VarA3 != null ? h0VarA3.b() : 0, h0VarA4 != null ? h0VarA4.b() : 0);
        }

        private static List<Rect> D(Rect[][] rectArr, int i6) {
            Rect[] rectArr2;
            Rect[] rectArr3 = null;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0 && (rectArr2 = rectArr[r.e(i7)]) != null) {
                    if (rectArr3 == null) {
                        rectArr3 = rectArr2;
                    } else {
                        Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                        System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                        System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                        rectArr3 = rectArr4;
                    }
                }
            }
            return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
        }

        private Rect[] E(i4.e eVar) {
            ArrayList arrayList = new ArrayList();
            if (eVar.f17353a != 0) {
                arrayList.add(new Rect(0, 0, eVar.f17353a, this.f7562j));
            }
            if (eVar.f17354b != 0) {
                arrayList.add(new Rect(0, 0, this.f7563k, eVar.f17354b));
            }
            if (eVar.f17355c != 0) {
                int i6 = this.f7563k;
                arrayList.add(new Rect(i6 - eVar.f17355c, 0, i6, this.f7562j));
            }
            if (eVar.f17356d != 0) {
                int i7 = this.f7562j;
                arrayList.add(new Rect(0, i7 - eVar.f17356d, this.f7563k, i7));
            }
            return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
        }

        @SuppressLint({"WrongConstant"})
        private i4.e F(int i6, boolean z6) {
            i4.e eVarA = i4.e.f17352e;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    eVarA = i4.e.a(eVarA, G(i7, z6));
                }
            }
            return eVarA;
        }

        private i4.e H() {
            k1 k1Var = this.f7558f;
            return k1Var != null ? k1Var.i() : i4.e.f17352e;
        }

        private i4.e I(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f7550n) {
                K();
            }
            Method method = f7551o;
            if (method != null && f7552p != null && f7553q != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) f7553q.get(f7554r.get(objInvoke));
                    if (rect != null) {
                        return i4.e.d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e7) {
                    e7.getMessage();
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void K() {
            try {
                f7551o = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f7552p = cls;
                f7553q = cls.getDeclaredField("mVisibleInsets");
                f7554r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f7553q.setAccessible(true);
                f7554r.setAccessible(true);
            } catch (ReflectiveOperationException e7) {
                e7.getMessage();
            }
            f7550n = true;
        }

        static boolean L(int i6, int i7) {
            return (i6 & 6) == (i7 & 6);
        }

        @Override // androidx.core.view.k1.q
        void A(Rect[][] rectArr) {
            Objects.requireNonNull(rectArr);
            this.f7564l = (Rect[][]) rectArr.clone();
        }

        @Override // androidx.core.view.k1.q
        void B(Rect[][] rectArr) {
            Objects.requireNonNull(rectArr);
            this.f7565m = (Rect[][]) rectArr.clone();
        }

        protected i4.e G(int i6, boolean z6) {
            i4.e eVarI;
            int i7;
            if (i6 == 1) {
                if (z6) {
                    return i4.e.c(0, Math.max(H().f17354b, n().f17354b), 0, 0);
                }
                return (this.f7560h & 4) != 0 ? i4.e.f17352e : i4.e.c(0, n().f17354b, 0, 0);
            }
            if (i6 == 2) {
                if (z6) {
                    i4.e eVarH = H();
                    i4.e eVarL = l();
                    return i4.e.c(Math.max(eVarH.f17353a, eVarL.f17353a), 0, Math.max(eVarH.f17355c, eVarL.f17355c), Math.max(eVarH.f17356d, eVarL.f17356d));
                }
                if ((this.f7560h & 2) != 0) {
                    return i4.e.f17352e;
                }
                i4.e eVarN = n();
                k1 k1Var = this.f7558f;
                eVarI = k1Var != null ? k1Var.i() : null;
                int iMin = eVarN.f17356d;
                if (eVarI != null) {
                    iMin = Math.min(iMin, eVarI.f17356d);
                }
                return i4.e.c(eVarN.f17353a, 0, eVarN.f17355c, iMin);
            }
            if (i6 != 8) {
                if (i6 == 16) {
                    return m();
                }
                if (i6 == 32) {
                    return k();
                }
                if (i6 == 64) {
                    return o();
                }
                if (i6 != 128) {
                    return i4.e.f17352e;
                }
                k1 k1Var2 = this.f7558f;
                androidx.core.view.k kVarF = k1Var2 != null ? k1Var2.f() : h();
                return kVarF != null ? i4.e.c(kVarF.c(), kVarF.e(), kVarF.d(), kVarF.b()) : i4.e.f17352e;
            }
            i4.e[] eVarArr = this.f7556d;
            eVarI = eVarArr != null ? eVarArr[r.e(8)] : null;
            if (eVarI != null) {
                return eVarI;
            }
            i4.e eVarN2 = n();
            i4.e eVarH2 = H();
            int i8 = eVarN2.f17356d;
            if (i8 > eVarH2.f17356d) {
                return i4.e.c(0, 0, 0, i8);
            }
            i4.e eVar = this.f7559g;
            return (eVar == null || eVar.equals(i4.e.f17352e) || (i7 = this.f7559g.f17356d) <= eVarH2.f17356d) ? i4.e.f17352e : i4.e.c(0, 0, 0, i7);
        }

        protected boolean J(int i6) {
            if (i6 != 1 && i6 != 2) {
                if (i6 == 4) {
                    return false;
                }
                if (i6 != 8 && i6 != 128) {
                    return true;
                }
            }
            return !G(i6, false).equals(i4.e.f17352e);
        }

        @Override // androidx.core.view.k1.q
        void d(View view) {
            this.f7563k = view.getWidth();
            this.f7562j = view.getHeight();
            i4.e eVarI = I(view);
            if (eVarI == null) {
                eVarI = i4.e.f17352e;
            }
            x(eVarI);
        }

        @Override // androidx.core.view.k1.q
        void e(k1 k1Var) {
            k1Var.z(this.f7558f);
            k1Var.y(this.f7559g);
            k1Var.A(this.f7560h);
            k1Var.w(this.f7561i);
            k1Var.B(this.f7564l);
            k1Var.C(this.f7565m);
        }

        @Override // androidx.core.view.k1.q
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f7559g, iVar.f7559g) && L(this.f7560h, iVar.f7560h);
        }

        @Override // androidx.core.view.k1.q
        List<Rect> f(int i6) {
            return D(this.f7564l, i6);
        }

        @Override // androidx.core.view.k1.q
        List<Rect> g(int i6) {
            return D(this.f7565m, i6);
        }

        @Override // androidx.core.view.k1.q
        public i4.e i(int i6) {
            return F(i6, false);
        }

        @Override // androidx.core.view.k1.q
        public i4.e j(int i6) {
            return F(i6, true);
        }

        @Override // androidx.core.view.k1.q
        final i4.e n() {
            if (this.f7557e == null) {
                this.f7557e = i4.e.c(this.f7555c.getSystemWindowInsetLeft(), this.f7555c.getSystemWindowInsetTop(), this.f7555c.getSystemWindowInsetRight(), this.f7555c.getSystemWindowInsetBottom());
            }
            return this.f7557e;
        }

        @Override // androidx.core.view.k1.q
        void p(View view) {
            this.f7561i = C(view);
        }

        @Override // androidx.core.view.k1.q
        @SuppressLint({"WrongConstant"})
        void q() {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                int iE = r.e(i6);
                this.f7564l[iE] = E(i(i6));
                if (i6 != 8) {
                    this.f7565m[iE] = E(j(i6));
                }
            }
        }

        @Override // androidx.core.view.k1.q
        k1 r(int i6, int i7, int i8, int i9) {
            a aVar = new a(k1.E(this.f7555c));
            aVar.d(k1.r(n(), i6, i7, i8, i9));
            aVar.c(k1.r(l(), i6, i7, i8, i9));
            return aVar.a();
        }

        @Override // androidx.core.view.k1.q
        boolean t() {
            return this.f7555c.isRound();
        }

        @Override // androidx.core.view.k1.q
        @SuppressLint({"WrongConstant"})
        boolean u(int i6) {
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0 && !J(i7)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.k1.q
        public void v(androidx.core.view.l lVar) {
            this.f7561i = lVar;
        }

        @Override // androidx.core.view.k1.q
        public void w(i4.e[] eVarArr) {
            this.f7556d = eVarArr;
        }

        @Override // androidx.core.view.k1.q
        void x(i4.e eVar) {
            this.f7559g = eVar;
        }

        @Override // androidx.core.view.k1.q
        void y(k1 k1Var) {
            this.f7558f = k1Var;
        }

        @Override // androidx.core.view.k1.q
        void z(int i6) {
            this.f7560h = i6;
        }

        i(k1 k1Var, i iVar) {
            this(k1Var, new WindowInsets(iVar.f7555c));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f7541a;

        public a() {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 36) {
                this.f7541a = new g();
                return;
            }
            if (i6 >= 35) {
                this.f7541a = new f();
                return;
            }
            if (i6 >= 34) {
                this.f7541a = new e();
                return;
            }
            if (i6 >= 31) {
                this.f7541a = new d();
            } else if (i6 >= 30) {
                this.f7541a = new c();
            } else {
                this.f7541a = new b();
            }
        }

        public k1 a() {
            return this.f7541a.b();
        }

        public a b(int i6, i4.e eVar) {
            this.f7541a.d(i6, eVar);
            return this;
        }

        @Deprecated
        public a c(i4.e eVar) {
            this.f7541a.f(eVar);
            return this;
        }

        @Deprecated
        public a d(i4.e eVar) {
            this.f7541a.h(eVar);
            return this;
        }

        public a(k1 k1Var) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 36) {
                this.f7541a = new g(k1Var);
                return;
            }
            if (i6 >= 35) {
                this.f7541a = new f(k1Var);
                return;
            }
            if (i6 >= 34) {
                this.f7541a = new e(k1Var);
                return;
            }
            if (i6 >= 31) {
                this.f7541a = new d(k1Var);
            } else if (i6 >= 30) {
                this.f7541a = new c(k1Var);
            } else {
                this.f7541a = new b(k1Var);
            }
        }
    }

    public k1(k1 k1Var) {
        if (k1Var != null) {
            q qVar = k1Var.f7540a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 35 && (qVar instanceof p)) {
                this.f7540a = new p(this, (p) qVar);
            } else if (i6 >= 34 && (qVar instanceof o)) {
                this.f7540a = new o(this, (o) qVar);
            } else if (i6 >= 31 && (qVar instanceof n)) {
                this.f7540a = new n(this, (n) qVar);
            } else if (i6 >= 30 && (qVar instanceof m)) {
                this.f7540a = new m(this, (m) qVar);
            } else if (qVar instanceof l) {
                this.f7540a = new l(this, (l) qVar);
            } else if (qVar instanceof k) {
                this.f7540a = new k(this, (k) qVar);
            } else if (qVar instanceof j) {
                this.f7540a = new j(this, (j) qVar);
            } else if (qVar instanceof i) {
                this.f7540a = new i(this, (i) qVar);
            } else {
                this.f7540a = new q(this);
            }
            qVar.e(this);
            return;
        }
        this.f7540a = new q(this);
    }
}
