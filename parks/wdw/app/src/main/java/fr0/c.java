package fr0;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes10.dex */
public class c extends er0.f implements p {
    private s f;
    private int g;

    public static class a extends c {
        public a() {
            super("A128GCMKW", or0.a.c(128));
        }
    }

    public static class b extends c {
        public b() {
            super("A192GCMKW", or0.a.c(192));
        }
    }

    /* JADX INFO: renamed from: fr0.c$c, reason: collision with other inner class name */
    public static class C0016c extends c {
        public C0016c() {
            super("A256GCMKW", or0.a.c(256));
        }
    }

    public c(String str, int i) {
        j(str);
        k("AES/GCM/NoPadding");
        l(mr0.g.SYMMETRIC);
        m("oct");
        this.f = new s(i(), 16);
        this.g = i;
    }

    @Override // fr0.p
    public Key e(Key key, byte[] bArr, i iVar, lr0.b bVar, ar0.a aVar) throws or0.g {
        yq0.b bVar2 = new yq0.b();
        return new SecretKeySpec(this.f.a(key, bVar2.a(bVar.f("iv")), bArr, bVar2.a(bVar.f("tag")), null, aVar.b().a()), iVar.a());
    }

    @Override // fr0.p
    public void g(Key key, g gVar) throws or0.f {
        n(key);
    }

    @Override // er0.a
    public boolean isAvailable() {
        return this.f.d(this.a, this.g, 12, f());
    }

    void n(Key key) throws or0.f {
        lr0.d.d(key, f(), this.g);
    }
}
