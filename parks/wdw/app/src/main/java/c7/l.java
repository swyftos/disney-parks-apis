package c7;

import h6.q0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public abstract class l extends f {
    private byte[] j;
    private volatile boolean k;

    public l(j6.f fVar, j6.j jVar, int i, androidx.media3.common.a aVar, int i2, Object obj, byte[] bArr) {
        super(fVar, jVar, i, aVar, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.j = bArr == null ? q0.f : bArr;
    }

    private void g(int i) {
        byte[] bArr = this.j;
        if (bArr.length < i + 16384) {
            this.j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // f7.m.e
    public final void cancelLoad() {
        this.k = true;
    }

    protected abstract void e(byte[] bArr, int i) throws IOException;

    public byte[] f() {
        return this.j;
    }

    @Override // f7.m.e
    public final void load() throws IOException {
        try {
            this.i.b(this.b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.k) {
                g(i2);
                i = this.i.read(this.j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.k) {
                e(this.j, i2);
            }
        } finally {
            j6.i.a(this.i);
        }
    }
}
