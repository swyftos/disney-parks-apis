package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class p extends l {
    public p(String str) {
        this.c = str;
    }

    static boolean f0(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    @Override // org.jsoup.nodes.m
    void D(Appendable appendable, int i, f.a aVar) throws IOException {
        boolean zL = aVar.l();
        if (zL) {
            if (U() == 0) {
                m mVar = this.a;
                if ((mVar instanceof h) && ((h) mVar).N0().b() && !e0()) {
                    v(appendable, i, aVar);
                } else if (aVar.h() && V().size() > 0 && !e0()) {
                    v(appendable, i, aVar);
                }
            } else if (aVar.h()) {
                v(appendable, i, aVar);
            }
        }
        i.e(appendable, Y(), aVar, false, zL && !h.H0(this.a), zL && (this.a instanceof f));
    }

    @Override // org.jsoup.nodes.m
    void E(Appendable appendable, int i, f.a aVar) {
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ String a(String str) {
        return super.a(str);
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ String c(String str) {
        return super.c(str);
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public p m() {
        return (p) super.m();
    }

    public String d0() {
        return Y();
    }

    public boolean e0() {
        return aq0.b.f(Y());
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ String g() {
        return super.g();
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ int k() {
        return super.k();
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ m p() {
        return super.p();
    }

    @Override // org.jsoup.nodes.l, org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ boolean s(String str) {
        return super.s(str);
    }

    @Override // org.jsoup.nodes.m
    public String toString() {
        return z();
    }

    @Override // org.jsoup.nodes.m
    public String x() {
        return "#text";
    }
}
