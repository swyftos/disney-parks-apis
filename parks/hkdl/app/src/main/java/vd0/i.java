package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class i extends j {
    private final j c;

    public i(j jVar) {
        super(jVar.d(), jVar.a());
        this.c = jVar;
    }

    @Override // vd0.j
    public byte[] b() {
        byte[] bArrB = this.c.b();
        int iD = d() * a();
        byte[] bArr = new byte[iD];
        for (int i = 0; i < iD; i++) {
            bArr[i] = (byte) (255 - (bArrB[i] & 255));
        }
        return bArr;
    }

    @Override // vd0.j
    public byte[] c(int i, byte[] bArr) {
        byte[] bArrC = this.c.c(i, bArr);
        int iD = d();
        for (int i2 = 0; i2 < iD; i2++) {
            bArrC[i2] = (byte) (255 - (bArrC[i2] & 255));
        }
        return bArrC;
    }

    @Override // vd0.j
    public j e() {
        return this.c;
    }

    @Override // vd0.j
    public boolean f() {
        return this.c.f();
    }

    @Override // vd0.j
    public j g() {
        return new i(this.c.g());
    }
}
