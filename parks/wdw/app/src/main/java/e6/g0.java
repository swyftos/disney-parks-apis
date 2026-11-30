package e6;

import androidx.preference.Preference;
import com.google.common.collect.a1;
import com.google.common.collect.h1;
import com.google.common.collect.y0;
import h6.q0;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class g0 {
    public static final g0 J;

    @Deprecated
    public static final g0 K;
    private static final String L;
    private static final String M;
    private static final String N;
    private static final String O;
    private static final String P;
    private static final String Q;
    private static final String R;
    private static final String S;
    private static final String T;
    private static final String U;
    private static final String V;
    private static final String W;
    private static final String X;
    private static final String Y;
    private static final String Z;
    private static final String a0;
    private static final String b0;
    private static final String c0;
    private static final String d0;
    private static final String e0;
    private static final String f0;
    private static final String g0;
    private static final String h0;
    private static final String i0;
    private static final String j0;
    private static final String k0;
    private static final String l0;
    private static final String m0;
    private static final String n0;
    private static final String o0;
    private static final String p0;
    private static final String q0;
    private static final String r0;
    private static final String s0;
    private static final String t0;
    private static final String u0;
    private static final String v0;
    private static final String w0;
    public final int A;
    public final boolean B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final a1<e0, f0> H;
    public final h1<Integer> I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final y0<String> m;
    public final y0<String> n;
    public final y0<String> o;
    public final int p;
    public final y0<String> q;
    public final y0<String> r;
    public final int s;
    public final int t;
    public final int u;
    public final y0<String> v;
    public final b w;
    public final boolean x;
    public final y0<String> y;
    public final y0<String> z;

    public static final class b {
        public static final b d = new a().d();
        private static final String e = q0.F0(1);
        private static final String f = q0.F0(2);
        private static final String g = q0.F0(3);
        public final int a;
        public final boolean b;
        public final boolean c;

        public static final class a {
            private int a = 0;
            private boolean b = false;
            private boolean c = false;

            public b d() {
                return new b(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.a == bVar.a && this.b == bVar.b && this.c == bVar.c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
        }
    }

    static {
        g0 g0VarJ = new c().J();
        J = g0VarJ;
        K = g0VarJ;
        L = q0.F0(1);
        M = q0.F0(2);
        N = q0.F0(3);
        O = q0.F0(4);
        P = q0.F0(5);
        Q = q0.F0(6);
        R = q0.F0(7);
        S = q0.F0(8);
        T = q0.F0(9);
        U = q0.F0(10);
        V = q0.F0(11);
        W = q0.F0(12);
        X = q0.F0(13);
        Y = q0.F0(14);
        Z = q0.F0(15);
        a0 = q0.F0(16);
        b0 = q0.F0(17);
        c0 = q0.F0(18);
        d0 = q0.F0(19);
        e0 = q0.F0(20);
        f0 = q0.F0(21);
        g0 = q0.F0(22);
        h0 = q0.F0(23);
        i0 = q0.F0(24);
        j0 = q0.F0(25);
        k0 = q0.F0(26);
        l0 = q0.F0(27);
        m0 = q0.F0(28);
        n0 = q0.F0(29);
        o0 = q0.F0(30);
        p0 = q0.F0(31);
        q0 = q0.F0(32);
        r0 = q0.F0(33);
        s0 = q0.F0(34);
        t0 = q0.F0(35);
        u0 = q0.F0(36);
        v0 = q0.F0(37);
        w0 = q0.F0(38);
    }

    protected g0(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        this.d = cVar.d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
        this.j = cVar.j;
        this.k = cVar.k;
        this.l = cVar.l;
        this.m = cVar.m;
        this.n = cVar.n;
        this.o = cVar.o;
        this.p = cVar.p;
        this.q = cVar.q;
        this.s = cVar.s;
        this.t = cVar.t;
        this.r = cVar.r;
        this.u = cVar.u;
        this.v = cVar.v;
        this.w = cVar.w;
        this.x = cVar.x;
        this.y = cVar.y;
        this.A = cVar.z;
        this.B = cVar.A;
        this.z = cVar.B;
        this.C = cVar.C;
        this.D = cVar.D;
        this.E = cVar.E;
        this.F = cVar.F;
        this.G = cVar.G;
        this.H = a1.e(cVar.H);
        this.I = h1.t(cVar.I);
    }

    public c a() {
        return new c(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            g0 g0Var = (g0) obj;
            if (this.a == g0Var.a && this.b == g0Var.b && this.c == g0Var.c && this.d == g0Var.d && this.e == g0Var.e && this.f == g0Var.f && this.g == g0Var.g && this.h == g0Var.h && this.l == g0Var.l && this.i == g0Var.i && this.j == g0Var.j && this.k == g0Var.k && this.m.equals(g0Var.m) && this.n.equals(g0Var.n) && this.o.equals(g0Var.o) && this.p == g0Var.p && this.q.equals(g0Var.q) && this.s == g0Var.s && this.t == g0Var.t && this.r.equals(g0Var.r) && this.u == g0Var.u && this.v.equals(g0Var.v) && this.w.equals(g0Var.w) && this.x == g0Var.x && this.z.equals(g0Var.z) && this.y.equals(g0Var.y) && this.A == g0Var.A && this.B == g0Var.B && this.C == g0Var.C && this.D == g0Var.D && this.E == g0Var.E && this.F == g0Var.F && this.G == g0Var.G && this.H.equals(g0Var.H) && this.I.equals(g0Var.I)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + this.p) * 31) + this.q.hashCode()) * 31) + this.s) * 31) + this.t) * 31) + this.r.hashCode()) * 31) + this.u) * 31) + this.v.hashCode()) * 31) + this.w.hashCode()) * 31) + (this.x ? 1 : 0)) * 31) + this.y.hashCode()) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31) + this.z.hashCode()) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + this.H.hashCode()) * 31) + this.I.hashCode();
    }

    public static class c {
        private boolean A;
        private y0<String> B;
        private int C;
        private boolean D;
        private boolean E;
        private boolean F;
        private boolean G;
        private HashMap<e0, f0> H;
        private HashSet<Integer> I;
        private int a;
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private boolean l;
        private y0<String> m;
        private y0<String> n;
        private y0<String> o;
        private int p;
        private y0<String> q;
        private y0<String> r;
        private int s;
        private int t;
        private int u;
        private y0<String> v;
        private b w;
        private boolean x;
        private y0<String> y;
        private int z;

        public c() {
            this.a = Preference.DEFAULT_ORDER;
            this.b = Preference.DEFAULT_ORDER;
            this.c = Preference.DEFAULT_ORDER;
            this.d = Preference.DEFAULT_ORDER;
            this.i = Preference.DEFAULT_ORDER;
            this.j = Preference.DEFAULT_ORDER;
            this.k = true;
            this.l = true;
            this.m = y0.x();
            this.n = y0.x();
            this.o = y0.x();
            this.p = 0;
            this.q = y0.x();
            this.r = y0.x();
            this.s = 0;
            this.t = Preference.DEFAULT_ORDER;
            this.u = Preference.DEFAULT_ORDER;
            this.v = y0.x();
            this.w = b.d;
            this.x = false;
            this.y = y0.x();
            this.z = 0;
            this.A = true;
            this.B = y0.x();
            this.C = 0;
            this.D = false;
            this.E = false;
            this.F = false;
            this.G = false;
            this.H = new HashMap<>();
            this.I = new HashSet<>();
        }

        private void L(g0 g0Var) {
            this.a = g0Var.a;
            this.b = g0Var.b;
            this.c = g0Var.c;
            this.d = g0Var.d;
            this.e = g0Var.e;
            this.f = g0Var.f;
            this.g = g0Var.g;
            this.h = g0Var.h;
            this.i = g0Var.i;
            this.j = g0Var.j;
            this.k = g0Var.k;
            this.l = g0Var.l;
            this.n = g0Var.n;
            this.m = g0Var.m;
            this.o = g0Var.o;
            this.p = g0Var.p;
            this.q = g0Var.q;
            this.s = g0Var.s;
            this.r = g0Var.r;
            this.t = g0Var.t;
            this.u = g0Var.u;
            this.v = g0Var.v;
            this.w = g0Var.w;
            this.x = g0Var.x;
            this.y = g0Var.y;
            this.z = g0Var.A;
            this.A = g0Var.B;
            this.B = g0Var.z;
            this.C = g0Var.C;
            this.D = g0Var.D;
            this.E = g0Var.E;
            this.F = g0Var.F;
            this.G = g0Var.G;
            this.I = new HashSet<>((Collection) g0Var.I);
            this.H = new HashMap<>((Map) g0Var.H);
        }

        private static y0<String> M(String[] strArr) {
            y0.a aVarO = y0.o();
            for (String str : (String[]) com.google.common.base.s.s(strArr)) {
                aVarO.i(q0.X0((String) com.google.common.base.s.s(str)));
            }
            return aVarO.m();
        }

        public g0 J() {
            return new g0(this);
        }

        public c K(int i) {
            Iterator<f0> it = this.H.values().iterator();
            while (it.hasNext()) {
                if (it.next().a() == i) {
                    it.remove();
                }
            }
            return this;
        }

        protected c N(g0 g0Var) {
            L(g0Var);
            return this;
        }

        public c O(Set<Integer> set) {
            this.I.clear();
            this.I.addAll(set);
            return this;
        }

        public c P(int i) {
            this.C = i;
            return this;
        }

        public c Q(f0 f0Var) {
            K(f0Var.a());
            this.H.put(f0Var.a, f0Var);
            return this;
        }

        public c R(String str) {
            return str == null ? S(new String[0]) : S(str);
        }

        public c S(String... strArr) {
            this.y = M(strArr);
            this.A = false;
            return this;
        }

        public c T(int i) {
            this.z = i;
            this.A = false;
            return this;
        }

        public c U(int i, boolean z) {
            if (z) {
                this.I.add(Integer.valueOf(i));
                return this;
            }
            this.I.remove(Integer.valueOf(i));
            return this;
        }

        protected c(g0 g0Var) {
            L(g0Var);
        }
    }
}
