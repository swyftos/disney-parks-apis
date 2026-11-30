package er0;

import mr0.g;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f implements a {
    protected final Logger a = LoggerFactory.getLogger(getClass());
    private String b;
    private String c;
    private g d;
    private String e;

    @Override // er0.a
    public g d() {
        return this.d;
    }

    @Override // er0.a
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
