package eq0;

import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes11.dex */
public abstract class d {

    public static final class a extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    public static final class a0 extends o {
        public a0(int i, int i2) {
            super(i, i2);
        }

        @Override // eq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.E().f0().size() - hVar2.j0();
        }

        @Override // eq0.d.o
        protected String c() {
            return "nth-last-child";
        }
    }

    public static final class b extends d {
        private String a;

        public b(String str) {
            this.a = str;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.r(this.a);
        }

        public String toString() {
            return String.format("[%s]", this.a);
        }
    }

    public static class b0 extends o {
        public b0(int i, int i2) {
            super(i, i2);
        }

        @Override // eq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            eq0.c cVarF0 = hVar2.E().f0();
            int i = 0;
            for (int iJ0 = hVar2.j0(); iJ0 < cVarF0.size(); iJ0++) {
                if (cVarF0.get(iJ0).K0().equals(hVar2.K0())) {
                    i++;
                }
            }
            return i;
        }

        @Override // eq0.d.o
        protected String c() {
            return "nth-last-of-type";
        }
    }

    public static abstract class c extends d {
        String a;
        String b;

        public c(String str, String str2) {
            this(str, str2, true);
        }

        public c(String str, String str2, boolean z) {
            cq0.b.g(str);
            cq0.b.g(str2);
            this.a = dq0.a.b(str);
            boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
            this.b = z ? dq0.a.b(str2) : dq0.a.c(str2, z2);
        }
    }

    public static class c0 extends o {
        public c0(int i, int i2) {
            super(i, i2);
        }

        @Override // eq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            int i = 0;
            for (org.jsoup.nodes.h hVar3 : hVar2.E().f0()) {
                if (hVar3.K0().equals(hVar2.K0())) {
                    i++;
                }
                if (hVar3 == hVar2) {
                    break;
                }
            }
            return i;
        }

        @Override // eq0.d.o
        protected String c() {
            return "nth-of-type";
        }
    }

    /* JADX INFO: renamed from: eq0.d$d, reason: collision with other inner class name */
    public static final class C0054d extends d {
        private String a;

        public C0054d(String str) {
            cq0.b.g(str);
            this.a = dq0.a.a(str);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            Iterator<org.jsoup.nodes.a> it = hVar2.e().h().iterator();
            while (it.hasNext()) {
                if (dq0.a.a(it.next().getKey()).startsWith(this.a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.a);
        }
    }

    public static final class d0 extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarE = hVar2.E();
            return (hVarE == null || (hVarE instanceof org.jsoup.nodes.f) || !hVar2.J0().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    public static final class e extends c {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.r(this.a) && this.b.equalsIgnoreCase(hVar2.c(this.a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.a, this.b);
        }
    }

    public static final class e0 extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarE = hVar2.E();
            if (hVarE != null && !(hVarE instanceof org.jsoup.nodes.f)) {
                Iterator<org.jsoup.nodes.h> it = hVarE.f0().iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().K0().equals(hVar2.K0())) {
                        i++;
                    }
                }
                if (i == 1) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    public static final class f extends c {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.r(this.a) && dq0.a.a(hVar2.c(this.a)).contains(this.b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.a, this.b);
        }
    }

    public static final class f0 extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar instanceof org.jsoup.nodes.f) {
                hVar = hVar.d0(0);
            }
            return hVar2 == hVar;
        }

        public String toString() {
            return ":root";
        }
    }

    public static final class g extends c {
        public g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.r(this.a) && dq0.a.a(hVar2.c(this.a)).endsWith(this.b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.a, this.b);
        }
    }

    public static final class g0 extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar2 instanceof org.jsoup.nodes.o) {
                return true;
            }
            for (org.jsoup.nodes.p pVar : hVar2.N0()) {
                org.jsoup.nodes.o oVar = new org.jsoup.nodes.o(org.jsoup.parser.h.o(hVar2.L0()), hVar2.f(), hVar2.e());
                pVar.N(oVar);
                oVar.X(pVar);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    public static final class h extends d {
        String a;
        Pattern b;

        public h(String str, Pattern pattern) {
            this.a = dq0.a.b(str);
            this.b = pattern;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.r(this.a) && this.b.matcher(hVar2.c(this.a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.a, this.b.toString());
        }
    }

    public static final class h0 extends d {
        private Pattern a;

        public h0(Pattern pattern) {
            this.a = pattern;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return this.a.matcher(hVar2.M0()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.a);
        }
    }

    public static final class i extends c {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return !this.b.equalsIgnoreCase(hVar2.c(this.a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.a, this.b);
        }
    }

    public static final class i0 extends d {
        private Pattern a;

        public i0(Pattern pattern) {
            this.a = pattern;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return this.a.matcher(hVar2.z0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.a);
        }
    }

    public static final class j extends c {
        public j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.r(this.a) && dq0.a.a(hVar2.c(this.a)).startsWith(this.b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.a, this.b);
        }
    }

    public static final class j0 extends d {
        private String a;

        public j0(String str) {
            this.a = str;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.y0().equals(this.a);
        }

        public String toString() {
            return String.format("%s", this.a);
        }
    }

    public static final class k extends d {
        private String a;

        public k(String str) {
            this.a = str;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.q0(this.a);
        }

        public String toString() {
            return String.format(".%s", this.a);
        }
    }

    public static final class k0 extends d {
        private String a;

        public k0(String str) {
            this.a = str;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.y0().endsWith(this.a);
        }

        public String toString() {
            return String.format("%s", this.a);
        }
    }

    public static final class l extends d {
        private String a;

        public l(String str) {
            this.a = dq0.a.a(str);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return dq0.a.a(hVar2.h0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.a);
        }
    }

    public static final class m extends d {
        private String a;

        public m(String str) {
            this.a = dq0.a.a(str);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return dq0.a.a(hVar2.z0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.a);
        }
    }

    public static final class n extends d {
        private String a;

        public n(String str) {
            this.a = dq0.a.a(str);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return dq0.a.a(hVar2.M0()).contains(this.a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.a);
        }
    }

    public static abstract class o extends d {
        protected final int a;
        protected final int b;

        public o(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarE = hVar2.E();
            if (hVarE != null && !(hVarE instanceof org.jsoup.nodes.f)) {
                int iB = b(hVar, hVar2);
                int i = this.a;
                if (i == 0) {
                    return iB == this.b;
                }
                int i2 = this.b;
                if ((iB - i2) * i >= 0 && (iB - i2) % i == 0) {
                    return true;
                }
            }
            return false;
        }

        protected abstract int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2);

        protected abstract String c();

        public String toString() {
            if (this.a == 0) {
                return String.format(":%s(%d)", c(), Integer.valueOf(this.b));
            }
            return this.b == 0 ? String.format(":%s(%dn)", c(), Integer.valueOf(this.a)) : String.format(":%s(%dn%+d)", c(), Integer.valueOf(this.a), Integer.valueOf(this.b));
        }
    }

    public static final class p extends d {
        private String a;

        public p(String str) {
            this.a = str;
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return this.a.equals(hVar2.t0());
        }

        public String toString() {
            return String.format("#%s", this.a);
        }
    }

    public static final class q extends r {
        public q(int i) {
            super(i);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.j0() == this.a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.a));
        }
    }

    public static abstract class r extends d {
        int a;

        public r(int i) {
            this.a = i;
        }
    }

    public static final class s extends r {
        public s(int i) {
            super(i);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.j0() > this.a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.a));
        }
    }

    public static final class t extends r {
        public t(int i) {
            super(i);
        }

        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar != hVar2 && hVar2.j0() < this.a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.a));
        }
    }

    public static final class u extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (org.jsoup.nodes.m mVar : hVar2.j()) {
                if (!(mVar instanceof org.jsoup.nodes.d) && !(mVar instanceof org.jsoup.nodes.g)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    public static final class v extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarE = hVar2.E();
            return (hVarE == null || (hVarE instanceof org.jsoup.nodes.f) || hVar2.j0() != 0) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    public static final class w extends c0 {
        public w() {
            super(0, 1);
        }

        @Override // eq0.d.o
        public String toString() {
            return ":first-of-type";
        }
    }

    public static final class x extends d {
        @Override // eq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarE = hVar2.E();
            return (hVarE == null || (hVarE instanceof org.jsoup.nodes.f) || hVar2.j0() != hVarE.f0().size() - 1) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    public static final class y extends b0 {
        public y() {
            super(0, 1);
        }

        @Override // eq0.d.o
        public String toString() {
            return ":last-of-type";
        }
    }

    public static final class z extends o {
        public z(int i, int i2) {
            super(i, i2);
        }

        @Override // eq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.j0() + 1;
        }

        @Override // eq0.d.o
        protected String c() {
            return "nth-child";
        }
    }

    protected d() {
    }

    public abstract boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2);
}
