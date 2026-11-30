package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class c extends p {
    public c(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    void A(Appendable appendable, int i, f.a aVar) throws IOException {
        appendable.append("<![CDATA[").append(Y());
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    void B(Appendable appendable, int i, f.a aVar) {
        try {
            appendable.append("]]>");
        } catch (IOException e) {
            throw new bq0.c(e);
        }
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public c g0() {
        return (c) super.g0();
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.m
    public String w() {
        return "#cdata";
    }
}
