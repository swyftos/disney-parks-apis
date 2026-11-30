package pp0;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class q extends op0.f implements p {
    private static final byte[] k = {0};
    private d f;
    private i g;
    private qp0.c h;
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
        this.h = new qp0.c(str2);
        l(wp0.g.SYMMETRIC);
        m("PBKDF2");
        this.f = dVar;
        this.g = new i(dVar.r(), "AES");
    }

    private Key n(Key key, Long l, byte[] bArr, kp0.a aVar) throws yp0.g {
        return new SecretKeySpec(this.h.a(key.getEncoded(), yp0.a.d(yp0.i.c(h()), k, bArr), l.intValue(), this.g.b(), aVar.b().d()), this.g.a());
    }

    @Override // pp0.p
    public void a(Key key, g gVar) throws yp0.f {
        o(key);
    }

    @Override // pp0.p
    public Key g(Key key, byte[] bArr, i iVar, vp0.b bVar, kp0.a aVar) throws yp0.g {
        return this.f.g(n(key, bVar.c("p2c"), new ip0.b().a(bVar.f("p2s")), aVar), bArr, iVar, bVar, aVar);
    }

    @Override // op0.a
    public boolean isAvailable() {
        return this.f.isAvailable();
    }

    public void o(Key key) throws yp0.f {
        vp0.d.c(key);
    }
}
