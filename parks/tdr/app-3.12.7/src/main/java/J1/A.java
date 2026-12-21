package J1;

import java.io.IOException;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: PsDurationReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3787e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.B f3783a = new M0.B(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f3788f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3789g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3790h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.v f3784b = new M0.v();

    A() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(InterfaceC3282q interfaceC3282q) {
        this.f3784b.R(M0.G.f7404f);
        this.f3785c = true;
        interfaceC3282q.f();
        return 0;
    }

    private int f(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255);
    }

    private int h(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        int iMin = (int) Math.min(20000L, interfaceC3282q.b());
        long j10 = 0;
        if (interfaceC3282q.getPosition() != j10) {
            i10.f32501a = j10;
            return 1;
        }
        this.f3784b.Q(iMin);
        interfaceC3282q.f();
        interfaceC3282q.o(this.f3784b.e(), 0, iMin);
        this.f3788f = i(this.f3784b);
        this.f3786d = true;
        return 0;
    }

    private long i(M0.v vVar) {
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

    private int j(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        long jB = interfaceC3282q.b();
        int iMin = (int) Math.min(20000L, jB);
        long j10 = jB - ((long) iMin);
        if (interfaceC3282q.getPosition() != j10) {
            i10.f32501a = j10;
            return 1;
        }
        this.f3784b.Q(iMin);
        interfaceC3282q.f();
        interfaceC3282q.o(this.f3784b.e(), 0, iMin);
        this.f3789g = k(this.f3784b);
        this.f3787e = true;
        return 0;
    }

    private long k(M0.v vVar) {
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

    public static long l(M0.v vVar) {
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
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f3790h;
    }

    public M0.B d() {
        return this.f3783a;
    }

    public boolean e() {
        return this.f3785c;
    }

    public int g(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        if (!this.f3787e) {
            return j(interfaceC3282q, i10);
        }
        if (this.f3789g == -9223372036854775807L) {
            return b(interfaceC3282q);
        }
        if (!this.f3786d) {
            return h(interfaceC3282q, i10);
        }
        long j10 = this.f3788f;
        if (j10 == -9223372036854775807L) {
            return b(interfaceC3282q);
        }
        this.f3790h = this.f3783a.c(this.f3789g) - this.f3783a.b(j10);
        return b(interfaceC3282q);
    }
}
