package org.jsoup.parser;

import java.io.StringReader;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class g {
    private m a;
    private e b = e.c();
    private f c;

    public g(m mVar) {
        this.a = mVar;
        this.c = mVar.b();
    }

    public static org.jsoup.nodes.f b(String str, String str2) {
        b bVar = new b();
        return bVar.e(new StringReader(str), str2, new g(bVar));
    }

    public e a() {
        return this.b;
    }

    public List<org.jsoup.nodes.m> c(String str, org.jsoup.nodes.h hVar, String str2) {
        return this.a.f(str, hVar, str2, this);
    }

    public f d() {
        return this.c;
    }
}
