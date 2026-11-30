package pp0;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class c extends op0.f implements p {
    private s f;
    private int g;

    public static class a extends c {
        public a() {
            super("A128GCMKW", yp0.a.c(128));
        }
    }

    public static class b extends c {
        public b() {
            super("A192GCMKW", yp0.a.c(192));
        }
    }

    /* JADX INFO: renamed from: pp0.c$c, reason: collision with other inner class name */
    public static class C0077c extends c {
        public C0077c() {
            super("A256GCMKW", yp0.a.c(256));
        }
    }

    public c(String str, int i) {
        j(str);
        k("AES/GCM/NoPadding");
        l(wp0.g.SYMMETRIC);
        m("oct");
        this.f = new s(i(), 16);
        this.g = i;
    }

    @Override // pp0.p
    public void a(Key key, g gVar) throws yp0.f {
        n(key);
    }

    @Override // pp0.p
    public Key g(Key key, byte[] bArr, i iVar, vp0.b bVar, kp0.a aVar) throws yp0.g {
        ip0.b bVar2 = new ip0.b();
        return new SecretKeySpec(this.f.a(key, bVar2.a(bVar.f("iv")), bArr, bVar2.a(bVar.f("tag")), null, aVar.b().a()), iVar.a());
    }

    @Override // op0.a
    public boolean isAvailable() {
        return this.f.d(this.a, this.g, 12, h());
    }

    void n(Key key) throws yp0.f {
        vp0.d.d(key, h(), this.g);
    }
}
