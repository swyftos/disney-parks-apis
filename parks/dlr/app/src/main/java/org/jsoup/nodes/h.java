package org.jsoup.nodes;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class h extends m {
    private static final List<m> g = Collections.EMPTY_LIST;
    private static final Pattern h = Pattern.compile("\\s+");
    private static final String i = org.jsoup.nodes.b.z("baseUri");
    private org.jsoup.parser.h c;
    private WeakReference<List<h>> d;
    List<m> e;
    private org.jsoup.nodes.b f;

    class a implements eq0.g {
        final /* synthetic */ StringBuilder a;

        a(StringBuilder sb) {
            this.a = sb;
        }

        @Override // eq0.g
        public void a(m mVar, int i) {
            if ((mVar instanceof h) && ((h) mVar).v0() && (mVar.v() instanceof p) && !p.a0(this.a)) {
                this.a.append(' ');
            }
        }

        @Override // eq0.g
        public void b(m mVar, int i) {
            if (mVar instanceof p) {
                h.Y(this.a, (p) mVar);
            } else if (mVar instanceof h) {
                h hVar = (h) mVar;
                if (this.a.length() > 0) {
                    if ((hVar.v0() || hVar.c.c().equals("br")) && !p.a0(this.a)) {
                        this.a.append(' ');
                    }
                }
            }
        }
    }

    private static final class b extends cq0.a<m> {
        private final h a;

        b(h hVar, int i) {
            super(i);
            this.a = hVar;
        }

        @Override // cq0.a
        public void a() {
            this.a.x();
        }
    }

    public h(org.jsoup.parser.h hVar, String str, org.jsoup.nodes.b bVar) {
        cq0.b.i(hVar);
        this.e = g;
        this.f = bVar;
        this.c = hVar;
        if (str != null) {
            P(str);
        }
    }

    private void A0(StringBuilder sb) {
        for (m mVar : this.e) {
            if (mVar instanceof p) {
                Y(sb, (p) mVar);
            } else if (mVar instanceof h) {
                Z((h) mVar, sb);
            }
        }
    }

    static boolean E0(m mVar) {
        if (mVar instanceof h) {
            h hVarE = (h) mVar;
            int i2 = 0;
            while (!hVarE.c.k()) {
                hVarE = hVarE.E();
                i2++;
                if (i2 >= 6 || hVarE == null) {
                }
            }
            return true;
        }
        return false;
    }

    private static String H0(h hVar, String str) {
        while (hVar != null) {
            if (hVar.s() && hVar.f.s(str)) {
                return hVar.f.p(str);
            }
            hVar = hVar.E();
        }
        return "";
    }

    private static void W(h hVar, eq0.c cVar) {
        h hVarE = hVar.E();
        if (hVarE == null || hVarE.L0().equals("#root")) {
            return;
        }
        cVar.add(hVarE);
        W(hVarE, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Y(StringBuilder sb, p pVar) {
        String strY = pVar.Y();
        if (E0(pVar.a) || (pVar instanceof c)) {
            sb.append(strY);
        } else {
            dq0.b.a(sb, strY, p.a0(sb));
        }
    }

    private static void Z(h hVar, StringBuilder sb) {
        if (!hVar.c.c().equals("br") || p.a0(sb)) {
            return;
        }
        sb.append(" ");
    }

    private List<h> e0() {
        List<h> list;
        WeakReference<List<h>> weakReference = this.d;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.e.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = this.e.get(i2);
            if (mVar instanceof h) {
                arrayList.add((h) mVar);
            }
        }
        this.d = new WeakReference<>(arrayList);
        return arrayList;
    }

    private static <E extends h> int u0(h hVar, List<E> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2) == hVar) {
                return i2;
            }
        }
        return 0;
    }

    private boolean w0(f.a aVar) {
        if (this.c.b()) {
            return true;
        }
        return (E() != null && E().K0().b()) || aVar.g();
    }

    private boolean x0(f.a aVar) {
        return (!K0().g() || K0().e() || !E().v0() || G() == null || aVar.g()) ? false : true;
    }

    @Override // org.jsoup.nodes.m
    void A(Appendable appendable, int i2, f.a aVar) throws IOException {
        if (aVar.j() && w0(aVar) && !x0(aVar) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            u(appendable, i2, aVar);
        }
        appendable.append('<').append(L0());
        org.jsoup.nodes.b bVar = this.f;
        if (bVar != null) {
            bVar.v(appendable, aVar);
        }
        if (!this.e.isEmpty() || !this.c.i()) {
            appendable.append('>');
        } else if (aVar.k() == f.a.EnumC0070a.html && this.c.e()) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    @Override // org.jsoup.nodes.m
    void B(Appendable appendable, int i2, f.a aVar) throws IOException {
        if (this.e.isEmpty() && this.c.i()) {
            return;
        }
        if (aVar.j() && !this.e.isEmpty() && (this.c.b() || (aVar.g() && (this.e.size() > 1 || (this.e.size() == 1 && !(this.e.get(0) instanceof p)))))) {
            u(appendable, i2, aVar);
        }
        appendable.append("</").append(L0()).append('>');
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public final h E() {
        return (h) this.a;
    }

    public eq0.c C0() {
        eq0.c cVar = new eq0.c();
        W(this, cVar);
        return cVar;
    }

    public h D0(String str) {
        cq0.b.i(str);
        b(0, (m[]) n.b(this).c(str, this, f()).toArray(new m[0]));
        return this;
    }

    public h F0() {
        List<h> listE0;
        int iU0;
        if (this.a != null && (iU0 = u0(this, (listE0 = E().e0()))) > 0) {
            return listE0.get(iU0 - 1);
        }
        return null;
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public h O() {
        return (h) super.O();
    }

    public h I0(String str) {
        return eq0.i.a(str, this);
    }

    public eq0.c J0() {
        if (this.a == null) {
            return new eq0.c(0);
        }
        List<h> listE0 = E().e0();
        eq0.c cVar = new eq0.c(listE0.size() - 1);
        for (h hVar : listE0) {
            if (hVar != this) {
                cVar.add(hVar);
            }
        }
        return cVar;
    }

    public org.jsoup.parser.h K0() {
        return this.c;
    }

    public String L0() {
        return this.c.c();
    }

    public String M0() {
        StringBuilder sbB = dq0.b.b();
        eq0.f.b(new a(sbB), this);
        return dq0.b.m(sbB).trim();
    }

    public List<p> N0() {
        ArrayList arrayList = new ArrayList();
        for (m mVar : this.e) {
            if (mVar instanceof p) {
                arrayList.add((p) mVar);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public h X(m mVar) {
        cq0.b.i(mVar);
        L(mVar);
        p();
        this.e.add(mVar);
        mVar.R(this.e.size() - 1);
        return this;
    }

    public h a0(String str, String str2) {
        super.d(str, str2);
        return this;
    }

    public h b0(m mVar) {
        return (h) super.g(mVar);
    }

    public h d0(int i2) {
        return e0().get(i2);
    }

    @Override // org.jsoup.nodes.m
    public org.jsoup.nodes.b e() {
        if (!s()) {
            this.f = new org.jsoup.nodes.b();
        }
        return this.f;
    }

    @Override // org.jsoup.nodes.m
    public String f() {
        return H0(this, i);
    }

    public eq0.c f0() {
        return new eq0.c(e0());
    }

    @Override // org.jsoup.nodes.m
    public h g0() {
        return (h) super.g0();
    }

    public String h0() {
        StringBuilder sbB = dq0.b.b();
        for (m mVar : this.e) {
            if (mVar instanceof e) {
                sbB.append(((e) mVar).Y());
            } else if (mVar instanceof d) {
                sbB.append(((d) mVar).Y());
            } else if (mVar instanceof h) {
                sbB.append(((h) mVar).h0());
            } else if (mVar instanceof c) {
                sbB.append(((c) mVar).Y());
            }
        }
        return dq0.b.m(sbB);
    }

    @Override // org.jsoup.nodes.m
    public int i() {
        return this.e.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public h l(m mVar) {
        h hVar = (h) super.l(mVar);
        org.jsoup.nodes.b bVar = this.f;
        hVar.f = bVar != null ? bVar.clone() : null;
        b bVar2 = new b(hVar, this.e.size());
        hVar.e = bVar2;
        bVar2.addAll(this.e);
        hVar.P(f());
        return hVar;
    }

    public int j0() {
        if (E() == null) {
            return 0;
        }
        return u0(this, E().e0());
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public h o() {
        this.e.clear();
        return this;
    }

    public eq0.c m0() {
        return eq0.a.a(new eq0.d.a(), this);
    }

    @Override // org.jsoup.nodes.m
    protected void n(String str) {
        e().C(i, str);
    }

    @Override // org.jsoup.nodes.m
    protected List<m> p() {
        if (this.e == g) {
            this.e = new b(this, 4);
        }
        return this.e;
    }

    public eq0.c p0(String str) {
        cq0.b.g(str);
        return eq0.a.a(new eq0.d.j0(dq0.a.b(str)), this);
    }

    public boolean q0(String str) {
        String str2;
        if (!s()) {
            return false;
        }
        String strR = this.f.r("class");
        int length = strR.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strR);
            }
            int i2 = 0;
            boolean z = false;
            int i3 = 0;
            while (i2 < length) {
                if (!Character.isWhitespace(strR.charAt(i2))) {
                    str2 = str;
                    if (!z) {
                        i3 = i2;
                        z = true;
                    }
                } else if (z) {
                    if (i2 - i3 == length2) {
                        str2 = str;
                        if (strR.regionMatches(true, i3, str2, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                    }
                    z = false;
                } else {
                    str2 = str;
                }
                i2++;
                str = str2;
            }
            String str3 = str;
            if (z && length - i3 == length2) {
                return strR.regionMatches(true, i3, str3, 0, length2);
            }
        }
        return false;
    }

    public <T extends Appendable> T r0(T t) {
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.e.get(i2).z(t);
        }
        return t;
    }

    @Override // org.jsoup.nodes.m
    protected boolean s() {
        return this.f != null;
    }

    public String s0() {
        StringBuilder sbB = dq0.b.b();
        r0(sbB);
        String strM = dq0.b.m(sbB);
        return n.a(this).j() ? strM.trim() : strM;
    }

    public String t0() {
        return s() ? this.f.r("id") : "";
    }

    public boolean v0() {
        return this.c.d();
    }

    @Override // org.jsoup.nodes.m
    public String w() {
        return this.c.c();
    }

    @Override // org.jsoup.nodes.m
    void x() {
        super.x();
        this.d = null;
    }

    public String y0() {
        return this.c.j();
    }

    public String z0() {
        StringBuilder sbB = dq0.b.b();
        A0(sbB);
        return dq0.b.m(sbB).trim();
    }

    public h(org.jsoup.parser.h hVar, String str) {
        this(hVar, str, null);
    }
}
