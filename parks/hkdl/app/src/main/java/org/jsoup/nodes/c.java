package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends p {
    public c(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    void D(Appendable appendable, int i, f.a aVar) throws IOException {
        appendable.append("<![CDATA[").append(d0());
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    void E(Appendable appendable, int i, f.a aVar) {
        try {
            appendable.append("]]>");
        } catch (IOException e) {
            throw new yp0.c(e);
        }
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public c m() {
        return (c) super.m();
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    public String x() {
        return "#cdata";
    }
}
