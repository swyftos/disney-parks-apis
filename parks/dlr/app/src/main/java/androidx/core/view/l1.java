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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f7437b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f7438a;

    private static class c extends b {
        c() {
        }

        @Override // androidx.core.view.l1.h
        void d(int i6, m4.e eVar) {
            this.f7440f.setInsets(s.a(i6), eVar.f());
        }

        c(l1 l1Var) {
            super(l1Var);
        }
    }

    private static class d extends c {
        d() {
        }

        d(l1 l1Var) {
            super(l1Var);
        }
    }

    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.l1.c, androidx.core.view.l1.h
        void d(int i6, m4.e eVar) {
            this.f7440f.setInsets(t.a(i6), eVar.f());
        }

        e(l1 l1Var) {
            super(l1Var);
        }
    }

    private static class g extends f {
        g() {
        }

        g(l1 l1Var) {
            super(l1Var);
        }
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l1 f7443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        m4.e[] f7444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.core.view.l f7445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Rect[][] f7446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Rect[][] f7447e;

        h() {
            this(new l1((l1) null));
        }

        protected final void a() {
            m4.e[] eVarArr = this.f7444b;
            if (eVarArr != null) {
                m4.e eVarG = eVarArr[r.e(1)];
                m4.e eVarG2 = this.f7444b[r.e(2)];
                if (eVarG2 == null) {
                    eVarG2 = this.f7443a.g(2);
                }
                if (eVarG == null) {
                    eVarG = this.f7443a.g(1);
                }
                h(m4.e.a(eVarG, eVarG2));
                m4.e eVar = this.f7444b[r.e(16)];
                if (eVar != null) {
                    g(eVar);
                }
                m4.e eVar2 = this.f7444b[r.e(32)];
                if (eVar2 != null) {
                    e(eVar2);
                }
                m4.e eVar3 = this.f7444b[r.e(64)];
                if (eVar3 != null) {
                    i(eVar3);
                }
            }
        }

        l1 b() {
            throw null;
        }

        void c(l1 l1Var) {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                List<Rect> listD = l1Var.d(i6);
                int iE = r.e(i6);
                this.f7446d[iE] = (Rect[]) listD.toArray(new Rect[listD.size()]);
                if (i6 != 8) {
                    List<Rect> listE = l1Var.e(i6);
                    this.f7447e[iE] = (Rect[]) listE.toArray(new Rect[listE.size()]);
                }
            }
        }

        void d(int i6, m4.e eVar) {
            if (this.f7444b == null) {
                this.f7444b = new m4.e[10];
            }
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    this.f7444b[r.e(i7)] = eVar;
                }
            }
        }

        void e(m4.e eVar) {
            throw null;
        }

        void f(m4.e eVar) {
            throw null;
        }

        void g(m4.e eVar) {
            throw null;
        }

        void h(m4.e eVar) {
            throw null;
        }

        void i(m4.e eVar) {
            throw null;
        }

        h(l1 l1Var) {
            this.f7446d = new Rect[10][];
            this.f7447e = new Rect[10][];
            this.f7443a = l1Var;
            c(l1Var);
        }
    }

    private static class k extends j {
        k(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
        }

        @Override // androidx.core.view.l1.q
        l1 a() {
            return l1.F(this.f7453c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Objects.equals(this.f7453c, kVar.f7453c) && Objects.equals(this.f7457g, kVar.f7457g) && i.L(this.f7458h, kVar.f7458h);
        }

        @Override // androidx.core.view.l1.q
        androidx.core.view.k h() {
            return androidx.core.view.k.g(this.f7453c.getDisplayCutout());
        }

        @Override // androidx.core.view.l1.q
        public int hashCode() {
            return this.f7453c.hashCode();
        }

        k(l1 l1Var, k kVar) {
            super(l1Var, kVar);
        }
    }

    private static class m extends l {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final l1 f7468w = l1.F(WindowInsets.CONSUMED);

        m(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        final void d(View view) {
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        public m4.e i(int i6) {
            return m4.e.e(this.f7453c.getInsets(s.a(i6)));
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        public m4.e j(int i6) {
            return m4.e.e(this.f7453c.getInsetsIgnoringVisibility(s.a(i6)));
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        public boolean u(int i6) {
            return this.f7453c.isVisible(s.a(i6));
        }

        m(l1 l1Var, m mVar) {
            super(l1Var, mVar);
        }
    }

    private static class n extends m {
        n(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
        }

        n(l1 l1Var, n nVar) {
            super(l1Var, nVar);
        }
    }

    private static class o extends n {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final l1 f7469x = l1.F(WindowInsets.CONSUMED);

        o(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
        }

        @Override // androidx.core.view.l1.m, androidx.core.view.l1.i, androidx.core.view.l1.q
        public m4.e i(int i6) {
            return m4.e.e(this.f7453c.getInsets(t.a(i6)));
        }

        @Override // androidx.core.view.l1.m, androidx.core.view.l1.i, androidx.core.view.l1.q
        public m4.e j(int i6) {
            return m4.e.e(this.f7453c.getInsetsIgnoringVisibility(t.a(i6)));
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        void p(View view) {
        }

        @Override // androidx.core.view.l1.m, androidx.core.view.l1.i, androidx.core.view.l1.q
        public boolean u(int i6) {
            return this.f7453c.isVisible(t.a(i6));
        }

        o(l1 l1Var, o oVar) {
            super(l1Var, oVar);
        }
    }

    private static class p extends o {
        p(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        List<Rect> f(int i6) {
            return this.f7453c.getBoundingRects(t.a(i6));
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        List<Rect> g(int i6) {
            return this.f7453c.getBoundingRectsIgnoringVisibility(t.a(i6));
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        void q() {
        }

        p(l1 l1Var, p pVar) {
            super(l1Var, pVar);
        }
    }

    private static class q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final l1 f7470b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l1 f7471a;

        q(l1 l1Var) {
            this.f7471a = l1Var;
        }

        void A(Rect[][] rectArr) {
        }

        void B(Rect[][] rectArr) {
        }

        l1 a() {
            return this.f7471a;
        }

        l1 b() {
            return this.f7471a;
        }

        l1 c() {
            return this.f7471a;
        }

        void d(View view) {
        }

        void e(l1 l1Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return t() == qVar.t() && s() == qVar.s() && x4.d.a(n(), qVar.n()) && x4.d.a(l(), qVar.l()) && x4.d.a(h(), qVar.h());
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
            return x4.d.b(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
        }

        m4.e i(int i6) {
            return m4.e.f19366e;
        }

        m4.e j(int i6) {
            if ((i6 & 8) == 0) {
                return m4.e.f19366e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        m4.e k() {
            return n();
        }

        m4.e l() {
            return m4.e.f19366e;
        }

        m4.e m() {
            return n();
        }

        m4.e n() {
            return m4.e.f19366e;
        }

        m4.e o() {
            return n();
        }

        void p(View view) {
        }

        void q() {
        }

        l1 r(int i6, int i7, int i8, int i9) {
            return f7470b;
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

        public void w(m4.e[] eVarArr) {
        }

        void x(m4.e eVar) {
        }

        void y(l1 l1Var) {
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
            f7437b = o.f7469x;
        } else if (i6 >= 30) {
            f7437b = m.f7468w;
        } else {
            f7437b = q.f7470b;
        }
    }

    private l1(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            this.f7438a = new p(this, windowInsets);
            return;
        }
        if (i6 >= 34) {
            this.f7438a = new o(this, windowInsets);
            return;
        }
        if (i6 >= 31) {
            this.f7438a = new n(this, windowInsets);
        } else if (i6 >= 30) {
            this.f7438a = new m(this, windowInsets);
        } else {
            this.f7438a = new l(this, windowInsets);
        }
    }

    public static l1 F(WindowInsets windowInsets) {
        return G(windowInsets, null);
    }

    public static l1 G(WindowInsets windowInsets, View view) {
        l1 l1Var = new l1((WindowInsets) x4.j.j(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            l1Var.A(r0.G(view));
            l1Var.p(view.getRootView());
            l1Var.B(view.getWindowSystemUiVisibility());
        }
        return l1Var;
    }

    static m4.e s(m4.e eVar, int i6, int i7, int i8, int i9) {
        int iMax = Math.max(0, eVar.f19367a - i6);
        int iMax2 = Math.max(0, eVar.f19368b - i7);
        int iMax3 = Math.max(0, eVar.f19369c - i8);
        int iMax4 = Math.max(0, eVar.f19370d - i9);
        return (iMax == i6 && iMax2 == i7 && iMax3 == i8 && iMax4 == i9) ? eVar : m4.e.c(iMax, iMax2, iMax3, iMax4);
    }

    void A(l1 l1Var) {
        this.f7438a.y(l1Var);
    }

    void B(int i6) {
        this.f7438a.z(i6);
    }

    void C(Rect[][] rectArr) {
        this.f7438a.A(rectArr);
    }

    void D(Rect[][] rectArr) {
        this.f7438a.B(rectArr);
    }

    public WindowInsets E() {
        q qVar = this.f7438a;
        if (qVar instanceof i) {
            return ((i) qVar).f7453c;
        }
        return null;
    }

    @Deprecated
    public l1 a() {
        return this.f7438a.a();
    }

    @Deprecated
    public l1 b() {
        return this.f7438a.b();
    }

    @Deprecated
    public l1 c() {
        return this.f7438a.c();
    }

    public List<Rect> d(int i6) {
        return this.f7438a.f(i6);
    }

    public List<Rect> e(int i6) {
        return this.f7438a.g(i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l1) {
            return x4.d.a(this.f7438a, ((l1) obj).f7438a);
        }
        return false;
    }

    public androidx.core.view.k f() {
        return this.f7438a.h();
    }

    public m4.e g(int i6) {
        return this.f7438a.i(i6);
    }

    public m4.e h(int i6) {
        return this.f7438a.j(i6);
    }

    public int hashCode() {
        q qVar = this.f7438a;
        if (qVar == null) {
            return 0;
        }
        return qVar.hashCode();
    }

    @Deprecated
    public m4.e i() {
        return this.f7438a.l();
    }

    @Deprecated
    public m4.e j() {
        return this.f7438a.m();
    }

    @Deprecated
    public int k() {
        return this.f7438a.n().f19370d;
    }

    @Deprecated
    public int l() {
        return this.f7438a.n().f19367a;
    }

    @Deprecated
    public int m() {
        return this.f7438a.n().f19369c;
    }

    @Deprecated
    public int n() {
        return this.f7438a.n().f19368b;
    }

    public boolean o() {
        m4.e eVarG = g(r.a());
        m4.e eVar = m4.e.f19366e;
        return (eVarG.equals(eVar) && h(r.a() ^ r.d()).equals(eVar) && f() == null) ? false : true;
    }

    void p(View view) {
        this.f7438a.d(view);
        this.f7438a.p(view);
        this.f7438a.q();
    }

    public l1 q(int i6, int i7, int i8, int i9) {
        return this.f7438a.r(i6, i7, i8, i9);
    }

    public l1 r(m4.e eVar) {
        return q(eVar.f19367a, eVar.f19368b, eVar.f19369c, eVar.f19370d);
    }

    public boolean t() {
        return this.f7438a.s();
    }

    public boolean u() {
        return this.f7438a.t();
    }

    public boolean v(int i6) {
        return this.f7438a.u(i6);
    }

    @Deprecated
    public l1 w(int i6, int i7, int i8, int i9) {
        return new a(this).d(m4.e.c(i6, i7, i8, i9)).a();
    }

    void x(androidx.core.view.l lVar) {
        this.f7438a.v(lVar);
    }

    void y(m4.e[] eVarArr) {
        this.f7438a.w(eVarArr);
    }

    void z(m4.e eVar) {
        this.f7438a.x(eVar);
    }

    private static class b extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final WindowInsets.Builder f7440f;

        b() {
            this.f7440f = new WindowInsets.Builder();
        }

        @Override // androidx.core.view.l1.h
        l1 b() {
            a();
            l1 l1VarF = l1.F(this.f7440f.build());
            l1VarF.y(this.f7444b);
            l1VarF.x(this.f7445c);
            l1VarF.C(this.f7446d);
            l1VarF.D(this.f7447e);
            return l1VarF;
        }

        @Override // androidx.core.view.l1.h
        void e(m4.e eVar) {
            this.f7440f.setMandatorySystemGestureInsets(eVar.f());
        }

        @Override // androidx.core.view.l1.h
        void f(m4.e eVar) {
            this.f7440f.setStableInsets(eVar.f());
        }

        @Override // androidx.core.view.l1.h
        void g(m4.e eVar) {
            this.f7440f.setSystemGestureInsets(eVar.f());
        }

        @Override // androidx.core.view.l1.h
        void h(m4.e eVar) {
            this.f7440f.setSystemWindowInsets(eVar.f());
        }

        @Override // androidx.core.view.l1.h
        void i(m4.e eVar) {
            this.f7440f.setTappableElementInsets(eVar.f());
        }

        b(l1 l1Var) {
            WindowInsets.Builder builder;
            super(l1Var);
            WindowInsets windowInsetsE = l1Var.E();
            if (windowInsetsE != null) {
                builder = new WindowInsets.Builder(windowInsetsE);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f7440f = builder;
        }
    }

    private static class j extends i {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private m4.e f7464s;

        j(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
            this.f7464s = null;
        }

        @Override // androidx.core.view.l1.q
        l1 b() {
            return l1.F(this.f7453c.consumeStableInsets());
        }

        @Override // androidx.core.view.l1.q
        l1 c() {
            return l1.F(this.f7453c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.l1.q
        final m4.e l() {
            if (this.f7464s == null) {
                this.f7464s = m4.e.c(this.f7453c.getStableInsetLeft(), this.f7453c.getStableInsetTop(), this.f7453c.getStableInsetRight(), this.f7453c.getStableInsetBottom());
            }
            return this.f7464s;
        }

        @Override // androidx.core.view.l1.q
        boolean s() {
            return this.f7453c.isConsumed();
        }

        j(l1 l1Var, j jVar) {
            super(l1Var, jVar);
            this.f7464s = null;
            this.f7464s = jVar.f7464s;
        }
    }

    private static class f extends e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f7441g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7442h;

        f() {
            this.f7441g = false;
            this.f7442h = false;
        }

        @Override // androidx.core.view.l1.h
        void c(l1 l1Var) {
        }

        @Override // androidx.core.view.l1.e, androidx.core.view.l1.c, androidx.core.view.l1.h
        void d(int i6, m4.e eVar) {
            super.d(i6, eVar);
            this.f7441g = true;
        }

        f(l1 l1Var) {
            super(l1Var);
            this.f7441g = false;
            this.f7442h = false;
            if (l1Var.t()) {
                return;
            }
            this.f7441g = true;
            this.f7442h = true;
        }
    }

    private static class l extends k {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private m4.e f7465t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private m4.e f7466u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private m4.e f7467v;

        l(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var, windowInsets);
            this.f7465t = null;
            this.f7466u = null;
            this.f7467v = null;
        }

        @Override // androidx.core.view.l1.q
        m4.e k() {
            if (this.f7466u == null) {
                this.f7466u = m4.e.e(this.f7453c.getMandatorySystemGestureInsets());
            }
            return this.f7466u;
        }

        @Override // androidx.core.view.l1.q
        m4.e m() {
            if (this.f7465t == null) {
                this.f7465t = m4.e.e(this.f7453c.getSystemGestureInsets());
            }
            return this.f7465t;
        }

        @Override // androidx.core.view.l1.q
        m4.e o() {
            if (this.f7467v == null) {
                this.f7467v = m4.e.e(this.f7453c.getTappableElementInsets());
            }
            return this.f7467v;
        }

        @Override // androidx.core.view.l1.i, androidx.core.view.l1.q
        l1 r(int i6, int i7, int i8, int i9) {
            return l1.F(this.f7453c.inset(i6, i7, i8, i9));
        }

        l(l1 l1Var, l lVar) {
            super(l1Var, lVar);
            this.f7465t = null;
            this.f7466u = null;
            this.f7467v = null;
        }
    }

    private static class i extends q {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static boolean f7448n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static Method f7449o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static Class<?> f7450p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static Field f7451q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static Field f7452r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f7453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private m4.e[] f7454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private m4.e f7455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private l1 f7456f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        m4.e f7457g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7458h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        androidx.core.view.l f7459i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f7460j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f7461k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Rect[][] f7462l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Rect[][] f7463m;

        i(l1 l1Var, WindowInsets windowInsets) {
            super(l1Var);
            this.f7455e = null;
            this.f7462l = new Rect[10][];
            this.f7463m = new Rect[10][];
            this.f7453c = windowInsets;
        }

        private androidx.core.view.l C(View view) {
            Display display;
            if (view == null || (display = view.getDisplay()) == null) {
                return null;
            }
            Point point = new Point();
            display.getRealSize(point);
            if (this.f7471a.u()) {
                return androidx.core.view.l.a(point.x, point.y, true, 0, 0, 0, 0);
            }
            i0 i0VarA = androidx.core.view.j.a(display, 0);
            i0 i0VarA2 = androidx.core.view.j.a(display, 1);
            i0 i0VarA3 = androidx.core.view.j.a(display, 2);
            i0 i0VarA4 = androidx.core.view.j.a(display, 3);
            return androidx.core.view.l.a(point.x, point.y, false, i0VarA != null ? i0VarA.b() : 0, i0VarA2 != null ? i0VarA2.b() : 0, i0VarA3 != null ? i0VarA3.b() : 0, i0VarA4 != null ? i0VarA4.b() : 0);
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

        private Rect[] E(m4.e eVar) {
            ArrayList arrayList = new ArrayList();
            if (eVar.f19367a != 0) {
                arrayList.add(new Rect(0, 0, eVar.f19367a, this.f7460j));
            }
            if (eVar.f19368b != 0) {
                arrayList.add(new Rect(0, 0, this.f7461k, eVar.f19368b));
            }
            if (eVar.f19369c != 0) {
                int i6 = this.f7461k;
                arrayList.add(new Rect(i6 - eVar.f19369c, 0, i6, this.f7460j));
            }
            if (eVar.f19370d != 0) {
                int i7 = this.f7460j;
                arrayList.add(new Rect(0, i7 - eVar.f19370d, this.f7461k, i7));
            }
            return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
        }

        @SuppressLint({"WrongConstant"})
        private m4.e F(int i6, boolean z5) {
            m4.e eVarA = m4.e.f19366e;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    eVarA = m4.e.a(eVarA, G(i7, z5));
                }
            }
            return eVarA;
        }

        private m4.e H() {
            l1 l1Var = this.f7456f;
            return l1Var != null ? l1Var.i() : m4.e.f19366e;
        }

        private m4.e I(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f7448n) {
                K();
            }
            Method method = f7449o;
            if (method != null && f7450p != null && f7451q != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) f7451q.get(f7452r.get(objInvoke));
                    if (rect != null) {
                        return m4.e.d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e6) {
                    e6.getMessage();
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void K() {
            try {
                f7449o = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f7450p = cls;
                f7451q = cls.getDeclaredField("mVisibleInsets");
                f7452r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f7451q.setAccessible(true);
                f7452r.setAccessible(true);
            } catch (ReflectiveOperationException e6) {
                e6.getMessage();
            }
            f7448n = true;
        }

        static boolean L(int i6, int i7) {
            return (i6 & 6) == (i7 & 6);
        }

        @Override // androidx.core.view.l1.q
        void A(Rect[][] rectArr) {
            Objects.requireNonNull(rectArr);
            this.f7462l = (Rect[][]) rectArr.clone();
        }

        @Override // androidx.core.view.l1.q
        void B(Rect[][] rectArr) {
            Objects.requireNonNull(rectArr);
            this.f7463m = (Rect[][]) rectArr.clone();
        }

        protected m4.e G(int i6, boolean z5) {
            m4.e eVarI;
            int i7;
            if (i6 == 1) {
                if (z5) {
                    return m4.e.c(0, Math.max(H().f19368b, n().f19368b), 0, 0);
                }
                return (this.f7458h & 4) != 0 ? m4.e.f19366e : m4.e.c(0, n().f19368b, 0, 0);
            }
            if (i6 == 2) {
                if (z5) {
                    m4.e eVarH = H();
                    m4.e eVarL = l();
                    return m4.e.c(Math.max(eVarH.f19367a, eVarL.f19367a), 0, Math.max(eVarH.f19369c, eVarL.f19369c), Math.max(eVarH.f19370d, eVarL.f19370d));
                }
                if ((this.f7458h & 2) != 0) {
                    return m4.e.f19366e;
                }
                m4.e eVarN = n();
                l1 l1Var = this.f7456f;
                eVarI = l1Var != null ? l1Var.i() : null;
                int iMin = eVarN.f19370d;
                if (eVarI != null) {
                    iMin = Math.min(iMin, eVarI.f19370d);
                }
                return m4.e.c(eVarN.f19367a, 0, eVarN.f19369c, iMin);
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
                    return m4.e.f19366e;
                }
                l1 l1Var2 = this.f7456f;
                androidx.core.view.k kVarF = l1Var2 != null ? l1Var2.f() : h();
                return kVarF != null ? m4.e.c(kVarF.c(), kVarF.e(), kVarF.d(), kVarF.b()) : m4.e.f19366e;
            }
            m4.e[] eVarArr = this.f7454d;
            eVarI = eVarArr != null ? eVarArr[r.e(8)] : null;
            if (eVarI != null) {
                return eVarI;
            }
            m4.e eVarN2 = n();
            m4.e eVarH2 = H();
            int i8 = eVarN2.f19370d;
            if (i8 > eVarH2.f19370d) {
                return m4.e.c(0, 0, 0, i8);
            }
            m4.e eVar = this.f7457g;
            return (eVar == null || eVar.equals(m4.e.f19366e) || (i7 = this.f7457g.f19370d) <= eVarH2.f19370d) ? m4.e.f19366e : m4.e.c(0, 0, 0, i7);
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
            return !G(i6, false).equals(m4.e.f19366e);
        }

        @Override // androidx.core.view.l1.q
        void d(View view) {
            this.f7461k = view.getWidth();
            this.f7460j = view.getHeight();
            m4.e eVarI = I(view);
            if (eVarI == null) {
                eVarI = m4.e.f19366e;
            }
            x(eVarI);
        }

        @Override // androidx.core.view.l1.q
        void e(l1 l1Var) {
            l1Var.A(this.f7456f);
            l1Var.z(this.f7457g);
            l1Var.B(this.f7458h);
            l1Var.x(this.f7459i);
            l1Var.C(this.f7462l);
            l1Var.D(this.f7463m);
        }

        @Override // androidx.core.view.l1.q
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f7457g, iVar.f7457g) && L(this.f7458h, iVar.f7458h);
        }

        @Override // androidx.core.view.l1.q
        List<Rect> f(int i6) {
            return D(this.f7462l, i6);
        }

        @Override // androidx.core.view.l1.q
        List<Rect> g(int i6) {
            return D(this.f7463m, i6);
        }

        @Override // androidx.core.view.l1.q
        public m4.e i(int i6) {
            return F(i6, false);
        }

        @Override // androidx.core.view.l1.q
        public m4.e j(int i6) {
            return F(i6, true);
        }

        @Override // androidx.core.view.l1.q
        final m4.e n() {
            if (this.f7455e == null) {
                this.f7455e = m4.e.c(this.f7453c.getSystemWindowInsetLeft(), this.f7453c.getSystemWindowInsetTop(), this.f7453c.getSystemWindowInsetRight(), this.f7453c.getSystemWindowInsetBottom());
            }
            return this.f7455e;
        }

        @Override // androidx.core.view.l1.q
        void p(View view) {
            this.f7459i = C(view);
        }

        @Override // androidx.core.view.l1.q
        @SuppressLint({"WrongConstant"})
        void q() {
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                int iE = r.e(i6);
                this.f7462l[iE] = E(i(i6));
                if (i6 != 8) {
                    this.f7463m[iE] = E(j(i6));
                }
            }
        }

        @Override // androidx.core.view.l1.q
        l1 r(int i6, int i7, int i8, int i9) {
            a aVar = new a(l1.F(this.f7453c));
            aVar.d(l1.s(n(), i6, i7, i8, i9));
            aVar.c(l1.s(l(), i6, i7, i8, i9));
            return aVar.a();
        }

        @Override // androidx.core.view.l1.q
        boolean t() {
            return this.f7453c.isRound();
        }

        @Override // androidx.core.view.l1.q
        @SuppressLint({"WrongConstant"})
        boolean u(int i6) {
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0 && !J(i7)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.l1.q
        public void v(androidx.core.view.l lVar) {
            this.f7459i = lVar;
        }

        @Override // androidx.core.view.l1.q
        public void w(m4.e[] eVarArr) {
            this.f7454d = eVarArr;
        }

        @Override // androidx.core.view.l1.q
        void x(m4.e eVar) {
            this.f7457g = eVar;
        }

        @Override // androidx.core.view.l1.q
        void y(l1 l1Var) {
            this.f7456f = l1Var;
        }

        @Override // androidx.core.view.l1.q
        void z(int i6) {
            this.f7458h = i6;
        }

        i(l1 l1Var, i iVar) {
            this(l1Var, new WindowInsets(iVar.f7453c));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f7439a;

        public a() {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 36) {
                this.f7439a = new g();
                return;
            }
            if (i6 >= 35) {
                this.f7439a = new f();
                return;
            }
            if (i6 >= 34) {
                this.f7439a = new e();
                return;
            }
            if (i6 >= 31) {
                this.f7439a = new d();
            } else if (i6 >= 30) {
                this.f7439a = new c();
            } else {
                this.f7439a = new b();
            }
        }

        public l1 a() {
            return this.f7439a.b();
        }

        public a b(int i6, m4.e eVar) {
            this.f7439a.d(i6, eVar);
            return this;
        }

        @Deprecated
        public a c(m4.e eVar) {
            this.f7439a.f(eVar);
            return this;
        }

        @Deprecated
        public a d(m4.e eVar) {
            this.f7439a.h(eVar);
            return this;
        }

        public a(l1 l1Var) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 36) {
                this.f7439a = new g(l1Var);
                return;
            }
            if (i6 >= 35) {
                this.f7439a = new f(l1Var);
                return;
            }
            if (i6 >= 34) {
                this.f7439a = new e(l1Var);
                return;
            }
            if (i6 >= 31) {
                this.f7439a = new d(l1Var);
            } else if (i6 >= 30) {
                this.f7439a = new c(l1Var);
            } else {
                this.f7439a = new b(l1Var);
            }
        }
    }

    public l1(l1 l1Var) {
        if (l1Var != null) {
            q qVar = l1Var.f7438a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 35 && (qVar instanceof p)) {
                this.f7438a = new p(this, (p) qVar);
            } else if (i6 >= 34 && (qVar instanceof o)) {
                this.f7438a = new o(this, (o) qVar);
            } else if (i6 >= 31 && (qVar instanceof n)) {
                this.f7438a = new n(this, (n) qVar);
            } else if (i6 >= 30 && (qVar instanceof m)) {
                this.f7438a = new m(this, (m) qVar);
            } else if (qVar instanceof l) {
                this.f7438a = new l(this, (l) qVar);
            } else if (qVar instanceof k) {
                this.f7438a = new k(this, (k) qVar);
            } else if (qVar instanceof j) {
                this.f7438a = new j(this, (j) qVar);
            } else if (qVar instanceof i) {
                this.f7438a = new i(this, (i) qVar);
            } else {
                this.f7438a = new q(this);
            }
            qVar.e(this);
            return;
        }
        this.f7438a = new q(this);
    }
}
