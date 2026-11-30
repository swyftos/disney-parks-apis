package op0;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import wp0.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public abstract class f implements a {
    protected final Logger a = LoggerFactory.getLogger(getClass());
    private String b;
    private String c;
    private g d;
    private String e;

    @Override // op0.a
    public g e() {
        return this.d;
    }

    @Override // op0.a
    public String h() {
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
