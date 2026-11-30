package org.jsoup.parser;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class f {
    public static final f c = new f(false, false);
    public static final f d = new f(true, true);
    private final boolean a;
    private final boolean b;

    public f(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public String a(String str) {
        String strTrim = str.trim();
        return !this.b ? aq0.a.a(strTrim) : strTrim;
    }

    org.jsoup.nodes.b b(org.jsoup.nodes.b bVar) {
        if (bVar != null && !this.b) {
            bVar.G();
        }
        return bVar;
    }

    public String c(String str) {
        String strTrim = str.trim();
        return !this.a ? aq0.a.a(strTrim) : strTrim;
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.a;
    }
}
