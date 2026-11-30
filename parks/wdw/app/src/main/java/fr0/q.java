package fr0;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes10.dex */
public class q extends er0.f implements p {
    private static final byte[] k = {0};
    private d f;
    private i g;
    private gr0.c h;
    private long i = 8192;
    private int j = 12;

    public static class a extends q {
        public a() {
            super("PBES2-HS256+A128KW", "HmacSHA256", new d.a().s());
        }
    }

    public static class b extends q {
        public b() {
            super("PBES2-HS384+A192KW", "HmacSHA384", new d.b().s());
        }
    }

    public static class c extends q {
        public c() {
            super("PBES2-HS512+A256KW", "HmacSHA512", new d.c().s());
        }
    }

    public q(String str, String str2, d dVar) {
        j(str);
        k("n/a");
        this.h = new gr0.c(str2);
        l(mr0.g.SYMMETRIC);
        m("PBKDF2");
        this.f = dVar;
        this.g = new i(dVar.r(), "AES");
    }

    private Key n(Key key, Long l, byte[] bArr, ar0.a aVar) throws or0.g {
        return new SecretKeySpec(this.h.a(key.getEncoded(), or0.a.d(or0.i.c(f()), k, bArr), l.intValue(), this.g.b(), aVar.b().d()), this.g.a());
    }

    @Override // fr0.p
    public Key e(Key key, byte[] bArr, i iVar, lr0.b bVar, ar0.a aVar) throws or0.g {
        return this.f.e(n(key, bVar.c("p2c"), new yq0.b().a(bVar.f("p2s")), aVar), bArr, iVar, bVar, aVar);
    }

    @Override // fr0.p
    public void g(Key key, g gVar) throws or0.f {
        o(key);
    }

    @Override // er0.a
    public boolean isAvailable() {
        return this.f.isAvailable();
    }

    public void o(Key key) throws or0.f {
        lr0.d.c(key);
    }
}
