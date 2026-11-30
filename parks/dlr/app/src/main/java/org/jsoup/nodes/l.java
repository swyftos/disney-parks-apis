package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
abstract class l extends m {
    private static final List<m> d = Collections.EMPTY_LIST;
    Object c;

    l() {
    }

    private void W() {
        if (s()) {
            return;
        }
        Object obj = this.c;
        b bVar = new b();
        this.c = bVar;
        if (obj != null) {
            bVar.C(w(), (String) obj);
        }
    }

    String U() {
        return c(w());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public l l(m mVar) {
        l lVar = (l) super.l(mVar);
        if (s()) {
            lVar.c = ((b) this.c).clone();
        }
        return lVar;
    }

    @Override // org.jsoup.nodes.m
    public String a(String str) {
        W();
        return super.a(str);
    }

    @Override // org.jsoup.nodes.m
    public String c(String str) {
        cq0.b.i(str);
        if (s()) {
            return super.c(str);
        }
        return str.equals(w()) ? (String) this.c : "";
    }

    @Override // org.jsoup.nodes.m
    public m d(String str, String str2) {
        if (!s() && str.equals(w())) {
            this.c = str2;
            return this;
        }
        W();
        super.d(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.m
    public final b e() {
        W();
        return (b) this.c;
    }

    @Override // org.jsoup.nodes.m
    public String f() {
        return t() ? E().f() : "";
    }

    @Override // org.jsoup.nodes.m
    public int i() {
        return 0;
    }

    @Override // org.jsoup.nodes.m
    protected void n(String str) {
    }

    @Override // org.jsoup.nodes.m
    public m o() {
        return this;
    }

    @Override // org.jsoup.nodes.m
    protected List<m> p() {
        return d;
    }

    @Override // org.jsoup.nodes.m
    public boolean r(String str) {
        W();
        return super.r(str);
    }

    @Override // org.jsoup.nodes.m
    protected final boolean s() {
        return this.c instanceof b;
    }
}
