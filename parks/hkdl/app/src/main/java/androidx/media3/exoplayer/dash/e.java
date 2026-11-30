package androidx.media3.exoplayer.dash;

import f6.d0;
import java.io.IOException;
import z5.t0;
import z6.b1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e implements b1 {
    private final androidx.media3.common.a a;
    private long[] c;
    private boolean d;
    private j6.f e;
    private boolean f;
    private int g;
    private final p7.c b = new p7.c();
    private long h = -9223372036854775807L;

    public e(j6.f fVar, androidx.media3.common.a aVar, boolean z) {
        this.a = aVar;
        this.e = fVar;
        this.c = fVar.b;
        e(fVar, z);
    }

    @Override // z6.b1
    public void a() throws IOException {
    }

    public String b() {
        return this.e.a();
    }

    public void c(long j) {
        int iD = t0.d(this.c, j, true, false);
        this.g = iD;
        if (!this.d || iD != this.c.length) {
            j = -9223372036854775807L;
        }
        this.h = j;
    }

    @Override // z6.b1
    public int d(d0 d0Var, e6.f fVar, int i) {
        int i2 = this.g;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            fVar.q(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            d0Var.b = this.a;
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
            fVar.s(bArrA.length);
            fVar.d.put(bArrA);
        }
        fVar.f = this.c[i2];
        fVar.q(1);
        return -4;
    }

    public void e(j6.f fVar, boolean z) {
        int i = this.g;
        long j = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = fVar;
        long[] jArr = fVar.b;
        this.c = jArr;
        long j2 = this.h;
        if (j2 != -9223372036854775807L) {
            c(j2);
        } else if (j != -9223372036854775807L) {
            this.g = t0.d(jArr, j, false, false);
        }
    }

    @Override // z6.b1
    public boolean isReady() {
        return true;
    }

    @Override // z6.b1
    public int k(long j) {
        int iMax = Math.max(this.g, t0.d(this.c, j, true, false));
        int i = iMax - this.g;
        this.g = iMax;
        return i;
    }
}
