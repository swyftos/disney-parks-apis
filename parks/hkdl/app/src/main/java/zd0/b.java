package zd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class b extends g {
    private final int c;
    private final int d;

    b(g gVar, int i, int i2) {
        super(gVar);
        this.c = i;
        this.d = i2;
    }

    @Override // zd0.g
    public void c(ce0.a aVar, byte[] bArr) {
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0 || (i2 == 31 && i <= 62)) {
                aVar.c(31, 5);
                if (i > 62) {
                    aVar.c(i - 31, 16);
                } else if (i2 == 0) {
                    aVar.c(Math.min(i, 31), 5);
                } else {
                    aVar.c(i - 31, 5);
                }
            }
            aVar.c(bArr[this.c + i2], 8);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.c);
        sb.append("::");
        sb.append((this.c + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
