package org.jsoup.nodes;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class h extends m {
    private static final List<m> g = Collections.EMPTY_LIST;
    private static final Pattern h = Pattern.compile("\\s+");
    private static final String i = org.jsoup.nodes.b.z("baseUri");
    private org.jsoup.parser.h c;
    private WeakReference<List<h>> d;
    List<m> e;
    private org.jsoup.nodes.b f;

    class a implements ur0.g {
        final /* synthetic */ StringBuilder a;

        a(StringBuilder sb) {
            this.a = sb;
        }

        @Override // ur0.g
        public void a(m mVar, int i) {
            if ((mVar instanceof h) && ((h) mVar).r0() && (mVar.v() instanceof p) && !p.a0(this.a)) {
                this.a.append(' ');
            }
        }

        @Override // ur0.g
        public void b(m mVar, int i) {
            if (mVar instanceof p) {
                h.Y(this.a, (p) mVar);
            } else if (mVar instanceof h) {
                h hVar = (h) mVar;
                if (this.a.length() > 0) {
                    if ((hVar.r0() || hVar.c.c().equals("br")) && !p.a0(this.a)) {
                        this.a.append(' ');
                    }
                }
            }
        }
    }

    private static final class b extends sr0.a<m> {
        private final h a;

        b(h hVar, int i) {
            super(i);
            this.a = hVar;
        }

        @Override // sr0.a
        public void a() {
            this.a.x();
        }
    }

    public h(org.jsoup.parser.h hVar, String str, org.jsoup.nodes.b bVar) {
        sr0.b.i(hVar);
        this.e = g;
        this.f = bVar;
        this.c = hVar;
        if (str != null) {
            P(str);
        }
    }

    static boolean A0(m mVar) {
        if (mVar instanceof h) {
            h hVarD = (h) mVar;
            int i2 = 0;
            while (!hVarD.c.k()) {
                hVarD = hVarD.D();
                i2++;
                if (i2 >= 6 || hVarD == null) {
                }
            }
            return true;
        }
        return false;
    }

    private static String D0(h hVar, String str) {
        while (hVar != null) {
            if (hVar.s() && hVar.f.t(str)) {
                return hVar.f.r(str);
            }
            hVar = hVar.D();
        }
        return "";
    }

    private static void W(h hVar, ur0.c cVar) {
        h hVarD = hVar.D();
        if (hVarD == null || hVarD.H0().equals("#root")) {
            return;
        }
        cVar.add(hVarD);
        W(hVarD, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Y(StringBuilder sb, p pVar) {
        String strY = pVar.Y();
        if (A0(pVar.a) || (pVar instanceof c)) {
            sb.append(strY);
        } else {
            tr0.b.a(sb, strY, p.a0(sb));
        }
    }

    private static void Z(h hVar, StringBuilder sb) {
        if (!hVar.c.c().equals("br") || p.a0(sb)) {
            return;
        }
        sb.append(EADetailsManagerImpl.NAME_SPACER);
    }

    private List<h> d0() {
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

    private static <E extends h> int q0(h hVar, List<E> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2) == hVar) {
                return i2;
            }
        }
        return 0;
    }

    private boolean s0(f.a aVar) {
        if (this.c.b()) {
            return true;
        }
        return (D() != null && D().G0().b()) || aVar.g();
    }

    private boolean t0(f.a aVar) {
        return (!G0().g() || G0().e() || !D().r0() || F() == null || aVar.g()) ? false : true;
    }

    private void w0(StringBuilder sb) {
        for (m mVar : this.e) {
            if (mVar instanceof p) {
                Y(sb, (p) mVar);
            } else if (mVar instanceof h) {
                Z((h) mVar, sb);
            }
        }
    }

    @Override // org.jsoup.nodes.m
    void A(Appendable appendable, int i2, f.a aVar) throws IOException {
        if (aVar.j() && s0(aVar) && !t0(aVar) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            u(appendable, i2, aVar);
        }
        appendable.append('<').append(H0());
        org.jsoup.nodes.b bVar = this.f;
        if (bVar != null) {
            bVar.w(appendable, aVar);
        }
        if (!this.e.isEmpty() || !this.c.i()) {
            appendable.append('>');
        } else if (aVar.k() == f.a.EnumC0030a.html && this.c.e()) {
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
        appendable.append("</").append(H0()).append('>');
    }

    public h B0() {
        List<h> listD0;
        int iQ0;
        if (this.a != null && (iQ0 = q0(this, (listD0 = D().d0()))) > 0) {
            return listD0.get(iQ0 - 1);
        }
        return null;
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public h O() {
        return (h) super.O();
    }

    public h E0(String str) {
        return ur0.i.a(str, this);
    }

    public ur0.c F0() {
        if (this.a == null) {
            return new ur0.c(0);
        }
        List<h> listD0 = D().d0();
        ur0.c cVar = new ur0.c(listD0.size() - 1);
        for (h hVar : listD0) {
            if (hVar != this) {
                cVar.add(hVar);
            }
        }
        return cVar;
    }

    public org.jsoup.parser.h G0() {
        return this.c;
    }

    public String H0() {
        return this.c.c();
    }

    public String I0() {
        StringBuilder sbB = tr0.b.b();
        ur0.f.b(new a(sbB), this);
        return tr0.b.m(sbB).trim();
    }

    public List<p> J0() {
        ArrayList arrayList = new ArrayList();
        for (m mVar : this.e) {
            if (mVar instanceof p) {
                arrayList.add((p) mVar);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public h X(m mVar) {
        sr0.b.i(mVar);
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

    public h c0(int i2) {
        return d0().get(i2);
    }

    @Override // org.jsoup.nodes.m
    public org.jsoup.nodes.b e() {
        if (!s()) {
            this.f = new org.jsoup.nodes.b();
        }
        return this.f;
    }

    public ur0.c e0() {
        return new ur0.c(d0());
    }

    @Override // org.jsoup.nodes.m
    public String f() {
        return D0(this, i);
    }

    @Override // org.jsoup.nodes.m
    public h f0() {
        return (h) super.f0();
    }

    public String g0() {
        StringBuilder sbB = tr0.b.b();
        for (m mVar : this.e) {
            if (mVar instanceof e) {
                sbB.append(((e) mVar).Y());
            } else if (mVar instanceof d) {
                sbB.append(((d) mVar).Y());
            } else if (mVar instanceof h) {
                sbB.append(((h) mVar).g0());
            } else if (mVar instanceof c) {
                sbB.append(((c) mVar).Y());
            }
        }
        return tr0.b.m(sbB);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public h m(m mVar) {
        h hVar = (h) super.m(mVar);
        org.jsoup.nodes.b bVar = this.f;
        hVar.f = bVar != null ? bVar.clone() : null;
        b bVar2 = new b(hVar, this.e.size());
        hVar.e = bVar2;
        bVar2.addAll(this.e);
        hVar.P(f());
        return hVar;
    }

    @Override // org.jsoup.nodes.m
    public int i() {
        return this.e.size();
    }

    public int i0() {
        if (D() == null) {
            return 0;
        }
        return q0(this, D().d0());
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public h o() {
        this.e.clear();
        return this;
    }

    public ur0.c k0() {
        return ur0.a.a(new ur0.d.a(), this);
    }

    public ur0.c l0(String str) {
        sr0.b.g(str);
        return ur0.a.a(new ur0.d.j0(tr0.a.b(str)), this);
    }

    public boolean m0(String str) {
        String str2;
        if (!s()) {
            return false;
        }
        String strS = this.f.s("class");
        int length = strS.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strS);
            }
            int i2 = 0;
            boolean z = false;
            int i3 = 0;
            while (i2 < length) {
                if (!Character.isWhitespace(strS.charAt(i2))) {
                    str2 = str;
                    if (!z) {
                        i3 = i2;
                        z = true;
                    }
                } else if (z) {
                    if (i2 - i3 == length2) {
                        str2 = str;
                        if (strS.regionMatches(true, i3, str2, 0, length2)) {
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
                return strS.regionMatches(true, i3, str3, 0, length2);
            }
        }
        return false;
    }

    @Override // org.jsoup.nodes.m
    protected void n(String str) {
        e().C(i, str);
    }

    public <T extends Appendable> T n0(T t) {
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.e.get(i2).z(t);
        }
        return t;
    }

    public String o0() {
        StringBuilder sbB = tr0.b.b();
        n0(sbB);
        String strM = tr0.b.m(sbB);
        return n.a(this).j() ? strM.trim() : strM;
    }

    @Override // org.jsoup.nodes.m
    protected List<m> p() {
        if (this.e == g) {
            this.e = new b(this, 4);
        }
        return this.e;
    }

    public String p0() {
        return s() ? this.f.s("id") : "";
    }

    public boolean r0() {
        return this.c.d();
    }

    @Override // org.jsoup.nodes.m
    protected boolean s() {
        return this.f != null;
    }

    public String u0() {
        return this.c.j();
    }

    public String v0() {
        StringBuilder sbB = tr0.b.b();
        w0(sbB);
        return tr0.b.m(sbB).trim();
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

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final h D() {
        return (h) this.a;
    }

    public ur0.c y0() {
        ur0.c cVar = new ur0.c();
        W(this, cVar);
        return cVar;
    }

    public h z0(String str) {
        sr0.b.i(str);
        b(0, (m[]) n.b(this).c(str, this, f()).toArray(new m[0]));
        return this;
    }

    public h(org.jsoup.parser.h hVar, String str) {
        this(hVar, str, null);
    }
}
