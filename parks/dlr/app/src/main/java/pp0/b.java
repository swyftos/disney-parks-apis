package pp0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b extends op0.f implements g {
    private i f;
    private s g;

    public static class a extends b {
        public a() {
            super("A128GCM", 128);
        }
    }

    /* JADX INFO: renamed from: pp0.b$b, reason: collision with other inner class name */
    public static class C0076b extends b {
        public C0076b() {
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
        l(wp0.g.SYMMETRIC);
        m("AES");
        this.f = new i(yp0.a.c(i), "AES");
        this.g = new s(i(), 16);
    }

    @Override // pp0.g
    public i c() {
        return this.f;
    }

    @Override // pp0.g
    public byte[] f(k kVar, byte[] bArr, byte[] bArr2, vp0.b bVar, kp0.a aVar) throws yp0.g {
        byte[] bArrC = kVar.c();
        return this.g.a(new wp0.a(bArr2), bArrC, kVar.b(), kVar.a(), bArr, h.b(bVar, aVar));
    }

    @Override // op0.a
    public boolean isAvailable() {
        return this.g.d(this.a, c().b(), 12, h());
    }
}
