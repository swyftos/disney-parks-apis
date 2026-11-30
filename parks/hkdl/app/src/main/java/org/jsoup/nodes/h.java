package org.jsoup.nodes;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class h extends m {
    private static final List<m> g = Collections.EMPTY_LIST;
    private static final Pattern h = Pattern.compile("\\s+");
    private static final String i = org.jsoup.nodes.b.D("baseUri");
    private org.jsoup.parser.h c;
    private WeakReference<List<h>> d;
    List<m> e;
    private org.jsoup.nodes.b f;

    class a implements bq0.g {
        final /* synthetic */ StringBuilder a;

        a(StringBuilder sb) {
            this.a = sb;
        }

        @Override // bq0.g
        public void a(m mVar, int i) {
            if ((mVar instanceof h) && ((h) mVar).y0() && (mVar.w() instanceof p) && !p.f0(this.a)) {
                this.a.append(' ');
            }
        }

        @Override // bq0.g
        public void b(m mVar, int i) {
            if (mVar instanceof p) {
                h.d0(this.a, (p) mVar);
            } else if (mVar instanceof h) {
                h hVar = (h) mVar;
                if (this.a.length() > 0) {
                    if ((hVar.y0() || hVar.c.c().equals("br")) && !p.f0(this.a)) {
                        this.a.append(' ');
                    }
                }
            }
        }
    }

    private static final class b extends zp0.a<m> {
        private final h a;

        b(h hVar, int i) {
            super(i);
            this.a = hVar;
        }

        @Override // zp0.a
        public void a() {
            this.a.y();
        }
    }

    public h(org.jsoup.parser.h hVar, String str, org.jsoup.nodes.b bVar) {
        zp0.b.i(hVar);
        this.e = g;
        this.f = bVar;
        this.c = hVar;
        if (str != null) {
            R(str);
        }
    }

    private boolean A0(f.a aVar) {
        return (!N0().h() || N0().e() || !H().y0() || J() == null || aVar.h()) ? false : true;
    }

    private void D0(StringBuilder sb) {
        for (m mVar : this.e) {
            if (mVar instanceof p) {
                d0(sb, (p) mVar);
            } else if (mVar instanceof h) {
                e0((h) mVar, sb);
            }
        }
    }

    static boolean H0(m mVar) {
        if (mVar instanceof h) {
            h hVarH = (h) mVar;
            int i2 = 0;
            while (!hVarH.c.m()) {
                hVarH = hVarH.H();
                i2++;
                if (i2 >= 6 || hVarH == null) {
                }
            }
            return true;
        }
        return false;
    }

    private static String K0(h hVar, String str) {
        while (hVar != null) {
            if (hVar.t() && hVar.f.u(str)) {
                return hVar.f.r(str);
            }
            hVar = hVar.H();
        }
        return "";
    }

    private static void b0(h hVar, bq0.c cVar) {
        h hVarH = hVar.H();
        if (hVarH == null || hVarH.O0().equals("#root")) {
            return;
        }
        cVar.add(hVarH);
        b0(hVarH, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d0(StringBuilder sb, p pVar) {
        String strD0 = pVar.d0();
        if (H0(pVar.a) || (pVar instanceof c)) {
            sb.append(strD0);
        } else {
            aq0.b.a(sb, strD0, p.f0(sb));
        }
    }

    private static void e0(h hVar, StringBuilder sb) {
        if (!hVar.c.c().equals("br") || p.f0(sb)) {
            return;
        }
        sb.append(" ");
    }

    private List<h> i0() {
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

    private static <E extends h> int x0(h hVar, List<E> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2) == hVar) {
                return i2;
            }
        }
        return 0;
    }

    private boolean z0(f.a aVar) {
        if (this.c.b()) {
            return true;
        }
        return (H() != null && H().N0().b()) || aVar.h();
    }

    public String B0() {
        return this.c.l();
    }

    public String C0() {
        StringBuilder sbB = aq0.b.b();
        D0(sbB);
        return aq0.b.m(sbB).trim();
    }

    @Override // org.jsoup.nodes.m
    void D(Appendable appendable, int i2, f.a aVar) throws IOException {
        if (aVar.l() && z0(aVar) && !A0(aVar) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            v(appendable, i2, aVar);
        }
        appendable.append(Typography.less).append(O0());
        org.jsoup.nodes.b bVar = this.f;
        if (bVar != null) {
            bVar.x(appendable, aVar);
        }
        if (!this.e.isEmpty() || !this.c.k()) {
            appendable.append(Typography.greater);
        } else if (aVar.m() == f.a.EnumC0087a.html && this.c.e()) {
            appendable.append(Typography.greater);
        } else {
            appendable.append(" />");
        }
    }

    @Override // org.jsoup.nodes.m
    void E(Appendable appendable, int i2, f.a aVar) throws IOException {
        if (this.e.isEmpty() && this.c.k()) {
            return;
        }
        if (aVar.l() && !this.e.isEmpty() && (this.c.b() || (aVar.h() && (this.e.size() > 1 || (this.e.size() == 1 && !(this.e.get(0) instanceof p)))))) {
            v(appendable, i2, aVar);
        }
        appendable.append("</").append(O0()).append(Typography.greater);
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final h H() {
        return (h) this.a;
    }

    public bq0.c F0() {
        bq0.c cVar = new bq0.c();
        b0(this, cVar);
        return cVar;
    }

    public h G0(String str) {
        zp0.b.i(str);
        b(0, (m[]) n.b(this).c(str, this, g()).toArray(new m[0]));
        return this;
    }

    public h I0() {
        List<h> listI0;
        int iX0;
        if (this.a != null && (iX0 = x0(this, (listI0 = H().i0()))) > 0) {
            return listI0.get(iX0 - 1);
        }
        return null;
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public h Q() {
        return (h) super.Q();
    }

    public h L0(String str) {
        return bq0.i.a(str, this);
    }

    public bq0.c M0() {
        if (this.a == null) {
            return new bq0.c(0);
        }
        List<h> listI0 = H().i0();
        bq0.c cVar = new bq0.c(listI0.size() - 1);
        for (h hVar : listI0) {
            if (hVar != this) {
                cVar.add(hVar);
            }
        }
        return cVar;
    }

    public org.jsoup.parser.h N0() {
        return this.c;
    }

    public String O0() {
        return this.c.c();
    }

    public String P0() {
        StringBuilder sbB = aq0.b.b();
        bq0.f.b(new a(sbB), this);
        return aq0.b.m(sbB).trim();
    }

    public List<p> Q0() {
        ArrayList arrayList = new ArrayList();
        for (m mVar : this.e) {
            if (mVar instanceof p) {
                arrayList.add((p) mVar);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public h c0(m mVar) {
        zp0.b.i(mVar);
        N(mVar);
        r();
        this.e.add(mVar);
        mVar.T(this.e.size() - 1);
        return this;
    }

    @Override // org.jsoup.nodes.m
    public org.jsoup.nodes.b e() {
        if (!t()) {
            this.f = new org.jsoup.nodes.b();
        }
        return this.f;
    }

    public h f0(String str, String str2) {
        super.d(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.m
    public String g() {
        return K0(this, i);
    }

    public h g0(m mVar) {
        return (h) super.h(mVar);
    }

    public h h0(int i2) {
        return i0().get(i2);
    }

    @Override // org.jsoup.nodes.m
    public int k() {
        return this.e.size();
    }

    public bq0.c k0() {
        return new bq0.c(i0());
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public h m() {
        return (h) super.m();
    }

    public String n0() {
        StringBuilder sbB = aq0.b.b();
        for (m mVar : this.e) {
            if (mVar instanceof e) {
                sbB.append(((e) mVar).d0());
            } else if (mVar instanceof d) {
                sbB.append(((d) mVar).d0());
            } else if (mVar instanceof h) {
                sbB.append(((h) mVar).n0());
            } else if (mVar instanceof c) {
                sbB.append(((c) mVar).d0());
            }
        }
        return aq0.b.m(sbB);
    }

    @Override // org.jsoup.nodes.m
    protected void o(String str) {
        e().H(i, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public h n(m mVar) {
        h hVar = (h) super.n(mVar);
        org.jsoup.nodes.b bVar = this.f;
        hVar.f = bVar != null ? bVar.clone() : null;
        b bVar2 = new b(hVar, this.e.size());
        hVar.e = bVar2;
        bVar2.addAll(this.e);
        hVar.R(g());
        return hVar;
    }

    public int p0() {
        if (H() == null) {
            return 0;
        }
        return x0(this, H().i0());
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public h p() {
        this.e.clear();
        return this;
    }

    @Override // org.jsoup.nodes.m
    protected List<m> r() {
        if (this.e == g) {
            this.e = new b(this, 4);
        }
        return this.e;
    }

    public bq0.c r0() {
        return bq0.a.a(new bq0.d.a(), this);
    }

    public bq0.c s0(String str) {
        zp0.b.g(str);
        return bq0.a.a(new bq0.d.j0(aq0.a.b(str)), this);
    }

    @Override // org.jsoup.nodes.m
    protected boolean t() {
        return this.f != null;
    }

    public boolean t0(String str) {
        String str2;
        if (!t()) {
            return false;
        }
        String strT = this.f.t("class");
        int length = strT.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strT);
            }
            int i2 = 0;
            boolean z = false;
            int i3 = 0;
            while (i2 < length) {
                if (!Character.isWhitespace(strT.charAt(i2))) {
                    str2 = str;
                    if (!z) {
                        i3 = i2;
                        z = true;
                    }
                } else if (z) {
                    if (i2 - i3 == length2) {
                        str2 = str;
                        if (strT.regionMatches(true, i3, str2, 0, length2)) {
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
                return strT.regionMatches(true, i3, str3, 0, length2);
            }
        }
        return false;
    }

    public <T extends Appendable> T u0(T t) {
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.e.get(i2).C(t);
        }
        return t;
    }

    public String v0() {
        StringBuilder sbB = aq0.b.b();
        u0(sbB);
        String strM = aq0.b.m(sbB);
        return n.a(this).l() ? strM.trim() : strM;
    }

    public String w0() {
        return t() ? this.f.t("id") : "";
    }

    @Override // org.jsoup.nodes.m
    public String x() {
        return this.c.c();
    }

    @Override // org.jsoup.nodes.m
    void y() {
        super.y();
        this.d = null;
    }

    public boolean y0() {
        return this.c.d();
    }

    public h(org.jsoup.parser.h hVar, String str) {
        this(hVar, str, null);
    }
}
