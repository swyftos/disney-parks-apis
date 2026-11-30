package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.MessageBundle;
import org.jsoup.nodes.p;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b extends m {
    private c k;
    private c l;
    private boolean m;
    private org.jsoup.nodes.h n;
    private org.jsoup.nodes.k o;
    private org.jsoup.nodes.h p;
    private ArrayList<org.jsoup.nodes.h> q;
    private List<String> r;
    private i.g s;
    private boolean t;
    private boolean u;
    private boolean v;
    private String[] w = {null};
    static final String[] x = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    static final String[] y = {"ol", "ul"};
    static final String[] z = {"button"};
    static final String[] A = {"html", "table"};
    static final String[] B = {"optgroup", "option"};
    static final String[] C = {"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
    static final String[] D = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", ErrorBundle.DETAIL_ENTRY, "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", ErrorBundle.SUMMARY_ENTRY, "table", "tbody", "td", "textarea", "tfoot", "th", "thead", MessageBundle.TITLE_ENTRY, "tr", "ul", "wbr", "xmp"};

    private boolean K(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.w;
        strArr3[0] = str;
        return L(strArr3, strArr, strArr2);
    }

    private boolean L(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i > 100 ? size - 101 : 0;
        while (i >= i2) {
            String strY0 = this.e.get(i).y0();
            if (dq0.b.d(strY0, strArr)) {
                return true;
            }
            if (dq0.b.d(strY0, strArr2)) {
                return false;
            }
            if (strArr3 != null && dq0.b.d(strY0, strArr3)) {
                return false;
            }
            i--;
        }
        return false;
    }

    private void V(org.jsoup.nodes.m mVar) {
        org.jsoup.nodes.k kVar;
        if (this.e.isEmpty()) {
            this.d.X(mVar);
        } else if (Z()) {
            T(mVar);
        } else {
            a().X(mVar);
        }
        if (mVar instanceof org.jsoup.nodes.h) {
            org.jsoup.nodes.h hVar = (org.jsoup.nodes.h) mVar;
            if (!hVar.K0().f() || (kVar = this.o) == null) {
                return;
            }
            kVar.O0(hVar);
        }
    }

    private boolean Y(ArrayList<org.jsoup.nodes.h> arrayList, org.jsoup.nodes.h hVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == hVar) {
                return true;
            }
        }
        return false;
    }

    private boolean c0(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
        return hVar.y0().equals(hVar2.y0()) && hVar.e().equals(hVar2.e());
    }

    private void n(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar = this.e.get(size);
            if (dq0.b.c(hVar.y0(), strArr) || hVar.y0().equals("html")) {
                return;
            }
            this.e.remove(size);
        }
    }

    private void w0(ArrayList<org.jsoup.nodes.h> arrayList, org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
        int iLastIndexOf = arrayList.lastIndexOf(hVar);
        cq0.b.c(iLastIndexOf != -1);
        arrayList.set(iLastIndexOf, hVar2);
    }

    org.jsoup.nodes.h A(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar = this.e.get(size);
            if (hVar.y0().equals(str)) {
                return hVar;
            }
        }
        return null;
    }

    void A0(boolean z2) {
        this.u = z2;
    }

    org.jsoup.nodes.h B() {
        return this.n;
    }

    void B0(org.jsoup.nodes.h hVar) {
        this.n = hVar;
    }

    List<String> C() {
        return this.r;
    }

    c C0() {
        return this.k;
    }

    ArrayList<org.jsoup.nodes.h> D() {
        return this.e;
    }

    void D0(c cVar) {
        this.k = cVar;
    }

    boolean E(String str) {
        return H(str, z);
    }

    boolean F(String str) {
        return H(str, y);
    }

    boolean G(String str) {
        return H(str, null);
    }

    boolean H(String str, String[] strArr) {
        return K(str, x, strArr);
    }

    boolean I(String[] strArr) {
        return L(strArr, x, null);
    }

    boolean J(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            String strY0 = this.e.get(size).y0();
            if (strY0.equals(str)) {
                return true;
            }
            if (!dq0.b.d(strY0, B)) {
                return false;
            }
        }
        cq0.b.a("Should not be reachable");
        return false;
    }

    boolean M(String str) {
        return K(str, A, null);
    }

    org.jsoup.nodes.h N(i.h hVar) {
        org.jsoup.nodes.b bVar = hVar.j;
        if (bVar != null && !bVar.isEmpty() && hVar.j.o(this.h) > 0) {
            c("Duplicate attribute");
        }
        if (!hVar.z()) {
            org.jsoup.nodes.h hVar2 = new org.jsoup.nodes.h(h.p(hVar.A(), this.h), null, this.h.b(hVar.j));
            O(hVar2);
            return hVar2;
        }
        org.jsoup.nodes.h hVarR = R(hVar);
        this.e.add(hVarR);
        this.c.v(l.Data);
        this.c.l(this.s.m().B(hVarR.L0()));
        return hVarR;
    }

    void O(org.jsoup.nodes.h hVar) {
        V(hVar);
        this.e.add(hVar);
    }

    void P(i.c cVar) {
        org.jsoup.nodes.m eVar;
        org.jsoup.nodes.h hVarA = a();
        if (hVarA == null) {
            hVarA = this.d;
        }
        String strY0 = hVarA.y0();
        String strQ = cVar.q();
        if (cVar.f()) {
            eVar = new org.jsoup.nodes.c(strQ);
        } else {
            eVar = (strY0.equals("script") || strY0.equals("style")) ? new org.jsoup.nodes.e(strQ) : new p(strQ);
        }
        hVarA.X(eVar);
    }

    void Q(i.d dVar) {
        V(new org.jsoup.nodes.d(dVar.s()));
    }

    org.jsoup.nodes.h R(i.h hVar) {
        h hVarP = h.p(hVar.A(), this.h);
        org.jsoup.nodes.h hVar2 = new org.jsoup.nodes.h(hVarP, null, this.h.b(hVar.j));
        V(hVar2);
        if (hVar.z()) {
            if (!hVarP.h()) {
                hVarP.n();
            } else if (!hVarP.e()) {
                this.c.r("Tag cannot be self closing; not a void tag");
                return hVar2;
            }
        }
        return hVar2;
    }

    org.jsoup.nodes.k S(i.h hVar, boolean z2) {
        org.jsoup.nodes.k kVar = new org.jsoup.nodes.k(h.p(hVar.A(), this.h), null, this.h.b(hVar.j));
        z0(kVar);
        V(kVar);
        if (z2) {
            this.e.add(kVar);
        }
        return kVar;
    }

    void T(org.jsoup.nodes.m mVar) {
        org.jsoup.nodes.h hVarL;
        org.jsoup.nodes.h hVarA = A("table");
        boolean z2 = false;
        if (hVarA == null) {
            hVarL = this.e.get(0);
        } else if (hVarA.E() != null) {
            hVarL = hVarA.E();
            z2 = true;
        } else {
            hVarL = l(hVarA);
        }
        if (!z2) {
            hVarL.X(mVar);
        } else {
            cq0.b.i(hVarA);
            hVarA.b0(mVar);
        }
    }

    void U() {
        this.q.add(null);
    }

    void W(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
        int iLastIndexOf = this.e.lastIndexOf(hVar);
        cq0.b.c(iLastIndexOf != -1);
        this.e.add(iLastIndexOf + 1, hVar2);
    }

    org.jsoup.nodes.h X(String str) {
        org.jsoup.nodes.h hVar = new org.jsoup.nodes.h(h.p(str, this.h), null);
        O(hVar);
        return hVar;
    }

    boolean Z() {
        return this.u;
    }

    boolean a0() {
        return this.v;
    }

    @Override // org.jsoup.parser.m
    f b() {
        return f.c;
    }

    boolean b0(org.jsoup.nodes.h hVar) {
        return Y(this.q, hVar);
    }

    @Override // org.jsoup.parser.m
    protected void d(Reader reader, String str, g gVar) {
        super.d(reader, str, gVar);
        this.k = c.Initial;
        this.l = null;
        this.m = false;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = new ArrayList<>();
        this.r = new ArrayList();
        this.s = new i.g();
        this.t = true;
        this.u = false;
        this.v = false;
    }

    boolean d0(org.jsoup.nodes.h hVar) {
        return dq0.b.d(hVar.y0(), D);
    }

    org.jsoup.nodes.h e0() {
        if (this.q.size() <= 0) {
            return null;
        }
        ArrayList<org.jsoup.nodes.h> arrayList = this.q;
        return arrayList.get(arrayList.size() - 1);
    }

    @Override // org.jsoup.parser.m
    List<org.jsoup.nodes.m> f(String str, org.jsoup.nodes.h hVar, String str2, g gVar) {
        org.jsoup.nodes.h hVar2;
        this.k = c.Initial;
        d(new StringReader(str), str2, gVar);
        this.p = hVar;
        this.v = true;
        if (hVar != null) {
            if (hVar.C() != null) {
                this.d.T0(hVar.C().S0());
            }
            String strY0 = hVar.y0();
            if (dq0.b.c(strY0, MessageBundle.TITLE_ENTRY, "textarea")) {
                this.c.v(l.Rcdata);
            } else if (dq0.b.c(strY0, "iframe", "noembed", "noframes", "style", "xmp")) {
                this.c.v(l.Rawtext);
            } else if (strY0.equals("script")) {
                this.c.v(l.ScriptData);
            } else if (!strY0.equals("noscript") && strY0.equals("plaintext")) {
                this.c.v(l.Data);
            } else {
                this.c.v(l.Data);
            }
            hVar2 = new org.jsoup.nodes.h(h.p("html", this.h), str2);
            this.d.X(hVar2);
            this.e.add(hVar2);
            y0();
            eq0.c cVarC0 = hVar.C0();
            cVarC0.add(0, hVar);
            for (org.jsoup.nodes.h hVar3 : cVarC0) {
                if (hVar3 instanceof org.jsoup.nodes.k) {
                    this.o = (org.jsoup.nodes.k) hVar3;
                    break;
                }
            }
        } else {
            hVar2 = null;
        }
        k();
        return hVar != null ? hVar2.j() : this.d.j();
    }

    void f0() {
        this.l = this.k;
    }

    @Override // org.jsoup.parser.m
    protected boolean g(i iVar) {
        this.g = iVar;
        return this.k.process(iVar, this);
    }

    void g0(org.jsoup.nodes.h hVar) {
        if (this.m) {
            return;
        }
        String strA = hVar.a("href");
        if (strA.length() != 0) {
            this.f = strA;
            this.m = true;
            this.d.P(strA);
        }
    }

    void h0() {
        this.r = new ArrayList();
    }

    boolean i0(org.jsoup.nodes.h hVar) {
        return Y(this.e, hVar);
    }

    @Override // org.jsoup.parser.m
    public /* bridge */ /* synthetic */ boolean j(String str, org.jsoup.nodes.b bVar) {
        return super.j(str, bVar);
    }

    c j0() {
        return this.l;
    }

    org.jsoup.nodes.h k0() {
        return this.e.remove(this.e.size() - 1);
    }

    org.jsoup.nodes.h l(org.jsoup.nodes.h hVar) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == hVar) {
                return this.e.get(size - 1);
            }
        }
        return null;
    }

    void l0(String str) {
        for (int size = this.e.size() - 1; size >= 0 && !this.e.get(size).y0().equals(str); size--) {
            this.e.remove(size);
        }
    }

    void m() {
        while (!this.q.isEmpty() && u0() != null) {
        }
    }

    org.jsoup.nodes.h m0(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar = this.e.get(size);
            this.e.remove(size);
            if (hVar.y0().equals(str)) {
                return hVar;
            }
        }
        return null;
    }

    void n0(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar = this.e.get(size);
            this.e.remove(size);
            if (dq0.b.d(hVar.y0(), strArr)) {
                return;
            }
        }
    }

    void o() {
        n("tbody", "tfoot", "thead", "template");
    }

    boolean o0(i iVar, c cVar) {
        this.g = iVar;
        return cVar.process(iVar, this);
    }

    void p() {
        n("table");
    }

    void p0(org.jsoup.nodes.h hVar) {
        this.e.add(hVar);
    }

    void q() {
        n("tr", "template");
    }

    void q0(org.jsoup.nodes.h hVar) {
        int i = 0;
        for (int size = this.q.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar2 = this.q.get(size);
            if (hVar2 == null) {
                break;
            }
            if (c0(hVar, hVar2)) {
                i++;
            }
            if (i == 3) {
                this.q.remove(size);
                break;
            }
        }
        this.q.add(hVar);
    }

    void r(c cVar) {
        if (this.a.a().a()) {
            this.a.a().add(new d(this.b.H(), "Unexpected token [%s] when in state [%s]", this.g.o(), cVar));
        }
    }

    void r0() {
        org.jsoup.nodes.h hVarE0 = e0();
        if (hVarE0 == null || i0(hVarE0)) {
            return;
        }
        boolean z2 = true;
        int size = this.q.size() - 1;
        int i = size;
        while (i != 0) {
            i--;
            hVarE0 = this.q.get(i);
            if (hVarE0 == null || i0(hVarE0)) {
                z2 = false;
                break;
            }
        }
        while (true) {
            if (!z2) {
                i++;
                hVarE0 = this.q.get(i);
            }
            cq0.b.i(hVarE0);
            org.jsoup.nodes.h hVarX = X(hVarE0.y0());
            hVarX.e().g(hVarE0.e());
            this.q.set(i, hVarX);
            if (i == size) {
                return;
            } else {
                z2 = false;
            }
        }
    }

    void s(boolean z2) {
        this.t = z2;
    }

    void s0(org.jsoup.nodes.h hVar) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            if (this.q.get(size) == hVar) {
                this.q.remove(size);
                return;
            }
        }
    }

    boolean t() {
        return this.t;
    }

    boolean t0(org.jsoup.nodes.h hVar) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == hVar) {
                this.e.remove(size);
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.g + ", state=" + this.k + ", currentElement=" + a() + '}';
    }

    void u() {
        v(null);
    }

    org.jsoup.nodes.h u0() {
        int size = this.q.size();
        if (size > 0) {
            return this.q.remove(size - 1);
        }
        return null;
    }

    void v(String str) {
        while (str != null && !a().y0().equals(str) && dq0.b.d(a().y0(), C)) {
            k0();
        }
    }

    void v0(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
        w0(this.q, hVar, hVar2);
    }

    org.jsoup.nodes.h w(String str) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar = this.q.get(size);
            if (hVar == null) {
                return null;
            }
            if (hVar.y0().equals(str)) {
                return hVar;
            }
        }
        return null;
    }

    String x() {
        return this.f;
    }

    void x0(org.jsoup.nodes.h hVar, org.jsoup.nodes.h hVar2) {
        w0(this.e, hVar, hVar2);
    }

    org.jsoup.nodes.f y() {
        return this.d;
    }

    void y0() {
        boolean z2 = false;
        for (int size = this.e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.h hVar = this.e.get(size);
            if (size == 0) {
                hVar = this.p;
                z2 = true;
            }
            String strY0 = hVar.y0();
            if ("select".equals(strY0)) {
                D0(c.InSelect);
                return;
            }
            if ("td".equals(strY0) || ("th".equals(strY0) && !z2)) {
                D0(c.InCell);
                return;
            }
            if ("tr".equals(strY0)) {
                D0(c.InRow);
                return;
            }
            if ("tbody".equals(strY0) || "thead".equals(strY0) || "tfoot".equals(strY0)) {
                D0(c.InTableBody);
                return;
            }
            if ("caption".equals(strY0)) {
                D0(c.InCaption);
                return;
            }
            if ("colgroup".equals(strY0)) {
                D0(c.InColumnGroup);
                return;
            }
            if ("table".equals(strY0)) {
                D0(c.InTable);
                return;
            }
            if ("head".equals(strY0)) {
                D0(c.InBody);
                return;
            }
            if ("body".equals(strY0)) {
                D0(c.InBody);
                return;
            }
            if ("frameset".equals(strY0)) {
                D0(c.InFrameset);
                return;
            } else if ("html".equals(strY0)) {
                D0(c.BeforeHead);
                return;
            } else {
                if (z2) {
                    D0(c.InBody);
                    return;
                }
            }
        }
    }

    org.jsoup.nodes.k z() {
        return this.o;
    }

    void z0(org.jsoup.nodes.k kVar) {
        this.o = kVar;
    }
}
