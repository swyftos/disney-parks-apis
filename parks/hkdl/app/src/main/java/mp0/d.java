package mp0;

import java.security.Key;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
        l(tp0.g.SYMMETRIC);
        this.i = i;
    }

    @Override // mp0.p
    public void g(Key key, g gVar) throws vp0.f {
        t(key);
    }

    @Override // lp0.a
    public boolean isAvailable() {
        int iR = r();
        String strI = i();
        return lp0.b.a("Cipher", strI) && e.a(strI, iR);
    }

    int r() {
        return this.i;
    }

    d s() {
        this.h = false;
        return this;
    }

    void t(Key key) throws vp0.f {
        sp0.d.d(key, f(), r());
    }
}
