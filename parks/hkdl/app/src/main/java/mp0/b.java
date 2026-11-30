package mp0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b extends lp0.f implements g {
    private i f;
    private s g;

    public static class a extends b {
        public a() {
            super("A128GCM", 128);
        }
    }

    /* JADX INFO: renamed from: mp0.b$b, reason: collision with other inner class name */
    public static class C0071b extends b {
        public C0071b() {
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
        l(tp0.g.SYMMETRIC);
        m("AES");
        this.f = new i(vp0.a.c(i), "AES");
        this.g = new s(i(), 16);
    }

    @Override // mp0.g
    public i b() {
        return this.f;
    }

    @Override // mp0.g
    public byte[] e(k kVar, byte[] bArr, byte[] bArr2, sp0.b bVar, hp0.a aVar) throws vp0.g {
        byte[] bArrC = kVar.c();
        return this.g.a(new tp0.a(bArr2), bArrC, kVar.b(), kVar.a(), bArr, h.b(bVar, aVar));
    }

    @Override // lp0.a
    public boolean isAvailable() {
        return this.g.d(this.a, b().b(), 12, f());
    }
}
