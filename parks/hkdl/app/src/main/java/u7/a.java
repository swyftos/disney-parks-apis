package u7;

import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends b {
    public final long a;
    public final long b;
    public final byte[] c;

    private a(long j, byte[] bArr, long j2) {
        this.a = j2;
        this.b = j;
        this.c = bArr;
    }

    static a d(e0 e0Var, int i, long j) {
        long jS = e0Var.S();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        e0Var.u(bArr, 0, i2);
        return new a(jS, bArr, j);
    }

    @Override // u7.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.a + ", identifier= " + this.b + " }";
    }
}
