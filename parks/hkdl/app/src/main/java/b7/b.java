package b7;

import b8.j;
import b8.k;
import b8.s;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b extends j {
    private final s p;

    public b(String str, s sVar) {
        super(str);
        this.p = sVar;
    }

    @Override // b8.j
    protected k B(byte[] bArr, int i, boolean z) {
        if (z) {
            this.p.reset();
        }
        return this.p.c(bArr, 0, i);
    }
}
