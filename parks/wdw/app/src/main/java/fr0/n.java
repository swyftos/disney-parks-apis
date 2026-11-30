package fr0;

import java.security.Key;

/* JADX INFO: loaded from: classes10.dex */
public class n extends er0.f implements p {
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
        l(mr0.g.ASYMMETRIC);
        this.f = dVar;
        this.h = new m("alg");
        this.g = new i(dVar.r(), "AES");
    }

    @Override // fr0.p
    public Key e(Key key, byte[] bArr, i iVar, lr0.b bVar, ar0.a aVar) throws or0.g {
        return this.f.e(this.h.e(key, or0.a.a, this.g, bVar, aVar), bArr, iVar, bVar, aVar);
    }

    @Override // fr0.p
    public void g(Key key, g gVar) throws or0.f {
        this.h.g(key, gVar);
    }

    @Override // er0.a
    public boolean isAvailable() {
        return this.h.isAvailable() && this.f.isAvailable();
    }
}
