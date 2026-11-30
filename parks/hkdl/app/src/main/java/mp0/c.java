package mp0;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends lp0.f implements p {
    private s f;
    private int g;

    public static class a extends c {
        public a() {
            super("A128GCMKW", vp0.a.c(128));
        }
    }

    public static class b extends c {
        public b() {
            super("A192GCMKW", vp0.a.c(192));
        }
    }

    /* JADX INFO: renamed from: mp0.c$c, reason: collision with other inner class name */
    public static class C0072c extends c {
        public C0072c() {
            super("A256GCMKW", vp0.a.c(256));
        }
    }

    public c(String str, int i) {
        j(str);
        k("AES/GCM/NoPadding");
        l(tp0.g.SYMMETRIC);
        m("oct");
        this.f = new s(i(), 16);
        this.g = i;
    }

    @Override // mp0.p
    public Key c(Key key, byte[] bArr, i iVar, sp0.b bVar, hp0.a aVar) throws vp0.g {
        fp0.b bVar2 = new fp0.b();
        return new SecretKeySpec(this.f.a(key, bVar2.a(bVar.f("iv")), bArr, bVar2.a(bVar.f("tag")), null, aVar.b().a()), iVar.a());
    }

    @Override // mp0.p
    public void g(Key key, g gVar) throws vp0.f {
        n(key);
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return this.f.d(this.a, this.g, 12, f());
    }

    void n(Key key) throws vp0.f {
        sp0.d.d(key, f(), this.g);
    }
}
