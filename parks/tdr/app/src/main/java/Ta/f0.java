package Ta;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f18994b = i.f19009l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f18995a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class c extends b {
        c() {
        }

        @Override // n0.f0.d
        void c(int i5, p012c0.f fVar) {
            this.f18997c.setInsets(l.a(i5), fVar.d());
        }

        c(f0 f0Var) {
            super(f0Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f0 f18998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p012c0.f[] f18999b;

        d() {
            this(new f0((f0) null));
        }

        protected final void a() {
            p012c0.f[] fVarArr = this.f18999b;
            if (fVarArr != null) {
                p012c0.f fVarF = fVarArr[k.b(1)];
                p012c0.f fVarF2 = this.f18999b[k.b(2)];
                if (fVarF2 == null) {
                    fVarF2 = this.f18998a.f(2);
                }
                if (fVarF == null) {
                    fVarF = this.f18998a.f(1);
                }
                g(p012c0.f.a(fVarF, fVarF2));
                p012c0.f fVar = this.f18999b[k.b(16)];
                if (fVar != null) {
                    f(fVar);
                }
                p012c0.f fVar2 = this.f18999b[k.b(32)];
                if (fVar2 != null) {
                    d(fVar2);
                }
                p012c0.f fVar3 = this.f18999b[k.b(64)];
                if (fVar3 != null) {
                    h(fVar3);
                }
            }
        }

        f0 b() {
            throw null;
        }

        void c(int i5, p012c0.f fVar) {
            throw null;
        }

        void d(p012c0.f fVar) {
            throw null;
        }

        void e(p012c0.f fVar) {
            throw null;
        }

        void f(p012c0.f fVar) {
            throw null;
        }

        void g(p012c0.f fVar) {
            throw null;
        }

        void h(p012c0.f fVar) {
            throw null;
        }

        d(f0 f0Var) {
            this.f18998a = f0Var;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class g extends f {
        g(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
        }

        @Override // n0.f0.j
        f0 a() {
            return f0.u(this.f19000c.consumeDisplayCutout());
        }

        @Override // n0.f0.e, n0.f0.j
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f19000c, gVar.f19000c) && Objects.equals(this.f19004g, gVar.f19004g);
        }

        @Override // n0.f0.j
        C1308q f() {
            return C1308q.e(this.f19000c.getDisplayCutout());
        }

        @Override // n0.f0.j
        public int hashCode() {
            return this.f19000c.hashCode();
        }

        g(f0 f0Var, g gVar) {
            super(f0Var, gVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class i extends h {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final f0 f19009l = f0.u(WindowInsets.CONSUMED);

        i(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
        }

        @Override // n0.f0.e, n0.f0.j
        public p012c0.f g(int i5) {
            return p012c0.f.c(this.f19000c.getInsets(l.a(i5)));
        }

        @Override // n0.f0.e, n0.f0.j
        public boolean p(int i5) {
            return this.f19000c.isVisible(l.a(i5));
        }

        i(f0 f0Var, i iVar) {
            super(f0Var, iVar);
        }

        @Override // n0.f0.e, n0.f0.j
        final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class k {
        public static int a() {
            return 8;
        }

        static int b(int i5) {
            if (i5 == 1) {
                return 0;
            }
            if (i5 == 2) {
                return 1;
            }
            if (i5 == 4) {
                return 2;
            }
            if (i5 == 8) {
                return 3;
            }
            if (i5 == 16) {
                return 4;
            }
            if (i5 == 32) {
                return 5;
            }
            if (i5 == 64) {
                return 6;
            }
            if (i5 == 128) {
                return 7;
            }
            if (i5 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i5);
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 7;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static final class l {
        static int a(int i5) {
            int iStatusBars;
            int i6 = 0;
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i5 & i7) != 0) {
                    if (i7 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i7 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i7 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i7 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i7 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i7 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i7 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i7 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i6 |= iStatusBars;
                }
            }
            return i6;
        }
    }

    private f0(WindowInsets windowInsets) {
        this.f18995a = new i(this, windowInsets);
    }

    static p012c0.f m(p012c0.f fVar, int i5, int i6, int i7, int i8) {
        int iMax = Math.max(0, fVar.f13598a - i5);
        int iMax2 = Math.max(0, fVar.f13599b - i6);
        int iMax3 = Math.max(0, fVar.f13600c - i7);
        int iMax4 = Math.max(0, fVar.f13601d - i8);
        return (iMax == i5 && iMax2 == i6 && iMax3 == i7 && iMax4 == i8) ? fVar : p012c0.f.b(iMax, iMax2, iMax3, iMax4);
    }

    public static f0 u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    public static f0 v(WindowInsets windowInsets, View view) {
        f0 f0Var = new f0((WindowInsets) p062m0.h.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            f0Var.s(Q.E(view));
            f0Var.d(view.getRootView());
        }
        return f0Var;
    }

    @Deprecated
    public f0 a() {
        return this.f18995a.a();
    }

    @Deprecated
    public f0 b() {
        return this.f18995a.b();
    }

    @Deprecated
    public f0 c() {
        return this.f18995a.c();
    }

    void d(View view) {
        this.f18995a.d(view);
    }

    public C1308q e() {
        return this.f18995a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f0) {
            return p062m0.c.a(this.f18995a, ((f0) obj).f18995a);
        }
        return false;
    }

    public p012c0.f f(int i5) {
        return this.f18995a.g(i5);
    }

    @Deprecated
    public p012c0.f g() {
        return this.f18995a.i();
    }

    @Deprecated
    public int h() {
        return this.f18995a.k().f13601d;
    }

    public int hashCode() {
        j jVar = this.f18995a;
        if (jVar == null) {
            return 0;
        }
        return jVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f18995a.k().f13598a;
    }

    @Deprecated
    public int j() {
        return this.f18995a.k().f13600c;
    }

    @Deprecated
    public int k() {
        return this.f18995a.k().f13599b;
    }

    public f0 l(int i5, int i6, int i7, int i8) {
        return this.f18995a.m(i5, i6, i7, i8);
    }

    public boolean n() {
        return this.f18995a.n();
    }

    public boolean o(int i5) {
        return this.f18995a.p(i5);
    }

    @Deprecated
    public f0 p(int i5, int i6, int i7, int i8) {
        return new a(this).d(p012c0.f.b(i5, i6, i7, i8)).a();
    }

    void q(p012c0.f[] fVarArr) {
        this.f18995a.q(fVarArr);
    }

    void r(p012c0.f fVar) {
        this.f18995a.r(fVar);
    }

    void s(f0 f0Var) {
        this.f18995a.s(f0Var);
    }

    public WindowInsets t() {
        j jVar = this.f18995a;
        if (jVar instanceof e) {
            return ((e) jVar).f19000c;
        }
        return null;
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f18996a;

        public a() {
            this.f18996a = new c();
        }

        public f0 a() {
            return this.f18996a.b();
        }

        public a b(int i5, p012c0.f fVar) {
            this.f18996a.c(i5, fVar);
            return this;
        }

        @Deprecated
        public a c(p012c0.f fVar) {
            this.f18996a.e(fVar);
            return this;
        }

        @Deprecated
        public a d(p012c0.f fVar) {
            this.f18996a.g(fVar);
            return this;
        }

        public a(f0 f0Var) {
            this.f18996a = new c(f0Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f18997c;

        b() {
            this.f18997c = new WindowInsets.Builder();
        }

        @Override // n0.f0.d
        f0 b() {
            a();
            f0 f0VarU = f0.u(this.f18997c.build());
            f0VarU.q(this.f18999b);
            return f0VarU;
        }

        @Override // n0.f0.d
        void d(p012c0.f fVar) {
            this.f18997c.setMandatorySystemGestureInsets(fVar.d());
        }

        @Override // n0.f0.d
        void e(p012c0.f fVar) {
            this.f18997c.setStableInsets(fVar.d());
        }

        @Override // n0.f0.d
        void f(p012c0.f fVar) {
            this.f18997c.setSystemGestureInsets(fVar.d());
        }

        @Override // n0.f0.d
        void g(p012c0.f fVar) {
            this.f18997c.setSystemWindowInsets(fVar.d());
        }

        @Override // n0.f0.d
        void h(p012c0.f fVar) {
            this.f18997c.setTappableElementInsets(fVar.d());
        }

        b(f0 f0Var) {
            WindowInsets.Builder builder;
            super(f0Var);
            WindowInsets windowInsetsT = f0Var.t();
            if (windowInsetsT != null) {
                builder = new WindowInsets.Builder(windowInsetsT);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f18997c = builder;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class f extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p012c0.f f19005h;

        f(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
            this.f19005h = null;
        }

        @Override // n0.f0.j
        f0 b() {
            return f0.u(this.f19000c.consumeStableInsets());
        }

        @Override // n0.f0.j
        f0 c() {
            return f0.u(this.f19000c.consumeSystemWindowInsets());
        }

        @Override // n0.f0.j
        final p012c0.f i() {
            if (this.f19005h == null) {
                this.f19005h = p012c0.f.b(this.f19000c.getStableInsetLeft(), this.f19000c.getStableInsetTop(), this.f19000c.getStableInsetRight(), this.f19000c.getStableInsetBottom());
            }
            return this.f19005h;
        }

        @Override // n0.f0.j
        boolean n() {
            return this.f19000c.isConsumed();
        }

        f(f0 f0Var, f fVar) {
            super(f0Var, fVar);
            this.f19005h = null;
            this.f19005h = fVar.f19005h;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class e extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f19000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p012c0.f[] f19001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p012c0.f f19002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f0 f19003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p012c0.f f19004g;

        e(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var);
            this.f19002e = null;
            this.f19000c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private p012c0.f t(int i5, boolean z4) {
            p012c0.f fVarA = p012c0.f.f13597e;
            for (int i6 = 1; i6 <= 256; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    fVarA = p012c0.f.a(fVarA, u(i6, z4));
                }
            }
            return fVarA;
        }

        private p012c0.f v() {
            f0 f0Var = this.f19003f;
            return f0Var != null ? f0Var.g() : p012c0.f.f13597e;
        }

        private p012c0.f w(View view) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @Override // n0.f0.j
        void d(View view) {
            p012c0.f fVarW = w(view);
            if (fVarW == null) {
                fVarW = p012c0.f.f13597e;
            }
            r(fVarW);
        }

        @Override // n0.f0.j
        void e(f0 f0Var) {
            f0Var.s(this.f19003f);
            f0Var.r(this.f19004g);
        }

        @Override // n0.f0.j
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f19004g, ((e) obj).f19004g);
            }
            return false;
        }

        @Override // n0.f0.j
        public p012c0.f g(int i5) {
            return t(i5, false);
        }

        @Override // n0.f0.j
        final p012c0.f k() {
            if (this.f19002e == null) {
                this.f19002e = p012c0.f.b(this.f19000c.getSystemWindowInsetLeft(), this.f19000c.getSystemWindowInsetTop(), this.f19000c.getSystemWindowInsetRight(), this.f19000c.getSystemWindowInsetBottom());
            }
            return this.f19002e;
        }

        @Override // n0.f0.j
        f0 m(int i5, int i6, int i7, int i8) {
            a aVar = new a(f0.u(this.f19000c));
            aVar.d(f0.m(k(), i5, i6, i7, i8));
            aVar.c(f0.m(i(), i5, i6, i7, i8));
            return aVar.a();
        }

        @Override // n0.f0.j
        boolean o() {
            return this.f19000c.isRound();
        }

        @Override // n0.f0.j
        @SuppressLint({"WrongConstant"})
        boolean p(int i5) {
            for (int i6 = 1; i6 <= 256; i6 <<= 1) {
                if ((i5 & i6) != 0 && !x(i6)) {
                    return false;
                }
            }
            return true;
        }

        @Override // n0.f0.j
        public void q(p012c0.f[] fVarArr) {
            this.f19001d = fVarArr;
        }

        @Override // n0.f0.j
        void r(p012c0.f fVar) {
            this.f19004g = fVar;
        }

        @Override // n0.f0.j
        void s(f0 f0Var) {
            this.f19003f = f0Var;
        }

        protected p012c0.f u(int i5, boolean z4) {
            p012c0.f fVarG;
            int i6;
            if (i5 == 1) {
                return z4 ? p012c0.f.b(0, Math.max(v().f13599b, k().f13599b), 0, 0) : p012c0.f.b(0, k().f13599b, 0, 0);
            }
            if (i5 == 2) {
                if (z4) {
                    p012c0.f fVarV = v();
                    p012c0.f fVarI = i();
                    return p012c0.f.b(Math.max(fVarV.f13598a, fVarI.f13598a), 0, Math.max(fVarV.f13600c, fVarI.f13600c), Math.max(fVarV.f13601d, fVarI.f13601d));
                }
                p012c0.f fVarK = k();
                f0 f0Var = this.f19003f;
                fVarG = f0Var != null ? f0Var.g() : null;
                int iMin = fVarK.f13601d;
                if (fVarG != null) {
                    iMin = Math.min(iMin, fVarG.f13601d);
                }
                return p012c0.f.b(fVarK.f13598a, 0, fVarK.f13600c, iMin);
            }
            if (i5 != 8) {
                if (i5 == 16) {
                    return j();
                }
                if (i5 == 32) {
                    return h();
                }
                if (i5 == 64) {
                    return l();
                }
                if (i5 != 128) {
                    return p012c0.f.f13597e;
                }
                f0 f0Var2 = this.f19003f;
                C1308q c1308qE = f0Var2 != null ? f0Var2.e() : f();
                return c1308qE != null ? p012c0.f.b(c1308qE.b(), c1308qE.d(), c1308qE.c(), c1308qE.a()) : p012c0.f.f13597e;
            }
            p012c0.f[] fVarArr = this.f19001d;
            fVarG = fVarArr != null ? fVarArr[k.b(8)] : null;
            if (fVarG != null) {
                return fVarG;
            }
            p012c0.f fVarK2 = k();
            p012c0.f fVarV2 = v();
            int i7 = fVarK2.f13601d;
            if (i7 > fVarV2.f13601d) {
                return p012c0.f.b(0, 0, 0, i7);
            }
            p012c0.f fVar = this.f19004g;
            return (fVar == null || fVar.equals(p012c0.f.f13597e) || (i6 = this.f19004g.f13601d) <= fVarV2.f13601d) ? p012c0.f.f13597e : p012c0.f.b(0, 0, 0, i6);
        }

        protected boolean x(int i5) {
            if (i5 != 1 && i5 != 2) {
                if (i5 == 4) {
                    return false;
                }
                if (i5 != 8 && i5 != 128) {
                    return true;
                }
            }
            return !u(i5, false).equals(p012c0.f.f13597e);
        }

        e(f0 f0Var, e eVar) {
            this(f0Var, new WindowInsets(eVar.f19000c));
        }
    }

    public f0(f0 f0Var) {
        if (f0Var != null) {
            j jVar = f0Var.f18995a;
            if (jVar instanceof i) {
                this.f18995a = new i(this, (i) jVar);
            } else if (jVar instanceof h) {
                this.f18995a = new h(this, (h) jVar);
            } else if (jVar instanceof g) {
                this.f18995a = new g(this, (g) jVar);
            } else if (jVar instanceof f) {
                this.f18995a = new f(this, (f) jVar);
            } else if (jVar instanceof e) {
                this.f18995a = new e(this, (e) jVar);
            } else {
                this.f18995a = new j(this);
            }
            jVar.e(this);
            return;
        }
        this.f18995a = new j(this);
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class h extends g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private p012c0.f f19006i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private p012c0.f f19007j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p012c0.f f19008k;

        h(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
            this.f19006i = null;
            this.f19007j = null;
            this.f19008k = null;
        }

        @Override // n0.f0.j
        p012c0.f h() {
            if (this.f19007j == null) {
                this.f19007j = p012c0.f.c(this.f19000c.getMandatorySystemGestureInsets());
            }
            return this.f19007j;
        }

        @Override // n0.f0.j
        p012c0.f j() {
            if (this.f19006i == null) {
                this.f19006i = p012c0.f.c(this.f19000c.getSystemGestureInsets());
            }
            return this.f19006i;
        }

        @Override // n0.f0.j
        p012c0.f l() {
            if (this.f19008k == null) {
                this.f19008k = p012c0.f.c(this.f19000c.getTappableElementInsets());
            }
            return this.f19008k;
        }

        @Override // n0.f0.e, n0.f0.j
        f0 m(int i5, int i6, int i7, int i8) {
            return f0.u(this.f19000c.inset(i5, i6, i7, i8));
        }

        h(f0 f0Var, h hVar) {
            super(f0Var, hVar);
            this.f19006i = null;
            this.f19007j = null;
            this.f19008k = null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f0 f19010b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f0 f19011a;

        j(f0 f0Var) {
            this.f19011a = f0Var;
        }

        f0 a() {
            return this.f19011a;
        }

        f0 b() {
            return this.f19011a;
        }

        f0 c() {
            return this.f19011a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return o() == jVar.o() && n() == jVar.n() && p062m0.c.a(k(), jVar.k()) && p062m0.c.a(i(), jVar.i()) && p062m0.c.a(f(), jVar.f());
        }

        C1308q f() {
            return null;
        }

        p012c0.f g(int i5) {
            return p012c0.f.f13597e;
        }

        p012c0.f h() {
            return k();
        }

        public int hashCode() {
            return p062m0.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        p012c0.f i() {
            return p012c0.f.f13597e;
        }

        p012c0.f j() {
            return k();
        }

        p012c0.f k() {
            return p012c0.f.f13597e;
        }

        p012c0.f l() {
            return k();
        }

        f0 m(int i5, int i6, int i7, int i8) {
            return f19010b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i5) {
            return true;
        }

        void d(View view) {
        }

        void e(f0 f0Var) {
        }

        public void q(p012c0.f[] fVarArr) {
        }

        void r(p012c0.f fVar) {
        }

        void s(f0 f0Var) {
        }
    }
}
