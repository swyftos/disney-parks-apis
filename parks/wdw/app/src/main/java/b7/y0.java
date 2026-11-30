package b7;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
class y0 {
    private final f7.b a;
    private final int b;
    private final h6.c0 c;
    private a d;
    private a e;
    private a f;
    private long g;

    private static final class a implements f7.b.a {
        public long a;
        public long b;
        public f7.a c;
        public a d;

        public a(long j, int i) {
            d(j, i);
        }

        @Override // f7.b.a
        public f7.a a() {
            return (f7.a) com.google.common.base.s.s(this.c);
        }

        public a b() {
            this.c = null;
            a aVar = this.d;
            this.d = null;
            return aVar;
        }

        public void c(f7.a aVar, a aVar2) {
            this.c = aVar;
            this.d = aVar2;
        }

        public void d(long j, int i) {
            com.google.common.base.s.y(this.c == null);
            this.a = j;
            this.b = j + ((long) i);
        }

        public int e(long j) {
            return ((int) (j - this.a)) + this.c.b;
        }

        @Override // f7.b.a
        public f7.b.a next() {
            a aVar = this.d;
            if (aVar == null || aVar.c == null) {
                return null;
            }
            return aVar;
        }
    }

    public y0(f7.b bVar) {
        this.a = bVar;
        int individualAllocationLength = bVar.getIndividualAllocationLength();
        this.b = individualAllocationLength;
        this.c = new h6.c0(32);
        a aVar = new a(0L, individualAllocationLength);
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
            aVar.c(this.a.allocate(), new a(this.f.b, this.b));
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

    private static a k(a aVar, k6.f fVar, a1.b bVar, h6.c0 c0Var) {
        long j = bVar.b;
        int iY = 1;
        c0Var.b0(1);
        a aVarJ = j(aVar, j, c0Var.f(), 1);
        long j2 = j + 1;
        byte b = c0Var.f()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        k6.c cVar = fVar.c;
        byte[] bArr = cVar.a;
        if (bArr == null) {
            cVar.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j2, cVar.a, i);
        long j3 = j2 + ((long) i);
        if (z) {
            c0Var.b0(2);
            aVarJ2 = j(aVarJ2, j3, c0Var.f(), 2);
            j3 += 2;
            iY = c0Var.Y();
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
            c0Var.b0(i3);
            aVarJ2 = j(aVarJ2, j3, c0Var.f(), i3);
            j3 += (long) i3;
            c0Var.f0(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = c0Var.Y();
                iArr4[i4] = c0Var.U();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.a - ((int) (j3 - bVar.b));
        }
        j7.u0.a aVar2 = (j7.u0.a) h6.q0.i(bVar.c);
        cVar.c(i2, iArr2, iArr4, aVar2.b, cVar.a, aVar2.a, aVar2.c, aVar2.d);
        long j4 = bVar.b;
        int i5 = (int) (j3 - j4);
        bVar.b = j4 + ((long) i5);
        bVar.a -= i5;
        return aVarJ2;
    }

    private static a l(a aVar, k6.f fVar, a1.b bVar, h6.c0 c0Var) {
        if (fVar.q()) {
            aVar = k(aVar, fVar, bVar, c0Var);
        }
        if (!fVar.e()) {
            fVar.o(bVar.a);
            return i(aVar, bVar.b, fVar.d, bVar.a);
        }
        c0Var.b0(4);
        a aVarJ = j(aVar, bVar.b, c0Var.f(), 4);
        int iU = c0Var.U();
        bVar.b += 4;
        bVar.a -= 4;
        fVar.o(iU);
        a aVarI = i(aVarJ, bVar.b, fVar.d, iU);
        bVar.b += (long) iU;
        int i = bVar.a - iU;
        bVar.a = i;
        fVar.s(i);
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
            this.a.b(aVar.c);
            this.d = this.d.b();
        }
        if (this.e.a < aVar.a) {
            this.e = aVar;
        }
    }

    public void c(long j) {
        com.google.common.base.s.d(j <= this.g);
        this.g = j;
        if (j != 0) {
            a aVar = this.d;
            if (j != aVar.a) {
                while (this.g > aVar.b) {
                    aVar = aVar.d;
                }
                a aVar2 = (a) com.google.common.base.s.s(aVar.d);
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

    public void f(k6.f fVar, a1.b bVar) {
        l(this.e, fVar, bVar, this.c);
    }

    public void m(k6.f fVar, a1.b bVar) {
        this.e = l(this.e, fVar, bVar, this.c);
    }

    public void n() {
        a(this.d);
        this.d.d(0L, this.b);
        a aVar = this.d;
        this.e = aVar;
        this.f = aVar;
        this.g = 0L;
        this.a.trim();
    }

    public void o() {
        this.e = this.d;
    }

    public int p(e6.h hVar, int i, boolean z) throws IOException {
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

    public void q(h6.c0 c0Var, int i) {
        while (i > 0) {
            int iH = h(i);
            a aVar = this.f;
            c0Var.u(aVar.c.a, aVar.e(this.g), iH);
            i -= iH;
            g(iH);
        }
    }
}
