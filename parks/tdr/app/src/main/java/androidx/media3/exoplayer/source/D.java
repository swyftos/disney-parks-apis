package androidx.media3.exoplayer.source;

import K0.InterfaceC0402i;
import N0.C0574a;
import androidx.media3.decoder.DecoderInputBuffer;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p023e1.O;

/* JADX INFO: compiled from: SampleDataQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p008b1.b f11099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f11101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f11102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f11103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f11104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11105g;

    /* JADX INFO: compiled from: SampleDataQueue.java */
    private static final class a implements b1.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f11106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f11107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p008b1.a f11108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f11109d;

        public a(long j5, int i5) {
            d(j5, i5);
        }

        @Override // b1.b.a
        public p008b1.a a() {
            return (p008b1.a) C0574a.e(this.f11108c);
        }

        public a b() {
            this.f11108c = null;
            a aVar = this.f11109d;
            this.f11109d = null;
            return aVar;
        }

        public void c(p008b1.a aVar, a aVar2) {
            this.f11108c = aVar;
            this.f11109d = aVar2;
        }

        public void d(long j5, int i5) {
            C0574a.g(this.f11108c == null);
            this.f11106a = j5;
            this.f11107b = j5 + ((long) i5);
        }

        public int e(long j5) {
            return ((int) (j5 - this.f11106a)) + this.f11108c.f13146b;
        }

        @Override // b1.b.a
        public b1.b.a next() {
            a aVar = this.f11109d;
            if (aVar == null || aVar.f11108c == null) {
                return null;
            }
            return aVar;
        }
    }

    public D(p008b1.b bVar) {
        this.f11099a = bVar;
        int iE = bVar.e();
        this.f11100b = iE;
        this.f11101c = new N0.v(32);
        a aVar = new a(0L, iE);
        this.f11102d = aVar;
        this.f11103e = aVar;
        this.f11104f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f11108c == null) {
            return;
        }
        this.f11099a.b(aVar);
        aVar.b();
    }

    private static a c(a aVar, long j5) {
        while (j5 >= aVar.f11107b) {
            aVar = aVar.f11109d;
        }
        return aVar;
    }

    private void f(int i5) {
        long j5 = this.f11105g + ((long) i5);
        this.f11105g = j5;
        a aVar = this.f11104f;
        if (j5 == aVar.f11107b) {
            this.f11104f = aVar.f11109d;
        }
    }

    private int g(int i5) {
        a aVar = this.f11104f;
        if (aVar.f11108c == null) {
            aVar.c(this.f11099a.a(), new a(this.f11104f.f11107b, this.f11100b));
        }
        return Math.min(i5, (int) (this.f11104f.f11107b - this.f11105g));
    }

    private static a h(a aVar, long j5, ByteBuffer byteBuffer, int i5) {
        a aVarC = c(aVar, j5);
        while (i5 > 0) {
            int iMin = Math.min(i5, (int) (aVarC.f11107b - j5));
            byteBuffer.put(aVarC.f11108c.f13145a, aVarC.e(j5), iMin);
            i5 -= iMin;
            j5 += (long) iMin;
            if (j5 == aVarC.f11107b) {
                aVarC = aVarC.f11109d;
            }
        }
        return aVarC;
    }

    private static a i(a aVar, long j5, byte[] bArr, int i5) {
        a aVarC = c(aVar, j5);
        int i6 = i5;
        while (i6 > 0) {
            int iMin = Math.min(i6, (int) (aVarC.f11107b - j5));
            System.arraycopy(aVarC.f11108c.f13145a, aVarC.e(j5), bArr, i5 - i6, iMin);
            i6 -= iMin;
            j5 += (long) iMin;
            if (j5 == aVarC.f11107b) {
                aVarC = aVarC.f11109d;
            }
        }
        return aVarC;
    }

    private static a j(a aVar, DecoderInputBuffer decoderInputBuffer, F.b bVar, N0.v vVar) {
        long j5 = bVar.f11144b;
        int iN = 1;
        vVar.Q(1);
        a aVarI = i(aVar, j5, vVar.e(), 1);
        long j6 = j5 + 1;
        byte b5 = vVar.e()[0];
        boolean z4 = (b5 & 128) != 0;
        int i5 = b5 & 127;
        Q0.c cVar = decoderInputBuffer.f9965c;
        byte[] bArr = cVar.f3730a;
        if (bArr == null) {
            cVar.f3730a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarI2 = i(aVarI, j6, cVar.f3730a, i5);
        long j7 = j6 + ((long) i5);
        if (z4) {
            vVar.Q(2);
            aVarI2 = i(aVarI2, j7, vVar.e(), 2);
            j7 += 2;
            iN = vVar.N();
        }
        int i6 = iN;
        int[] iArr = cVar.f3733d;
        if (iArr == null || iArr.length < i6) {
            iArr = new int[i6];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f3734e;
        if (iArr3 == null || iArr3.length < i6) {
            iArr3 = new int[i6];
        }
        int[] iArr4 = iArr3;
        if (z4) {
            int i7 = i6 * 6;
            vVar.Q(i7);
            aVarI2 = i(aVarI2, j7, vVar.e(), i7);
            j7 += (long) i7;
            vVar.U(0);
            for (int i8 = 0; i8 < i6; i8++) {
                iArr2[i8] = vVar.N();
                iArr4[i8] = vVar.L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f11143a - ((int) (j7 - bVar.f11144b));
        }
        O.a aVar2 = (O.a) N0.G.h(bVar.f11145c);
        cVar.c(i6, iArr2, iArr4, aVar2.f17012b, cVar.f3730a, aVar2.f17011a, aVar2.f17013c, aVar2.f17014d);
        long j8 = bVar.f11144b;
        int i9 = (int) (j7 - j8);
        bVar.f11144b = j8 + ((long) i9);
        bVar.f11143a -= i9;
        return aVarI2;
    }

    private static a k(a aVar, DecoderInputBuffer decoderInputBuffer, F.b bVar, N0.v vVar) {
        if (decoderInputBuffer.v()) {
            aVar = j(aVar, decoderInputBuffer, bVar, vVar);
        }
        if (!decoderInputBuffer.m()) {
            decoderInputBuffer.t(bVar.f11143a);
            return h(aVar, bVar.f11144b, decoderInputBuffer.f9966d, bVar.f11143a);
        }
        vVar.Q(4);
        a aVarI = i(aVar, bVar.f11144b, vVar.e(), 4);
        int iL = vVar.L();
        bVar.f11144b += 4;
        bVar.f11143a -= 4;
        decoderInputBuffer.t(iL);
        a aVarH = h(aVarI, bVar.f11144b, decoderInputBuffer.f9966d, iL);
        bVar.f11144b += (long) iL;
        int i5 = bVar.f11143a - iL;
        bVar.f11143a = i5;
        decoderInputBuffer.x(i5);
        return h(aVarH, bVar.f11144b, decoderInputBuffer.f9969g, bVar.f11143a);
    }

    public void b(long j5) {
        a aVar;
        if (j5 == -1) {
            return;
        }
        while (true) {
            aVar = this.f11102d;
            if (j5 < aVar.f11107b) {
                break;
            }
            this.f11099a.c(aVar.f11108c);
            this.f11102d = this.f11102d.b();
        }
        if (this.f11103e.f11106a < aVar.f11106a) {
            this.f11103e = aVar;
        }
    }

    public long d() {
        return this.f11105g;
    }

    public void e(DecoderInputBuffer decoderInputBuffer, F.b bVar) {
        k(this.f11103e, decoderInputBuffer, bVar, this.f11101c);
    }

    public void l(DecoderInputBuffer decoderInputBuffer, F.b bVar) {
        this.f11103e = k(this.f11103e, decoderInputBuffer, bVar, this.f11101c);
    }

    public void m() {
        a(this.f11102d);
        this.f11102d.d(0L, this.f11100b);
        a aVar = this.f11102d;
        this.f11103e = aVar;
        this.f11104f = aVar;
        this.f11105g = 0L;
        this.f11099a.d();
    }

    public void n() {
        this.f11103e = this.f11102d;
    }

    public int o(InterfaceC0402i interfaceC0402i, int i5, boolean z4) throws IOException {
        int iG = g(i5);
        a aVar = this.f11104f;
        int iC = interfaceC0402i.c(aVar.f11108c.f13145a, aVar.e(this.f11105g), iG);
        if (iC != -1) {
            f(iC);
            return iC;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    public void p(N0.v vVar, int i5) {
        while (i5 > 0) {
            int iG = g(i5);
            a aVar = this.f11104f;
            vVar.l(aVar.f11108c.f13145a, aVar.e(this.f11105g), iG);
            i5 -= iG;
            f(iG);
        }
    }
}
