package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d extends l {
    public d(String str) {
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // org.jsoup.nodes.m
    void A(Appendable appendable, int i, f.a aVar) throws IOException {
        if (aVar.j()) {
            if (S() == 0) {
                m mVar = this.a;
                if ((mVar instanceof h) && ((h) mVar).K0().b()) {
                    u(appendable, i, aVar);
                } else if (aVar.g()) {
                    u(appendable, i, aVar);
                }
            } else if (aVar.g()) {
                u(appendable, i, aVar);
            }
        }
        appendable.append("<!--").append(Y()).append("-->");
    }

    @Override // org.jsoup.nodes.m
    void B(Appendable appendable, int i, f.a aVar) {
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public d g0() {
        return (d) super.g0();
    }

    public String Y() {
        return U();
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
        return "#comment";
    }
}
