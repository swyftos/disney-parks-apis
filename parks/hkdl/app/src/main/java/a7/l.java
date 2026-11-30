package a7;

import java.io.IOException;
import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class l extends f {
    private byte[] j;
    private volatile boolean k;

    public l(c6.g gVar, c6.k kVar, int i, androidx.media3.common.a aVar, int i2, Object obj, byte[] bArr) {
        super(gVar, kVar, i, aVar, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.j = bArr == null ? t0.f : bArr;
    }

    private void i(int i) {
        byte[] bArr = this.j;
        if (bArr.length < i + 16384) {
            this.j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public final void a() throws IOException {
        try {
            this.i.open(this.b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.k) {
                i(i2);
                i = this.i.read(this.j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.k) {
                g(this.j, i2);
            }
        } finally {
            c6.j.a(this.i);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public final void c() {
        this.k = true;
    }

    protected abstract void g(byte[] bArr, int i) throws IOException;

    public byte[] h() {
        return this.j;
    }
}
