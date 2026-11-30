package ur0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    private static final String[] d = {MyPlansAnalytics.COMMA_SEPARATOR, ">", Marker.ANY_NON_NULL_MARKER, "~", EADetailsManagerImpl.NAME_SPACER};
    private static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
    private static final Pattern f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    private static final Pattern g = Pattern.compile("([+-])?(\\d+)");
    private org.jsoup.parser.j a;
    private String b;
    private List<d> c = new ArrayList();

    private h(String str) {
        sr0.b.g(str);
        String strTrim = str.trim();
        this.b = strTrim;
        this.a = new org.jsoup.parser.j(strTrim);
    }

    private void a() {
        this.c.add(new d.a());
    }

    private void b() {
        org.jsoup.parser.j jVar = new org.jsoup.parser.j(this.a.a('[', ']'));
        String strH = jVar.h(e);
        sr0.b.g(strH);
        jVar.i();
        if (jVar.j()) {
            if (strH.startsWith("^")) {
                this.c.add(new d.C0109d(strH.substring(1)));
                return;
            } else {
                this.c.add(new d.b(strH));
                return;
            }
        }
        if (jVar.k("=")) {
            this.c.add(new d.e(strH, jVar.q()));
            return;
        }
        if (jVar.k("!=")) {
            this.c.add(new d.i(strH, jVar.q()));
            return;
        }
        if (jVar.k("^=")) {
            this.c.add(new d.j(strH, jVar.q()));
            return;
        }
        if (jVar.k("$=")) {
            this.c.add(new d.g(strH, jVar.q()));
        } else if (jVar.k("*=")) {
            this.c.add(new d.f(strH, jVar.q()));
        } else {
            if (!jVar.k("~=")) {
                throw new i.a("Could not parse attribute query '%s': unexpected token at '%s'", this.b, jVar.q());
            }
            this.c.add(new d.h(strH, Pattern.compile(jVar.q())));
        }
    }

    private void c() {
        String strE = this.a.e();
        sr0.b.g(strE);
        this.c.add(new d.k(strE.trim()));
    }

    private void d() {
        String strE = this.a.e();
        sr0.b.g(strE);
        this.c.add(new d.p(strE));
    }

    private void e() {
        String strB = tr0.a.b(this.a.f());
        sr0.b.g(strB);
        if (strB.startsWith("*|")) {
            this.c.add(new b.C0108b(new d.j0(strB), new d.k0(strB.replace("*|", MyPlansAnalytics.COLON_SEPARATOR))));
            return;
        }
        if (strB.contains("|")) {
            strB = strB.replace("|", MyPlansAnalytics.COLON_SEPARATOR);
        }
        this.c.add(new d.j0(strB));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00c0, please report this as an issue */
    private void f(char c) {
        d aVar;
        d dVar;
        boolean z;
        b.C0108b c0108b;
        d dVar2;
        b.a aVar2;
        b.a aVar3;
        b.a aVar4;
        d dVar3;
        b.a aVar5;
        this.a.i();
        d dVarT = t(h());
        if (this.c.size() == 1) {
            aVar = this.c.get(0);
            if ((aVar instanceof b.C0108b) && c != ',') {
                dVar = aVar;
                aVar = ((b.C0108b) aVar).c();
                z = true;
            }
            this.c.clear();
            if (c == '>') {
                aVar5 = new b.a(dVarT, new j.b(aVar));
            } else if (c == ' ') {
                aVar4 = new b.a(dVarT, new j.e(aVar));
            } else if (c == '+') {
                aVar3 = new b.a(dVarT, new j.c(aVar));
            } else if (c == '~') {
                aVar2 = new b.a(dVarT, new j.f(aVar));
            } else {
                if (c == ',') {
                    throw new i.a("Unknown combinator: " + c, new Object[0]);
                }
                if (aVar instanceof b.C0108b) {
                    b.C0108b c0108b2 = (b.C0108b) aVar;
                    c0108b2.e(dVarT);
                    dVar2 = c0108b2;
                } else {
                    c0108b = new b.C0108b();
                    c0108b.e(aVar);
                    c0108b.e(dVarT);
                }
            }
            if (z) {
                dVar2 = c0108b;
                dVar2 = aVar2;
                dVar2 = aVar3;
                dVar2 = aVar4;
                dVar2 = aVar5;
                ((b.C0108b) dVar).b(dVar2);
                dVar3 = dVar;
            } else {
                dVar2 = c0108b;
                dVar2 = aVar2;
                dVar2 = aVar3;
                dVar2 = aVar4;
                dVar2 = aVar5;
                dVar3 = dVar2;
            }
            this.c.add(dVar3);
        }
        aVar = new b.a(this.c);
        dVar = aVar;
        z = false;
        this.c.clear();
        if (c == '>') {
            aVar5 = new b.a(dVarT, new j.b(aVar));
        } else if (c == ' ') {
            aVar4 = new b.a(dVarT, new j.e(aVar));
        } else if (c == '+') {
            aVar3 = new b.a(dVarT, new j.c(aVar));
        } else if (c == '~') {
            aVar2 = new b.a(dVarT, new j.f(aVar));
        } else {
            if (c == ',') {
                throw new i.a("Unknown combinator: " + c, new Object[0]);
            }
            if (aVar instanceof b.C0108b) {
                b.C0108b c0108b3 = (b.C0108b) aVar;
                c0108b3.e(dVarT);
                dVar2 = c0108b3;
            } else {
                c0108b = new b.C0108b();
                c0108b.e(aVar);
                c0108b.e(dVarT);
            }
        }
        if (z) {
            dVar2 = c0108b;
            dVar2 = aVar2;
            dVar2 = aVar3;
            dVar2 = aVar4;
            dVar2 = aVar5;
            ((b.C0108b) dVar).b(dVar2);
            dVar3 = dVar;
        } else {
            dVar2 = c0108b;
            dVar2 = aVar2;
            dVar2 = aVar3;
            dVar2 = aVar4;
            dVar2 = aVar5;
            dVar3 = dVar2;
        }
        this.c.add(dVar3);
    }

    private int g() {
        String strTrim = this.a.b(")").trim();
        sr0.b.d(tr0.b.h(strTrim), "Index must be numeric");
        return Integer.parseInt(strTrim);
    }

    private String h() {
        StringBuilder sbB = tr0.b.b();
        while (!this.a.j()) {
            if (this.a.l("(")) {
                sbB.append("(");
                sbB.append(this.a.a('(', ')'));
                sbB.append(")");
            } else if (this.a.l(EADetailsManagerImpl.OPENING_TOKEN)) {
                sbB.append(EADetailsManagerImpl.OPENING_TOKEN);
                sbB.append(this.a.a('[', ']'));
                sbB.append(EADetailsManagerImpl.CLOSING_TOKEN);
            } else {
                if (this.a.n(d)) {
                    break;
                }
                sbB.append(this.a.c());
            }
        }
        return tr0.b.m(sbB);
    }

    private void i(boolean z) {
        this.a.d(z ? ":containsOwn" : ":contains");
        String strS = org.jsoup.parser.j.s(this.a.a('(', ')'));
        sr0.b.h(strS, ":contains(text) query must not be empty");
        if (z) {
            this.c.add(new d.m(strS));
        } else {
            this.c.add(new d.n(strS));
        }
    }

    private void j() {
        this.a.d(":containsData");
        String strS = org.jsoup.parser.j.s(this.a.a('(', ')'));
        sr0.b.h(strS, ":containsData(text) query must not be empty");
        this.c.add(new d.l(strS));
    }

    private void k(boolean z, boolean z2) {
        String strB = tr0.a.b(this.a.b(")"));
        Matcher matcher = f.matcher(strB);
        Matcher matcher2 = g.matcher(strB);
        int i = 2;
        int i2 = 1;
        if (!"odd".equals(strB)) {
            if ("even".equals(strB)) {
                i2 = 0;
            } else if (matcher.matches()) {
                int i3 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                i2 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i = i3;
            } else {
                if (!matcher2.matches()) {
                    throw new i.a("Could not parse nth-index '%s': unexpected format", strB);
                }
                i2 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i = 0;
            }
        }
        if (z2) {
            if (z) {
                this.c.add(new d.b0(i, i2));
                return;
            } else {
                this.c.add(new d.c0(i, i2));
                return;
            }
        }
        if (z) {
            this.c.add(new d.a0(i, i2));
        } else {
            this.c.add(new d.z(i, i2));
        }
    }

    private void l() {
        if (this.a.k("#")) {
            d();
            return;
        }
        if (this.a.k(".")) {
            c();
            return;
        }
        if (this.a.p() || this.a.l("*|")) {
            e();
            return;
        }
        if (this.a.l(EADetailsManagerImpl.OPENING_TOKEN)) {
            b();
            return;
        }
        if (this.a.k(Marker.ANY_MARKER)) {
            a();
            return;
        }
        if (this.a.k(":lt(")) {
            p();
            return;
        }
        if (this.a.k(":gt(")) {
            o();
            return;
        }
        if (this.a.k(":eq(")) {
            n();
            return;
        }
        if (this.a.l(":has(")) {
            m();
            return;
        }
        if (this.a.l(":contains(")) {
            i(false);
            return;
        }
        if (this.a.l(":containsOwn(")) {
            i(true);
            return;
        }
        if (this.a.l(":containsData(")) {
            j();
            return;
        }
        if (this.a.l(":matches(")) {
            q(false);
            return;
        }
        if (this.a.l(":matchesOwn(")) {
            q(true);
            return;
        }
        if (this.a.l(":not(")) {
            r();
            return;
        }
        if (this.a.k(":nth-child(")) {
            k(false, false);
            return;
        }
        if (this.a.k(":nth-last-child(")) {
            k(true, false);
            return;
        }
        if (this.a.k(":nth-of-type(")) {
            k(false, true);
            return;
        }
        if (this.a.k(":nth-last-of-type(")) {
            k(true, true);
            return;
        }
        if (this.a.k(":first-child")) {
            this.c.add(new d.v());
            return;
        }
        if (this.a.k(":last-child")) {
            this.c.add(new d.x());
            return;
        }
        if (this.a.k(":first-of-type")) {
            this.c.add(new d.w());
            return;
        }
        if (this.a.k(":last-of-type")) {
            this.c.add(new d.y());
            return;
        }
        if (this.a.k(":only-child")) {
            this.c.add(new d.d0());
            return;
        }
        if (this.a.k(":only-of-type")) {
            this.c.add(new d.e0());
            return;
        }
        if (this.a.k(":empty")) {
            this.c.add(new d.u());
        } else if (this.a.k(":root")) {
            this.c.add(new d.f0());
        } else {
            if (!this.a.k(":matchText")) {
                throw new i.a("Could not parse query '%s': unexpected token at '%s'", this.b, this.a.q());
            }
            this.c.add(new d.g0());
        }
    }

    private void m() {
        this.a.d(":has");
        String strA = this.a.a('(', ')');
        sr0.b.h(strA, ":has(el) subselect must not be empty");
        this.c.add(new j.a(t(strA)));
    }

    private void n() {
        this.c.add(new d.q(g()));
    }

    private void o() {
        this.c.add(new d.s(g()));
    }

    private void p() {
        this.c.add(new d.t(g()));
    }

    private void q(boolean z) {
        this.a.d(z ? ":matchesOwn" : ":matches");
        String strA = this.a.a('(', ')');
        sr0.b.h(strA, ":matches(regex) query must not be empty");
        if (z) {
            this.c.add(new d.i0(Pattern.compile(strA)));
        } else {
            this.c.add(new d.h0(Pattern.compile(strA)));
        }
    }

    private void r() {
        this.a.d(":not");
        String strA = this.a.a('(', ')');
        sr0.b.h(strA, ":not(selector) subselect must not be empty");
        this.c.add(new j.d(t(strA)));
    }

    public static d t(String str) {
        try {
            return new h(str).s();
        } catch (IllegalArgumentException e2) {
            throw new i.a(e2.getMessage(), new Object[0]);
        }
    }

    d s() {
        this.a.i();
        if (this.a.n(d)) {
            this.c.add(new j.g());
            f(this.a.c());
        } else {
            l();
        }
        while (!this.a.j()) {
            boolean zI = this.a.i();
            if (this.a.n(d)) {
                f(this.a.c());
            } else if (zI) {
                f(' ');
            } else {
                l();
            }
        }
        return this.c.size() == 1 ? this.c.get(0) : new b.a(this.c);
    }
}
