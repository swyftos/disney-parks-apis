package pp0;

import java.security.Key;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d extends t {
    int i;

    public static class a extends d {
        public a() {
            super("A128KW", 16);
        }
    }

    public static class b extends d {
        public b() {
            super("A192KW", 24);
        }
    }

    public static class c extends d {
        public c() {
            super("A256KW", 32);
        }
    }

    public d(String str, int i) {
        super("AESWrap", str);
        m("oct");
        l(wp0.g.SYMMETRIC);
        this.i = i;
    }

    @Override // pp0.p
    public void a(Key key, g gVar) throws yp0.f {
        t(key);
    }

    @Override // op0.a
    public boolean isAvailable() {
        int iR = r();
        String strI = i();
        return op0.b.a("Cipher", strI) && e.a(strI, iR);
    }

    int r() {
        return this.i;
    }

    d s() {
        this.h = false;
        return this;
    }

    void t(Key key) throws yp0.f {
        vp0.d.d(key, h(), r());
    }
}
