package me0;

/* JADX INFO: loaded from: classes36.dex */
final class e extends g {
    private final short c;
    private final short d;

    e(g gVar, int i, int i2) {
        super(gVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // me0.g
    void c(qe0.a aVar, byte[] bArr) {
        aVar.c(this.c, this.d);
    }

    public String toString() {
        short s = this.c;
        short s2 = this.d;
        return '<' + Integer.toBinaryString((1 << this.d) | (s & ((1 << s2) - 1)) | (1 << s2)).substring(1) + '>';
    }
}
