package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class p extends l {
    public p(String str) {
        this.c = str;
    }

    static boolean a0(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    @Override // org.jsoup.nodes.m
    void A(Appendable appendable, int i, f.a aVar) throws IOException {
        boolean zJ = aVar.j();
        if (zJ) {
            if (S() == 0) {
                m mVar = this.a;
                if ((mVar instanceof h) && ((h) mVar).K0().b() && !Z()) {
                    u(appendable, i, aVar);
                } else if (aVar.g() && T().size() > 0 && !Z()) {
                    u(appendable, i, aVar);
                }
            } else if (aVar.g()) {
                u(appendable, i, aVar);
            }
        }
        i.e(appendable, U(), aVar, false, zJ && !h.E0(this.a), zJ && (this.a instanceof f));
    }

    @Override // org.jsoup.nodes.m
    void B(Appendable appendable, int i, f.a aVar) {
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public p g0() {
        return (p) super.g0();
    }

    public String Y() {
        return U();
    }

    public boolean Z() {
        return dq0.b.f(U());
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ String a(String str) {
        return super.a(str);
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ String c(String str) {
        return super.c(str);
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ String f() {
        return super.f();
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ int i() {
        return super.i();
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ m o() {
        return super.o();
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ boolean r(String str) {
        return super.r(str);
    }

    @Override // org.jsoup.nodes.m
    public String toString() {
        return y();
    }

    @Override // org.jsoup.nodes.m
    public String w() {
        return "#text";
    }
}
