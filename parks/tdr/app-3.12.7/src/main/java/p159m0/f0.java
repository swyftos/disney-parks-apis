package p159m0;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f47739b = i.f47754l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f47740a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class c extends b {
        c() {
        }

        @Override // m0.f0.d
        void c(int i10, p015b0.f fVar) {
            this.f47742c.setInsets(l.a(i10), fVar.d());
        }

        c(f0 f0Var) {
            super(f0Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f0 f47743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p015b0.f[] f47744b;

        d() {
            this(new f0((f0) null));
        }

        protected final void a() {
            p015b0.f[] fVarArr = this.f47744b;
            if (fVarArr != null) {
                p015b0.f fVarF = fVarArr[k.b(1)];
                p015b0.f fVarF2 = this.f47744b[k.b(2)];
                if (fVarF2 == null) {
                    fVarF2 = this.f47743a.f(2);
                }
                if (fVarF == null) {
                    fVarF = this.f47743a.f(1);
                }
                g(p015b0.f.a(fVarF, fVarF2));
                p015b0.f fVar = this.f47744b[k.b(16)];
                if (fVar != null) {
                    f(fVar);
                }
                p015b0.f fVar2 = this.f47744b[k.b(32)];
                if (fVar2 != null) {
                    d(fVar2);
                }
                p015b0.f fVar3 = this.f47744b[k.b(64)];
                if (fVar3 != null) {
                    h(fVar3);
                }
            }
        }

        f0 b() {
            throw null;
        }

        void c(int i10, p015b0.f fVar) {
            throw null;
        }

        void d(p015b0.f fVar) {
            throw null;
        }

        void e(p015b0.f fVar) {
            throw null;
        }

        void f(p015b0.f fVar) {
            throw null;
        }

        void g(p015b0.f fVar) {
            throw null;
        }

        void h(p015b0.f fVar) {
            throw null;
        }

        d(f0 f0Var) {
            this.f47743a = f0Var;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class g extends f {
        g(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
        }

        @Override // m0.f0.j
        f0 a() {
            return f0.u(this.f47745c.consumeDisplayCutout());
        }

        @Override // m0.f0.e, m0.f0.j
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f47745c, gVar.f47745c) && Objects.equals(this.f47749g, gVar.f47749g);
        }

        @Override // m0.f0.j
        C4522q f() {
            return C4522q.e(this.f47745c.getDisplayCutout());
        }

        @Override // m0.f0.j
        public int hashCode() {
            return this.f47745c.hashCode();
        }

        g(f0 f0Var, g gVar) {
            super(f0Var, gVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class i extends h {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final f0 f47754l = f0.u(WindowInsets.CONSUMED);

        i(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
        }

        @Override // m0.f0.e, m0.f0.j
        public p015b0.f g(int i10) {
            return p015b0.f.c(this.f47745c.getInsets(l.a(i10)));
        }

        @Override // m0.f0.e, m0.f0.j
        public boolean p(int i10) {
            return this.f47745c.isVisible(l.a(i10));
        }

        i(f0 f0Var, i iVar) {
            super(f0Var, iVar);
        }

        @Override // m0.f0.e, m0.f0.j
        final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class k {
        public static int a() {
            return 8;
        }

        static int b(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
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
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    private f0(WindowInsets windowInsets) {
        this.f47740a = new i(this, windowInsets);
    }

    static p015b0.f m(p015b0.f fVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, fVar.f22481a - i10);
        int iMax2 = Math.max(0, fVar.f22482b - i11);
        int iMax3 = Math.max(0, fVar.f22483c - i12);
        int iMax4 = Math.max(0, fVar.f22484d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? fVar : p015b0.f.b(iMax, iMax2, iMax3, iMax4);
    }

    public static f0 u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    public static f0 v(WindowInsets windowInsets, View view) {
        f0 f0Var = new f0((WindowInsets) p146l0.h.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            f0Var.s(Q.E(view));
            f0Var.d(view.getRootView());
        }
        return f0Var;
    }

    @Deprecated
    public f0 a() {
        return this.f47740a.a();
    }

    @Deprecated
    public f0 b() {
        return this.f47740a.b();
    }

    @Deprecated
    public f0 c() {
        return this.f47740a.c();
    }

    void d(View view) {
        this.f47740a.d(view);
    }

    public C4522q e() {
        return this.f47740a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f0) {
            return p146l0.c.a(this.f47740a, ((f0) obj).f47740a);
        }
        return false;
    }

    public p015b0.f f(int i10) {
        return this.f47740a.g(i10);
    }

    @Deprecated
    public p015b0.f g() {
        return this.f47740a.i();
    }

    @Deprecated
    public int h() {
        return this.f47740a.k().f22484d;
    }

    public int hashCode() {
        j jVar = this.f47740a;
        if (jVar == null) {
            return 0;
        }
        return jVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f47740a.k().f22481a;
    }

    @Deprecated
    public int j() {
        return this.f47740a.k().f22483c;
    }

    @Deprecated
    public int k() {
        return this.f47740a.k().f22482b;
    }

    public f0 l(int i10, int i11, int i12, int i13) {
        return this.f47740a.m(i10, i11, i12, i13);
    }

    public boolean n() {
        return this.f47740a.n();
    }

    public boolean o(int i10) {
        return this.f47740a.p(i10);
    }

    @Deprecated
    public f0 p(int i10, int i11, int i12, int i13) {
        return new a(this).d(p015b0.f.b(i10, i11, i12, i13)).a();
    }

    void q(p015b0.f[] fVarArr) {
        this.f47740a.q(fVarArr);
    }

    void r(p015b0.f fVar) {
        this.f47740a.r(fVar);
    }

    void s(f0 f0Var) {
        this.f47740a.s(f0Var);
    }

    public WindowInsets t() {
        j jVar = this.f47740a;
        if (jVar instanceof e) {
            return ((e) jVar).f47745c;
        }
        return null;
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f47741a;

        public a() {
            this.f47741a = new c();
        }

        public f0 a() {
            return this.f47741a.b();
        }

        public a b(int i10, p015b0.f fVar) {
            this.f47741a.c(i10, fVar);
            return this;
        }

        @Deprecated
        public a c(p015b0.f fVar) {
            this.f47741a.e(fVar);
            return this;
        }

        @Deprecated
        public a d(p015b0.f fVar) {
            this.f47741a.g(fVar);
            return this;
        }

        public a(f0 f0Var) {
            this.f47741a = new c(f0Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f47742c;

        b() {
            this.f47742c = new WindowInsets.Builder();
        }

        @Override // m0.f0.d
        f0 b() {
            a();
            f0 f0VarU = f0.u(this.f47742c.build());
            f0VarU.q(this.f47744b);
            return f0VarU;
        }

        @Override // m0.f0.d
        void d(p015b0.f fVar) {
            this.f47742c.setMandatorySystemGestureInsets(fVar.d());
        }

        @Override // m0.f0.d
        void e(p015b0.f fVar) {
            this.f47742c.setStableInsets(fVar.d());
        }

        @Override // m0.f0.d
        void f(p015b0.f fVar) {
            this.f47742c.setSystemGestureInsets(fVar.d());
        }

        @Override // m0.f0.d
        void g(p015b0.f fVar) {
            this.f47742c.setSystemWindowInsets(fVar.d());
        }

        @Override // m0.f0.d
        void h(p015b0.f fVar) {
            this.f47742c.setTappableElementInsets(fVar.d());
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
            this.f47742c = builder;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class f extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p015b0.f f47750h;

        f(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
            this.f47750h = null;
        }

        @Override // m0.f0.j
        f0 b() {
            return f0.u(this.f47745c.consumeStableInsets());
        }

        @Override // m0.f0.j
        f0 c() {
            return f0.u(this.f47745c.consumeSystemWindowInsets());
        }

        @Override // m0.f0.j
        final p015b0.f i() {
            if (this.f47750h == null) {
                this.f47750h = p015b0.f.b(this.f47745c.getStableInsetLeft(), this.f47745c.getStableInsetTop(), this.f47745c.getStableInsetRight(), this.f47745c.getStableInsetBottom());
            }
            return this.f47750h;
        }

        @Override // m0.f0.j
        boolean n() {
            return this.f47745c.isConsumed();
        }

        f(f0 f0Var, f fVar) {
            super(f0Var, fVar);
            this.f47750h = null;
            this.f47750h = fVar.f47750h;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class e extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f47745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p015b0.f[] f47746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p015b0.f f47747e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f0 f47748f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p015b0.f f47749g;

        e(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var);
            this.f47747e = null;
            this.f47745c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private p015b0.f t(int i10, boolean z10) {
            p015b0.f fVarA = p015b0.f.f22480e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    fVarA = p015b0.f.a(fVarA, u(i11, z10));
                }
            }
            return fVarA;
        }

        private p015b0.f v() {
            f0 f0Var = this.f47748f;
            return f0Var != null ? f0Var.g() : p015b0.f.f22480e;
        }

        private p015b0.f w(View view) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @Override // m0.f0.j
        void d(View view) {
            p015b0.f fVarW = w(view);
            if (fVarW == null) {
                fVarW = p015b0.f.f22480e;
            }
            r(fVarW);
        }

        @Override // m0.f0.j
        void e(f0 f0Var) {
            f0Var.s(this.f47748f);
            f0Var.r(this.f47749g);
        }

        @Override // m0.f0.j
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f47749g, ((e) obj).f47749g);
            }
            return false;
        }

        @Override // m0.f0.j
        public p015b0.f g(int i10) {
            return t(i10, false);
        }

        @Override // m0.f0.j
        final p015b0.f k() {
            if (this.f47747e == null) {
                this.f47747e = p015b0.f.b(this.f47745c.getSystemWindowInsetLeft(), this.f47745c.getSystemWindowInsetTop(), this.f47745c.getSystemWindowInsetRight(), this.f47745c.getSystemWindowInsetBottom());
            }
            return this.f47747e;
        }

        @Override // m0.f0.j
        f0 m(int i10, int i11, int i12, int i13) {
            a aVar = new a(f0.u(this.f47745c));
            aVar.d(f0.m(k(), i10, i11, i12, i13));
            aVar.c(f0.m(i(), i10, i11, i12, i13));
            return aVar.a();
        }

        @Override // m0.f0.j
        boolean o() {
            return this.f47745c.isRound();
        }

        @Override // m0.f0.j
        @SuppressLint({"WrongConstant"})
        boolean p(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !x(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // m0.f0.j
        public void q(p015b0.f[] fVarArr) {
            this.f47746d = fVarArr;
        }

        @Override // m0.f0.j
        void r(p015b0.f fVar) {
            this.f47749g = fVar;
        }

        @Override // m0.f0.j
        void s(f0 f0Var) {
            this.f47748f = f0Var;
        }

        protected p015b0.f u(int i10, boolean z10) {
            p015b0.f fVarG;
            int i11;
            if (i10 == 1) {
                return z10 ? p015b0.f.b(0, Math.max(v().f22482b, k().f22482b), 0, 0) : p015b0.f.b(0, k().f22482b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    p015b0.f fVarV = v();
                    p015b0.f fVarI = i();
                    return p015b0.f.b(Math.max(fVarV.f22481a, fVarI.f22481a), 0, Math.max(fVarV.f22483c, fVarI.f22483c), Math.max(fVarV.f22484d, fVarI.f22484d));
                }
                p015b0.f fVarK = k();
                f0 f0Var = this.f47748f;
                fVarG = f0Var != null ? f0Var.g() : null;
                int iMin = fVarK.f22484d;
                if (fVarG != null) {
                    iMin = Math.min(iMin, fVarG.f22484d);
                }
                return p015b0.f.b(fVarK.f22481a, 0, fVarK.f22483c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return j();
                }
                if (i10 == 32) {
                    return h();
                }
                if (i10 == 64) {
                    return l();
                }
                if (i10 != 128) {
                    return p015b0.f.f22480e;
                }
                f0 f0Var2 = this.f47748f;
                C4522q c4522qE = f0Var2 != null ? f0Var2.e() : f();
                return c4522qE != null ? p015b0.f.b(c4522qE.b(), c4522qE.d(), c4522qE.c(), c4522qE.a()) : p015b0.f.f22480e;
            }
            p015b0.f[] fVarArr = this.f47746d;
            fVarG = fVarArr != null ? fVarArr[k.b(8)] : null;
            if (fVarG != null) {
                return fVarG;
            }
            p015b0.f fVarK2 = k();
            p015b0.f fVarV2 = v();
            int i12 = fVarK2.f22484d;
            if (i12 > fVarV2.f22484d) {
                return p015b0.f.b(0, 0, 0, i12);
            }
            p015b0.f fVar = this.f47749g;
            return (fVar == null || fVar.equals(p015b0.f.f22480e) || (i11 = this.f47749g.f22484d) <= fVarV2.f22484d) ? p015b0.f.f22480e : p015b0.f.b(0, 0, 0, i11);
        }

        protected boolean x(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !u(i10, false).equals(p015b0.f.f22480e);
        }

        e(f0 f0Var, e eVar) {
            this(f0Var, new WindowInsets(eVar.f47745c));
        }
    }

    public f0(f0 f0Var) {
        if (f0Var != null) {
            j jVar = f0Var.f47740a;
            if (jVar instanceof i) {
                this.f47740a = new i(this, (i) jVar);
            } else if (jVar instanceof h) {
                this.f47740a = new h(this, (h) jVar);
            } else if (jVar instanceof g) {
                this.f47740a = new g(this, (g) jVar);
            } else if (jVar instanceof f) {
                this.f47740a = new f(this, (f) jVar);
            } else if (jVar instanceof e) {
                this.f47740a = new e(this, (e) jVar);
            } else {
                this.f47740a = new j(this);
            }
            jVar.e(this);
            return;
        }
        this.f47740a = new j(this);
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class h extends g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private p015b0.f f47751i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private p015b0.f f47752j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p015b0.f f47753k;

        h(f0 f0Var, WindowInsets windowInsets) {
            super(f0Var, windowInsets);
            this.f47751i = null;
            this.f47752j = null;
            this.f47753k = null;
        }

        @Override // m0.f0.j
        p015b0.f h() {
            if (this.f47752j == null) {
                this.f47752j = p015b0.f.c(this.f47745c.getMandatorySystemGestureInsets());
            }
            return this.f47752j;
        }

        @Override // m0.f0.j
        p015b0.f j() {
            if (this.f47751i == null) {
                this.f47751i = p015b0.f.c(this.f47745c.getSystemGestureInsets());
            }
            return this.f47751i;
        }

        @Override // m0.f0.j
        p015b0.f l() {
            if (this.f47753k == null) {
                this.f47753k = p015b0.f.c(this.f47745c.getTappableElementInsets());
            }
            return this.f47753k;
        }

        @Override // m0.f0.e, m0.f0.j
        f0 m(int i10, int i11, int i12, int i13) {
            return f0.u(this.f47745c.inset(i10, i11, i12, i13));
        }

        h(f0 f0Var, h hVar) {
            super(f0Var, hVar);
            this.f47751i = null;
            this.f47752j = null;
            this.f47753k = null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f0 f47755b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f0 f47756a;

        j(f0 f0Var) {
            this.f47756a = f0Var;
        }

        f0 a() {
            return this.f47756a;
        }

        f0 b() {
            return this.f47756a;
        }

        f0 c() {
            return this.f47756a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return o() == jVar.o() && n() == jVar.n() && p146l0.c.a(k(), jVar.k()) && p146l0.c.a(i(), jVar.i()) && p146l0.c.a(f(), jVar.f());
        }

        C4522q f() {
            return null;
        }

        p015b0.f g(int i10) {
            return p015b0.f.f22480e;
        }

        p015b0.f h() {
            return k();
        }

        public int hashCode() {
            return p146l0.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        p015b0.f i() {
            return p015b0.f.f22480e;
        }

        p015b0.f j() {
            return k();
        }

        p015b0.f k() {
            return p015b0.f.f22480e;
        }

        p015b0.f l() {
            return k();
        }

        f0 m(int i10, int i11, int i12, int i13) {
            return f47755b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i10) {
            return true;
        }

        void d(View view) {
        }

        void e(f0 f0Var) {
        }

        public void q(p015b0.f[] fVarArr) {
        }

        void r(p015b0.f fVar) {
        }

        void s(f0 f0Var) {
        }
    }
}
