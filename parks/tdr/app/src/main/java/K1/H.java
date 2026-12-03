package K1;

import java.io.IOException;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: TsDurationReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2268a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2273f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.B f2269b = new N0.B(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2274g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2275h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2276i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f2270c = new N0.v();

    H(int i5) {
        this.f2268a = i5;
    }

    private int a(InterfaceC1162q interfaceC1162q) {
        this.f2270c.R(N0.G.f3057f);
        this.f2271d = true;
        interfaceC1162q.g();
        return 0;
    }

    private int f(InterfaceC1162q interfaceC1162q, p023e1.I i5, int i6) throws IOException {
        int iMin = (int) Math.min(this.f2268a, interfaceC1162q.b());
        long j5 = 0;
        if (interfaceC1162q.getPosition() != j5) {
            i5.f16994a = j5;
            return 1;
        }
        this.f2270c.Q(iMin);
        interfaceC1162q.g();
        interfaceC1162q.o(this.f2270c.e(), 0, iMin);
        this.f2274g = g(this.f2270c, i6);
        this.f2272e = true;
        return 0;
    }

    private long g(N0.v vVar, int i5) {
        int iG = vVar.g();
        for (int iF = vVar.f(); iF < iG; iF++) {
            if (vVar.e()[iF] == 71) {
                long jC = L.c(vVar, iF, i5);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(InterfaceC1162q interfaceC1162q, p023e1.I i5, int i6) throws IOException {
        long jB = interfaceC1162q.b();
        int iMin = (int) Math.min(this.f2268a, jB);
        long j5 = jB - ((long) iMin);
        if (interfaceC1162q.getPosition() != j5) {
            i5.f16994a = j5;
            return 1;
        }
        this.f2270c.Q(iMin);
        interfaceC1162q.g();
        interfaceC1162q.o(this.f2270c.e(), 0, iMin);
        this.f2275h = i(this.f2270c, i6);
        this.f2273f = true;
        return 0;
    }

    private long i(N0.v vVar, int i5) {
        int iF = vVar.f();
        int iG = vVar.g();
        for (int i6 = iG - 188; i6 >= iF; i6--) {
            if (L.b(vVar.e(), iF, iG, i6)) {
                long jC = L.c(vVar, i6, i5);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f2276i;
    }

    public N0.B c() {
        return this.f2269b;
    }

    public boolean d() {
        return this.f2271d;
    }

    public int e(InterfaceC1162q interfaceC1162q, p023e1.I i5, int i6) throws IOException {
        if (i6 <= 0) {
            return a(interfaceC1162q);
        }
        if (!this.f2273f) {
            return h(interfaceC1162q, i5, i6);
        }
        if (this.f2275h == -9223372036854775807L) {
            return a(interfaceC1162q);
        }
        if (!this.f2272e) {
            return f(interfaceC1162q, i5, i6);
        }
        long j5 = this.f2274g;
        if (j5 == -9223372036854775807L) {
            return a(interfaceC1162q);
        }
        this.f2276i = this.f2269b.c(this.f2275h) - this.f2269b.b(j5);
        return a(interfaceC1162q);
    }
}
