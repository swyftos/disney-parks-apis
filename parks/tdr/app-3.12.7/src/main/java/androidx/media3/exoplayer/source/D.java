package androidx.media3.exoplayer.source;

import J0.InterfaceC0890i;
import M0.C1466a;
import androidx.media3.decoder.DecoderInputBuffer;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p042d1.O;

/* JADX INFO: compiled from: SampleDataQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p002a1.b f20451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f20453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f20454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f20455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f20456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f20457g;

    /* JADX INFO: compiled from: SampleDataQueue.java */
    private static final class a implements a1.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f20458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f20459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p002a1.a f20460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f20461d;

        public a(long j10, int i10) {
            d(j10, i10);
        }

        @Override // a1.b.a
        public p002a1.a a() {
            return (p002a1.a) C1466a.e(this.f20460c);
        }

        public a b() {
            this.f20460c = null;
            a aVar = this.f20461d;
            this.f20461d = null;
            return aVar;
        }

        public void c(p002a1.a aVar, a aVar2) {
            this.f20460c = aVar;
            this.f20461d = aVar2;
        }

        public void d(long j10, int i10) {
            C1466a.g(this.f20460c == null);
            this.f20458a = j10;
            this.f20459b = j10 + ((long) i10);
        }

        public int e(long j10) {
            return ((int) (j10 - this.f20458a)) + this.f20460c.f14367b;
        }

        @Override // a1.b.a
        public a1.b.a next() {
            a aVar = this.f20461d;
            if (aVar == null || aVar.f20460c == null) {
                return null;
            }
            return aVar;
        }
    }

    public D(p002a1.b bVar) {
        this.f20451a = bVar;
        int iE = bVar.e();
        this.f20452b = iE;
        this.f20453c = new M0.v(32);
        a aVar = new a(0L, iE);
        this.f20454d = aVar;
        this.f20455e = aVar;
        this.f20456f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f20460c == null) {
            return;
        }
        this.f20451a.c(aVar);
        aVar.b();
    }

    private static a c(a aVar, long j10) {
        while (j10 >= aVar.f20459b) {
            aVar = aVar.f20461d;
        }
        return aVar;
    }

    private void f(int i10) {
        long j10 = this.f20457g + ((long) i10);
        this.f20457g = j10;
        a aVar = this.f20456f;
        if (j10 == aVar.f20459b) {
            this.f20456f = aVar.f20461d;
        }
    }

    private int g(int i10) {
        a aVar = this.f20456f;
        if (aVar.f20460c == null) {
            aVar.c(this.f20451a.b(), new a(this.f20456f.f20459b, this.f20452b));
        }
        return Math.min(i10, (int) (this.f20456f.f20459b - this.f20457g));
    }

    private static a h(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarC = c(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarC.f20459b - j10));
            byteBuffer.put(aVarC.f20460c.f14366a, aVarC.e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarC.f20459b) {
                aVarC = aVarC.f20461d;
            }
        }
        return aVarC;
    }

    private static a i(a aVar, long j10, byte[] bArr, int i10) {
        a aVarC = c(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarC.f20459b - j10));
            System.arraycopy(aVarC.f20460c.f14366a, aVarC.e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarC.f20459b) {
                aVarC = aVarC.f20461d;
            }
        }
        return aVarC;
    }

    private static a j(a aVar, DecoderInputBuffer decoderInputBuffer, F.b bVar, M0.v vVar) {
        long j10 = bVar.f20496b;
        int iN = 1;
        vVar.Q(1);
        a aVarI = i(aVar, j10, vVar.e(), 1);
        long j11 = j10 + 1;
        byte b10 = vVar.e()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        P0.c cVar = decoderInputBuffer.f19317c;
        byte[] bArr = cVar.f9669a;
        if (bArr == null) {
            cVar.f9669a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarI2 = i(aVarI, j11, cVar.f9669a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            vVar.Q(2);
            aVarI2 = i(aVarI2, j12, vVar.e(), 2);
            j12 += 2;
            iN = vVar.N();
        }
        int i11 = iN;
        int[] iArr = cVar.f9672d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f9673e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            vVar.Q(i12);
            aVarI2 = i(aVarI2, j12, vVar.e(), i12);
            j12 += (long) i12;
            vVar.U(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = vVar.N();
                iArr4[i13] = vVar.L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f20495a - ((int) (j12 - bVar.f20496b));
        }
        O.a aVar2 = (O.a) M0.G.h(bVar.f20497c);
        cVar.c(i11, iArr2, iArr4, aVar2.f32519b, cVar.f9669a, aVar2.f32518a, aVar2.f32520c, aVar2.f32521d);
        long j13 = bVar.f20496b;
        int i14 = (int) (j12 - j13);
        bVar.f20496b = j13 + ((long) i14);
        bVar.f20495a -= i14;
        return aVarI2;
    }

    private static a k(a aVar, DecoderInputBuffer decoderInputBuffer, F.b bVar, M0.v vVar) {
        if (decoderInputBuffer.v()) {
            aVar = j(aVar, decoderInputBuffer, bVar, vVar);
        }
        if (!decoderInputBuffer.m()) {
            decoderInputBuffer.t(bVar.f20495a);
            return h(aVar, bVar.f20496b, decoderInputBuffer.f19318d, bVar.f20495a);
        }
        vVar.Q(4);
        a aVarI = i(aVar, bVar.f20496b, vVar.e(), 4);
        int iL = vVar.L();
        bVar.f20496b += 4;
        bVar.f20495a -= 4;
        decoderInputBuffer.t(iL);
        a aVarH = h(aVarI, bVar.f20496b, decoderInputBuffer.f19318d, iL);
        bVar.f20496b += (long) iL;
        int i10 = bVar.f20495a - iL;
        bVar.f20495a = i10;
        decoderInputBuffer.x(i10);
        return h(aVarH, bVar.f20496b, decoderInputBuffer.f19321g, bVar.f20495a);
    }

    public void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f20454d;
            if (j10 < aVar.f20459b) {
                break;
            }
            this.f20451a.a(aVar.f20460c);
            this.f20454d = this.f20454d.b();
        }
        if (this.f20455e.f20458a < aVar.f20458a) {
            this.f20455e = aVar;
        }
    }

    public long d() {
        return this.f20457g;
    }

    public void e(DecoderInputBuffer decoderInputBuffer, F.b bVar) {
        k(this.f20455e, decoderInputBuffer, bVar, this.f20453c);
    }

    public void l(DecoderInputBuffer decoderInputBuffer, F.b bVar) {
        this.f20455e = k(this.f20455e, decoderInputBuffer, bVar, this.f20453c);
    }

    public void m() {
        a(this.f20454d);
        this.f20454d.d(0L, this.f20452b);
        a aVar = this.f20454d;
        this.f20455e = aVar;
        this.f20456f = aVar;
        this.f20457g = 0L;
        this.f20451a.d();
    }

    public void n() {
        this.f20455e = this.f20454d;
    }

    public int o(InterfaceC0890i interfaceC0890i, int i10, boolean z10) throws IOException {
        int iG = g(i10);
        a aVar = this.f20456f;
        int iC = interfaceC0890i.c(aVar.f20460c.f14366a, aVar.e(this.f20457g), iG);
        if (iC != -1) {
            f(iC);
            return iC;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void p(M0.v vVar, int i10) {
        while (i10 > 0) {
            int iG = g(i10);
            a aVar = this.f20456f;
            vVar.l(aVar.f20460c.f14366a, aVar.e(this.f20457g), iG);
            i10 -= iG;
            f(iG);
        }
    }
}
