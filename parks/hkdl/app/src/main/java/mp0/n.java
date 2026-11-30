package mp0;

import io.jsonwebtoken.JwsHeader;
import java.security.Key;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class n extends lp0.f implements p {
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
        l(tp0.g.ASYMMETRIC);
        this.f = dVar;
        this.h = new m(JwsHeader.ALGORITHM);
        this.g = new i(dVar.r(), "AES");
    }

    @Override // mp0.p
    public Key c(Key key, byte[] bArr, i iVar, sp0.b bVar, hp0.a aVar) throws vp0.g {
        return this.f.c(this.h.c(key, vp0.a.a, this.g, bVar, aVar), bArr, iVar, bVar, aVar);
    }

    @Override // mp0.p
    public void g(Key key, g gVar) throws vp0.f {
        this.h.g(key, gVar);
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return this.h.isAvailable() && this.f.isAvailable();
    }
}
