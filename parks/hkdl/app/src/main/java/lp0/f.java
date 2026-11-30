package lp0;

import tp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class f implements a {
    protected final dq0.c a = dq0.e.l(getClass());
    private String b;
    private String c;
    private g d;
    private String e;

    @Override // lp0.a
    public g d() {
        return this.d;
    }

    @Override // lp0.a
    public String f() {
        return this.b;
    }

    public String i() {
        return this.c;
    }

    public void j(String str) {
        this.b = str;
    }

    public void k(String str) {
        this.c = str;
    }

    public void l(g gVar) {
        this.d = gVar;
    }

    public void m(String str) {
        this.e = str;
    }
}
