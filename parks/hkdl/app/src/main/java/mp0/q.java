package mp0;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class q extends lp0.f implements p {
    private static final byte[] k = {0};
    private d f;
    private i g;
    private np0.c h;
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
        this.h = new np0.c(str2);
        l(tp0.g.SYMMETRIC);
        m("PBKDF2");
        this.f = dVar;
        this.g = new i(dVar.r(), "AES");
    }

    private Key n(Key key, Long l, byte[] bArr, hp0.a aVar) throws vp0.g {
        return new SecretKeySpec(this.h.a(key.getEncoded(), vp0.a.d(vp0.i.c(f()), k, bArr), l.intValue(), this.g.b(), aVar.b().d()), this.g.a());
    }

    @Override // mp0.p
    public Key c(Key key, byte[] bArr, i iVar, sp0.b bVar, hp0.a aVar) throws vp0.g {
        return this.f.c(n(key, bVar.c("p2c"), new fp0.b().a(bVar.f("p2s")), aVar), bArr, iVar, bVar, aVar);
    }

    @Override // mp0.p
    public void g(Key key, g gVar) throws vp0.f {
        o(key);
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return this.f.isAvailable();
    }

    public void o(Key key) throws vp0.f {
        sp0.d.c(key);
    }
}
