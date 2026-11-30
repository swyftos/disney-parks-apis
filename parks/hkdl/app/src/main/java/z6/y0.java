package z6;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class y0 {
    private final androidx.media3.exoplayer.upstream.b a;
    private final int b;
    private final z5.e0 c;
    private a d;
    private a e;
    private a f;
    private long g;

    private static final class a implements androidx.media3.exoplayer.upstream.b.a {
        public long a;
        public long b;
        public androidx.media3.exoplayer.upstream.a c;
        public a d;

        public a(long j, int i) {
            d(j, i);
        }

        @Override // androidx.media3.exoplayer.upstream.b.a
        public androidx.media3.exoplayer.upstream.a a() {
            return (androidx.media3.exoplayer.upstream.a) com.google.common.base.p.s(this.c);
        }

        public a b() {
            this.c = null;
            a aVar = this.d;
            this.d = null;
            return aVar;
        }

        public void c(androidx.media3.exoplayer.upstream.a aVar, a aVar2) {
            this.c = aVar;
            this.d = aVar2;
        }

        public void d(long j, int i) {
            com.google.common.base.p.y(this.c == null);
            this.a = j;
            this.b = j + ((long) i);
        }

        public int e(long j) {
            return ((int) (j - this.a)) + this.c.b;
        }

        @Override // androidx.media3.exoplayer.upstream.b.a
        public androidx.media3.exoplayer.upstream.b.a next() {
            a aVar = this.d;
            if (aVar == null || aVar.c == null) {
                return null;
            }
            return aVar;
        }
    }

    public y0(androidx.media3.exoplayer.upstream.b bVar) {
        this.a = bVar;
        int iE = bVar.e();
        this.b = iE;
        this.c = new z5.e0(32);
        a aVar = new a(0L, iE);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
    }

    private void a(a aVar) {
        if (aVar.c == null) {
            return;
        }
        this.a.a(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j) {
        while (j >= aVar.b) {
            aVar = aVar.d;
        }
        return aVar;
    }

    private void g(int i) {
        long j = this.g + ((long) i);
        this.g = j;
        a aVar = this.f;
        if (j == aVar.b) {
            this.f = aVar.d;
        }
    }

    private int h(int i) {
        a aVar = this.f;
        if (aVar.c == null) {
            aVar.c(this.a.c(), new a(this.f.b, this.b));
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }

    private static a i(a aVar, long j, ByteBuffer byteBuffer, int i) {
        a aVarD = d(aVar, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (aVarD.b - j));
            byteBuffer.put(aVarD.c.a, aVarD.e(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == aVarD.b) {
                aVarD = aVarD.d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j, byte[] bArr, int i) {
        a aVarD = d(aVar, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (aVarD.b - j));
            System.arraycopy(aVarD.c.a, aVarD.e(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == aVarD.b) {
                aVarD = aVarD.d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, e6.f fVar, a1.b bVar, z5.e0 e0Var) {
        long j = bVar.b;
        int iY = 1;
        e0Var.b0(1);
        a aVarJ = j(aVar, j, e0Var.f(), 1);
        long j2 = j + 1;
        byte b = e0Var.f()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        e6.c cVar = fVar.c;
        byte[] bArr = cVar.a;
        if (bArr == null) {
            cVar.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j2, cVar.a, i);
        long j3 = j2 + ((long) i);
        if (z) {
            e0Var.b0(2);
            aVarJ2 = j(aVarJ2, j3, e0Var.f(), 2);
            j3 += 2;
            iY = e0Var.Y();
        }
        int i2 = iY;
        int[] iArr = cVar.d;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.e;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            e0Var.b0(i3);
            aVarJ2 = j(aVarJ2, j3, e0Var.f(), i3);
            j3 += (long) i3;
            e0Var.f0(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = e0Var.Y();
                iArr4[i4] = e0Var.U();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.a - ((int) (j3 - bVar.b));
        }
        e7.u0.a aVar2 = (e7.u0.a) z5.t0.i(bVar.c);
        cVar.c(i2, iArr2, iArr4, aVar2.b, cVar.a, aVar2.a, aVar2.c, aVar2.d);
        long j4 = bVar.b;
        int i5 = (int) (j3 - j4);
        bVar.b = j4 + ((long) i5);
        bVar.a -= i5;
        return aVarJ2;
    }

    private static a l(a aVar, e6.f fVar, a1.b bVar, z5.e0 e0Var) {
        if (fVar.u()) {
            aVar = k(aVar, fVar, bVar, e0Var);
        }
        if (!fVar.j()) {
            fVar.s(bVar.a);
            return i(aVar, bVar.b, fVar.d, bVar.a);
        }
        e0Var.b0(4);
        a aVarJ = j(aVar, bVar.b, e0Var.f(), 4);
        int iU = e0Var.U();
        bVar.b += 4;
        bVar.a -= 4;
        fVar.s(iU);
        a aVarI = i(aVarJ, bVar.b, fVar.d, iU);
        bVar.b += (long) iU;
        int i = bVar.a - iU;
        bVar.a = i;
        fVar.w(i);
        return i(aVarI, bVar.b, fVar.g, bVar.a);
    }

    public void b(long j) {
        a aVar;
        if (j == -1) {
            return;
        }
        while (true) {
            aVar = this.d;
            if (j < aVar.b) {
                break;
            }
            this.a.d(aVar.c);
            this.d = this.d.b();
        }
        if (this.e.a < aVar.a) {
            this.e = aVar;
        }
    }

    public void c(long j) {
        com.google.common.base.p.d(j <= this.g);
        this.g = j;
        if (j != 0) {
            a aVar = this.d;
            if (j != aVar.a) {
                while (this.g > aVar.b) {
                    aVar = aVar.d;
                }
                a aVar2 = (a) com.google.common.base.p.s(aVar.d);
                a(aVar2);
                a aVar3 = new a(aVar.b, this.b);
                aVar.d = aVar3;
                if (this.g == aVar.b) {
                    aVar = aVar3;
                }
                this.f = aVar;
                if (this.e == aVar2) {
                    this.e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.d);
        a aVar4 = new a(this.g, this.b);
        this.d = aVar4;
        this.e = aVar4;
        this.f = aVar4;
    }

    public long e() {
        return this.g;
    }

    public void f(e6.f fVar, a1.b bVar) {
        l(this.e, fVar, bVar, this.c);
    }

    public void m(e6.f fVar, a1.b bVar) {
        this.e = l(this.e, fVar, bVar, this.c);
    }

    public void n() {
        a(this.d);
        this.d.d(0L, this.b);
        a aVar = this.d;
        this.e = aVar;
        this.f = aVar;
        this.g = 0L;
        this.a.b();
    }

    public void o() {
        this.e = this.d;
    }

    public int p(x5.h hVar, int i, boolean z) throws IOException {
        int iH = h(i);
        a aVar = this.f;
        int i2 = hVar.read(aVar.c.a, aVar.e(this.g), iH);
        if (i2 != -1) {
            g(i2);
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(z5.e0 e0Var, int i) {
        while (i > 0) {
            int iH = h(i);
            a aVar = this.f;
            e0Var.u(aVar.c.a, aVar.e(this.g), iH);
            i -= iH;
            g(iH);
        }
    }
}
