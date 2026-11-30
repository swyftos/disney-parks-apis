package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class l extends m {
    private static final List<m> d = Collections.EMPTY_LIST;
    Object c;

    l() {
    }

    private void b0() {
        if (t()) {
            return;
        }
        Object obj = this.c;
        b bVar = new b();
        this.c = bVar;
        if (obj != null) {
            bVar.H(x(), (String) obj);
        }
    }

    String Y() {
        return c(x());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public l n(m mVar) {
        l lVar = (l) super.n(mVar);
        if (t()) {
            lVar.c = ((b) this.c).clone();
        }
        return lVar;
    }

    @Override // org.jsoup.nodes.m
    public String a(String str) {
        b0();
        return super.a(str);
    }

    @Override // org.jsoup.nodes.m
    public String c(String str) {
        zp0.b.i(str);
        if (t()) {
            return super.c(str);
        }
        return str.equals(x()) ? (String) this.c : "";
    }

    @Override // org.jsoup.nodes.m
    public m d(String str, String str2) {
        if (!t() && str.equals(x())) {
            this.c = str2;
            return this;
        }
        b0();
        super.d(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.m
    public final b e() {
        b0();
        return (b) this.c;
    }

    @Override // org.jsoup.nodes.m
    public String g() {
        return u() ? H().g() : "";
    }

    @Override // org.jsoup.nodes.m
    public int k() {
        return 0;
    }

    @Override // org.jsoup.nodes.m
    protected void o(String str) {
    }

    @Override // org.jsoup.nodes.m
    public m p() {
        return this;
    }

    @Override // org.jsoup.nodes.m
    protected List<m> r() {
        return d;
    }

    @Override // org.jsoup.nodes.m
    public boolean s(String str) {
        b0();
        return super.s(str);
    }

    @Override // org.jsoup.nodes.m
    protected final boolean t() {
        return this.c instanceof b;
    }
}
