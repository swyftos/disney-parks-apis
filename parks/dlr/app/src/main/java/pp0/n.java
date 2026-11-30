package pp0;

import java.security.Key;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class n extends op0.f implements p {
    private d f;
    private i g;
    private m h;

    public static class a extends n implements p {
        public a() {
            super("ECDH-ES+A128KW", new d.a().s());
        }
    }

    public static class b extends n implements p {
        public b() {
            super("ECDH-ES+A192KW", new d.b().s());
        }
    }

    public static class c extends n implements p {
        public c() {
            super("ECDH-ES+A256KW", new d.c().s());
        }
    }

    public n(String str, d dVar) {
        j(str);
        k("N/A");
        m("EC");
        l(wp0.g.ASYMMETRIC);
        this.f = dVar;
        this.h = new m("alg");
        this.g = new i(dVar.r(), "AES");
    }

    @Override // pp0.p
    public void a(Key key, g gVar) throws yp0.f {
        this.h.a(key, gVar);
    }

    @Override // pp0.p
    public Key g(Key key, byte[] bArr, i iVar, vp0.b bVar, kp0.a aVar) throws yp0.g {
        return this.f.g(this.h.g(key, yp0.a.a, this.g, bVar, aVar), bArr, iVar, bVar, aVar);
    }

    @Override // op0.a
    public boolean isAvailable() {
        return this.h.isAvailable() && this.f.isAvailable();
    }
}
