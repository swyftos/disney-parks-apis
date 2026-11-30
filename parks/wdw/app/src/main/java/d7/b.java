package d7;

import g8.j;
import g8.k;
import g8.s;

/* JADX INFO: loaded from: classes13.dex */
final class b extends j {
    private final s p;

    public b(String str, s sVar) {
        super(str);
        this.p = sVar;
    }

    @Override // g8.j
    protected k x(byte[] bArr, int i, boolean z) {
        if (z) {
            this.p.reset();
        }
        return this.p.c(bArr, 0, i);
    }
}
