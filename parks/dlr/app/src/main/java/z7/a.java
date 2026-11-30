package z7;

import h6.c0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a extends b {
    public final long a;
    public final long b;
    public final byte[] c;

    private a(long j, byte[] bArr, long j2) {
        this.a = j2;
        this.b = j;
        this.c = bArr;
    }

    static a b(c0 c0Var, int i, long j) {
        long jS = c0Var.S();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        c0Var.u(bArr, 0, i2);
        return new a(jS, bArr, j);
    }

    @Override // z7.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.a + ", identifier= " + this.b + " }";
    }
}
