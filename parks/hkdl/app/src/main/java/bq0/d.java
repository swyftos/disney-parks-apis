package bq0;

import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class d {

    public static final class a extends d {
        @Override // bq0.d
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

        @Override // bq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.H().k0().size() - hVar2.p0();
        }

        @Override // bq0.d.o
        protected String c() {
            return "nth-last-child";
        }
    }

    public static final class b extends d {
        private String a;

        public b(String str) {
            this.a = str;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.s(this.a);
        }

        public String toString() {
            return String.format("[%s]", this.a);
        }
    }

    public static class b0 extends o {
        public b0(int i, int i2) {
            super(i, i2);
        }

        @Override // bq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            bq0.c cVarK0 = hVar2.H().k0();
            int i = 0;
            for (int iP0 = hVar2.p0(); iP0 < cVarK0.size(); iP0++) {
                if (cVarK0.get(iP0).N0().equals(hVar2.N0())) {
                    i++;
                }
            }
            return i;
        }

        @Override // bq0.d.o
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
            zp0.b.g(str);
            zp0.b.g(str2);
            this.a = aq0.a.b(str);
            boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
            this.b = z ? aq0.a.b(str2) : aq0.a.c(str2, z2);
        }
    }

    public static class c0 extends o {
        public c0(int i, int i2) {
            super(i, i2);
        }

        @Override // bq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            int i = 0;
            for (org.jsoup.nodes.h hVar3 : hVar2.H().k0()) {
                if (hVar3.N0().equals(hVar2.N0())) {
                    i++;
                }
                if (hVar3 == hVar2) {
                    break;
                }
            }
            return i;
        }

        @Override // bq0.d.o
        protected String c() {
            return "nth-of-type";
        }
    }

    /* JADX INFO: renamed from: bq0.d$d, reason: collision with other inner class name */
    public static final class C0012d extends d {
        private String a;

        public C0012d(String str) {
            zp0.b.g(str);
            this.a = aq0.a.a(str);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            Iterator<org.jsoup.nodes.a> it = hVar2.e().h().iterator();
            while (it.hasNext()) {
                if (aq0.a.a(it.next().getKey()).startsWith(this.a)) {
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
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarH = hVar2.H();
            return (hVarH == null || (hVarH instanceof org.jsoup.nodes.f) || !hVar2.M0().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    public static final class e extends c {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.s(this.a) && this.b.equalsIgnoreCase(hVar2.c(this.a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.a, this.b);
        }
    }

    public static final class e0 extends d {
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarH = hVar2.H();
            if (hVarH != null && !(hVarH instanceof org.jsoup.nodes.f)) {
                Iterator<org.jsoup.nodes.h> it = hVarH.k0().iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().N0().equals(hVar2.N0())) {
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.s(this.a) && aq0.a.a(hVar2.c(this.a)).contains(this.b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.a, this.b);
        }
    }

    public static final class f0 extends d {
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar instanceof org.jsoup.nodes.f) {
                hVar = hVar.h0(0);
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.s(this.a) && aq0.a.a(hVar2.c(this.a)).endsWith(this.b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.a, this.b);
        }
    }

    public static final class g0 extends d {
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            if (hVar2 instanceof org.jsoup.nodes.o) {
                return true;
            }
            for (org.jsoup.nodes.p pVar : hVar2.Q0()) {
                org.jsoup.nodes.o oVar = new org.jsoup.nodes.o(org.jsoup.parser.h.p(hVar2.O0()), hVar2.g(), hVar2.e());
                pVar.P(oVar);
                oVar.c0(pVar);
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
            this.a = aq0.a.b(str);
            this.b = pattern;
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.s(this.a) && this.b.matcher(hVar2.c(this.a)).find();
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return this.a.matcher(hVar2.P0()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.a);
        }
    }

    public static final class i extends c {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // bq0.d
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return this.a.matcher(hVar2.C0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.a);
        }
    }

    public static final class j extends c {
        public j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.s(this.a) && aq0.a.a(hVar2.c(this.a)).startsWith(this.b);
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.B0().equals(this.a);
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.t0(this.a);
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.B0().endsWith(this.a);
        }

        public String toString() {
            return String.format("%s", this.a);
        }
    }

    public static final class l extends d {
        private String a;

        public l(String str) {
            this.a = aq0.a.a(str);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return aq0.a.a(hVar2.n0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.a);
        }
    }

    public static final class m extends d {
        private String a;

        public m(String str) {
            this.a = aq0.a.a(str);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return aq0.a.a(hVar2.C0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.a);
        }
    }

    public static final class n extends d {
        private String a;

        public n(String str) {
            this.a = aq0.a.a(str);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return aq0.a.a(hVar2.P0()).contains(this.a);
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarH = hVar2.H();
            if (hVarH != null && !(hVarH instanceof org.jsoup.nodes.f)) {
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return this.a.equals(hVar2.w0());
        }

        public String toString() {
            return String.format("#%s", this.a);
        }
    }

    public static final class q extends r {
        public q(int i) {
            super(i);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.p0() == this.a;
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

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.p0() > this.a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.a));
        }
    }

    public static final class t extends r {
        public t(int i) {
            super(i);
        }

        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar != hVar2 && hVar2.p0() < this.a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.a));
        }
    }

    public static final class u extends d {
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            for (org.jsoup.nodes.m mVar : hVar2.l()) {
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
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarH = hVar2.H();
            return (hVarH == null || (hVarH instanceof org.jsoup.nodes.f) || hVar2.p0() != 0) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    public static final class w extends c0 {
        public w() {
            super(0, 1);
        }

        @Override // bq0.d.o
        public String toString() {
            return ":first-of-type";
        }
    }

    public static final class x extends d {
        @Override // bq0.d
        public boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            org.jsoup.nodes.h hVarH = hVar2.H();
            return (hVarH == null || (hVarH instanceof org.jsoup.nodes.f) || hVar2.p0() != hVarH.k0().size() - 1) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    public static final class y extends b0 {
        public y() {
            super(0, 1);
        }

        @Override // bq0.d.o
        public String toString() {
            return ":last-of-type";
        }
    }

    public static final class z extends o {
        public z(int i, int i2) {
            super(i, i2);
        }

        @Override // bq0.d.o
        protected int b(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
            return hVar2.p0() + 1;
        }

        @Override // bq0.d.o
        protected String c() {
            return "nth-child";
        }
    }

    protected d() {
    }

    public abstract boolean a(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2);
}
