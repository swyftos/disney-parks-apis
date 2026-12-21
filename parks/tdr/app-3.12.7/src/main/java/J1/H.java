package J1;

import java.io.IOException;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: TsDurationReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3823a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3828f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.B f3824b = new M0.B(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3829g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3830h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f3831i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f3825c = new M0.v();

    H(int i10) {
        this.f3823a = i10;
    }

    private int a(InterfaceC3282q interfaceC3282q) {
        this.f3825c.R(M0.G.f7404f);
        this.f3826d = true;
        interfaceC3282q.f();
        return 0;
    }

    private int f(InterfaceC3282q interfaceC3282q, p042d1.I i10, int i11) throws IOException {
        int iMin = (int) Math.min(this.f3823a, interfaceC3282q.b());
        long j10 = 0;
        if (interfaceC3282q.getPosition() != j10) {
            i10.f32501a = j10;
            return 1;
        }
        this.f3825c.Q(iMin);
        interfaceC3282q.f();
        interfaceC3282q.o(this.f3825c.e(), 0, iMin);
        this.f3829g = g(this.f3825c, i11);
        this.f3827e = true;
        return 0;
    }

    private long g(M0.v vVar, int i10) {
        int iG = vVar.g();
        for (int iF = vVar.f(); iF < iG; iF++) {
            if (vVar.e()[iF] == 71) {
                long jC = L.c(vVar, iF, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(InterfaceC3282q interfaceC3282q, p042d1.I i10, int i11) throws IOException {
        long jB = interfaceC3282q.b();
        int iMin = (int) Math.min(this.f3823a, jB);
        long j10 = jB - ((long) iMin);
        if (interfaceC3282q.getPosition() != j10) {
            i10.f32501a = j10;
            return 1;
        }
        this.f3825c.Q(iMin);
        interfaceC3282q.f();
        interfaceC3282q.o(this.f3825c.e(), 0, iMin);
        this.f3830h = i(this.f3825c, i11);
        this.f3828f = true;
        return 0;
    }

    private long i(M0.v vVar, int i10) {
        int iF = vVar.f();
        int iG = vVar.g();
        for (int i11 = iG - 188; i11 >= iF; i11--) {
            if (L.b(vVar.e(), iF, iG, i11)) {
                long jC = L.c(vVar, i11, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f3831i;
    }

    public M0.B c() {
        return this.f3824b;
    }

    public boolean d() {
        return this.f3826d;
    }

    public int e(InterfaceC3282q interfaceC3282q, p042d1.I i10, int i11) throws IOException {
        if (i11 <= 0) {
            return a(interfaceC3282q);
        }
        if (!this.f3828f) {
            return h(interfaceC3282q, i10, i11);
        }
        if (this.f3830h == -9223372036854775807L) {
            return a(interfaceC3282q);
        }
        if (!this.f3827e) {
            return f(interfaceC3282q, i10, i11);
        }
        long j10 = this.f3829g;
        if (j10 == -9223372036854775807L) {
            return a(interfaceC3282q);
        }
        this.f3831i = this.f3824b.c(this.f3830h) - this.f3824b.b(j10);
        return a(interfaceC3282q);
    }
}
