package K1;

import java.io.IOException;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: PsDurationReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2232e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.B f2228a = new N0.B(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f2233f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2234g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2235h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.v f2229b = new N0.v();

    A() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(InterfaceC1162q interfaceC1162q) {
        this.f2229b.R(N0.G.f3057f);
        this.f2230c = true;
        interfaceC1162q.g();
        return 0;
    }

    private int f(byte[] bArr, int i5) {
        return ((bArr[i5] & 255) << 24) | ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5 + 2] & 255) << 8) | (bArr[i5 + 3] & 255);
    }

    private int h(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        int iMin = (int) Math.min(20000L, interfaceC1162q.b());
        long j5 = 0;
        if (interfaceC1162q.getPosition() != j5) {
            i5.f16994a = j5;
            return 1;
        }
        this.f2229b.Q(iMin);
        interfaceC1162q.g();
        interfaceC1162q.o(this.f2229b.e(), 0, iMin);
        this.f2233f = i(this.f2229b);
        this.f2231d = true;
        return 0;
    }

    private long i(N0.v vVar) {
        int iG = vVar.g();
        for (int iF = vVar.f(); iF < iG - 3; iF++) {
            if (f(vVar.e(), iF) == 442) {
                vVar.U(iF + 4);
                long jL = l(vVar);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        long jB = interfaceC1162q.b();
        int iMin = (int) Math.min(20000L, jB);
        long j5 = jB - ((long) iMin);
        if (interfaceC1162q.getPosition() != j5) {
            i5.f16994a = j5;
            return 1;
        }
        this.f2229b.Q(iMin);
        interfaceC1162q.g();
        interfaceC1162q.o(this.f2229b.e(), 0, iMin);
        this.f2234g = k(this.f2229b);
        this.f2232e = true;
        return 0;
    }

    private long k(N0.v vVar) {
        int iF = vVar.f();
        for (int iG = vVar.g() - 4; iG >= iF; iG--) {
            if (f(vVar.e(), iG) == 442) {
                vVar.U(iG + 4);
                long jL = l(vVar);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(N0.v vVar) {
        int iF = vVar.f();
        if (vVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        vVar.l(bArr, 0, 9);
        vVar.U(iF);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b5 = bArr[0];
        long j5 = (((((long) b5) & 56) >> 3) << 30) | ((((long) b5) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b6 = bArr[2];
        return j5 | (((((long) b6) & 248) >> 3) << 15) | ((((long) b6) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f2235h;
    }

    public N0.B d() {
        return this.f2228a;
    }

    public boolean e() {
        return this.f2230c;
    }

    public int g(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        if (!this.f2232e) {
            return j(interfaceC1162q, i5);
        }
        if (this.f2234g == -9223372036854775807L) {
            return b(interfaceC1162q);
        }
        if (!this.f2231d) {
            return h(interfaceC1162q, i5);
        }
        long j5 = this.f2233f;
        if (j5 == -9223372036854775807L) {
            return b(interfaceC1162q);
        }
        this.f2235h = this.f2228a.c(this.f2234g) - this.f2228a.b(j5);
        return b(interfaceC1162q);
    }
}
