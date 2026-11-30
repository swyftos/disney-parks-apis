package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class d extends l {
    public d(String str) {
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // org.jsoup.nodes.m
    void D(Appendable appendable, int i, f.a aVar) throws IOException {
        if (aVar.l()) {
            if (U() == 0) {
                m mVar = this.a;
                if ((mVar instanceof h) && ((h) mVar).N0().b()) {
                    v(appendable, i, aVar);
                } else if (aVar.h()) {
                    v(appendable, i, aVar);
                }
            } else if (aVar.h()) {
                v(appendable, i, aVar);
            }
        }
        appendable.append("<!--").append(d0()).append("-->");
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
    public d m() {
        return (d) super.m();
    }

    public String d0() {
        return Y();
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
        return "#comment";
    }
}
