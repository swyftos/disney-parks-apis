package fr0;

/* JADX INFO: loaded from: classes10.dex */
public class b extends er0.f implements g {
    private i f;
    private s g;

    public static class a extends b {
        public a() {
            super("A128GCM", 128);
        }
    }

    /* JADX INFO: renamed from: fr0.b$b, reason: collision with other inner class name */
    public static class C0015b extends b {
        public C0015b() {
            super("A192GCM", 192);
        }
    }

    public static class c extends b {
        public c() {
            super("A256GCM", 256);
        }
    }

    public b(String str, int i) {
        j(str);
        k("AES/GCM/NoPadding");
        l(mr0.g.SYMMETRIC);
        m("AES");
        this.f = new i(or0.a.c(i), "AES");
        this.g = new s(i(), 16);
    }

    @Override // fr0.g
    public byte[] a(k kVar, byte[] bArr, byte[] bArr2, lr0.b bVar, ar0.a aVar) throws or0.g {
        byte[] bArrC = kVar.c();
        return this.g.a(new mr0.a(bArr2), bArrC, kVar.b(), kVar.a(), bArr, h.b(bVar, aVar));
    }

    @Override // fr0.g
    public i c() {
        return this.f;
    }

    @Override // er0.a
    public boolean isAvailable() {
        return this.g.d(this.a, c().b(), 12, f());
    }
}
