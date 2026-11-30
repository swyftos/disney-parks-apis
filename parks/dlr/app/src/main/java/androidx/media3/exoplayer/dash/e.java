package androidx.media3.exoplayer.dash;

import b7.b1;
import h6.q0;
import java.io.IOException;
import l6.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class e implements b1 {
    private final androidx.media3.common.a a;
    private long[] c;
    private boolean d;
    private p6.f e;
    private boolean f;
    private int g;
    private final u7.c b = new u7.c();
    private long h = -9223372036854775807L;

    public e(p6.f fVar, androidx.media3.common.a aVar, boolean z) {
        this.a = aVar;
        this.e = fVar;
        this.c = fVar.b;
        c(fVar, z);
    }

    public String a() {
        return this.e.a();
    }

    public void b(long j) {
        int iD = q0.d(this.c, j, true, false);
        this.g = iD;
        if (!this.d || iD != this.c.length) {
            j = -9223372036854775807L;
        }
        this.h = j;
    }

    public void c(p6.f fVar, boolean z) {
        int i = this.g;
        long j = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = fVar;
        long[] jArr = fVar.b;
        this.c = jArr;
        long j2 = this.h;
        if (j2 != -9223372036854775807L) {
            b(j2);
        } else if (j != -9223372036854775807L) {
            this.g = q0.d(jArr, j, false, false);
        }
    }

    @Override // b7.b1
    public int e(w wVar, k6.f fVar, int i) {
        int i2 = this.g;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            fVar.k(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            wVar.b = this.a;
            this.f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.g = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrA = this.b.a(this.e.a[i2]);
            fVar.o(bArrA.length);
            fVar.d.put(bArrA);
        }
        fVar.f = this.c[i2];
        fVar.k(1);
        return -4;
    }

    @Override // b7.b1
    public boolean isReady() {
        return true;
    }

    @Override // b7.b1
    public void maybeThrowError() throws IOException {
    }

    @Override // b7.b1
    public int skipData(long j) {
        int iMax = Math.max(this.g, q0.d(this.c, j, true, false));
        int i = iMax - this.g;
        this.g = iMax;
        return i;
    }
}
