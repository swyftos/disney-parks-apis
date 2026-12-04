package K1;

import N0.C0574a;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C1153h;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;

/* JADX INFO: renamed from: K1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdtsExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0413h implements InterfaceC1161p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p023e1.u f2356m = new p023e1.u() { // from class: K1.g
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return C0413h.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0414i f2358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0.v f2359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final N0.v f2360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N0.u f2361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p023e1.r f2362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2368l;

    public C0413h() {
        this(0);
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new C0413h()};
    }

    private void g(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f2366j) {
            return;
        }
        this.f2365i = -1;
        interfaceC1162q.g();
        long j5 = 0;
        if (interfaceC1162q.getPosition() == 0) {
            m(interfaceC1162q);
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            try {
                if (interfaceC1162q.e(this.f2360d.e(), 0, 2, true)) {
                    this.f2360d.U(0);
                    if (!C0414i.m(this.f2360d.N())) {
                        break;
                    }
                    if (interfaceC1162q.e(this.f2360d.e(), 0, 4, true)) {
                        this.f2361e.p(14);
                        int iH = this.f2361e.h(13);
                        if (iH <= 6) {
                            this.f2366j = true;
                            throw ParserException.a("Malformed ADTS stream", null);
                        }
                        j5 += (long) iH;
                        i6++;
                        if (i6 != 1000 && interfaceC1162q.n(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i5 = i6;
            break;
        }
        interfaceC1162q.g();
        if (i5 > 0) {
            this.f2365i = (int) (j5 / ((long) i5));
        } else {
            this.f2365i = -1;
        }
        this.f2366j = true;
    }

    private static int i(int i5, long j5) {
        return (int) ((((long) i5) * 8000000) / j5);
    }

    private p023e1.J j(long j5, boolean z4) {
        return new C1153h(j5, this.f2364h, i(this.f2365i, this.f2358b.k()), this.f2365i, z4);
    }

    @RequiresNonNull({"extractorOutput"})
    private void l(long j5, boolean z4) {
        if (this.f2368l) {
            return;
        }
        boolean z5 = (this.f2357a & 1) != 0 && this.f2365i > 0;
        if (z5 && this.f2358b.k() == -9223372036854775807L && !z4) {
            return;
        }
        if (!z5 || this.f2358b.k() == -9223372036854775807L) {
            this.f2362f.q(new e1.J.b(-9223372036854775807L));
        } else {
            this.f2362f.q(j(j5, (this.f2357a & 2) != 0));
        }
        this.f2368l = true;
    }

    private int m(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5 = 0;
        while (true) {
            interfaceC1162q.o(this.f2360d.e(), 0, 10);
            this.f2360d.U(0);
            if (this.f2360d.K() != 4801587) {
                break;
            }
            this.f2360d.V(3);
            int iG = this.f2360d.G();
            i5 += iG + 10;
            interfaceC1162q.k(iG);
        }
        interfaceC1162q.g();
        interfaceC1162q.k(i5);
        if (this.f2364h == -1) {
            this.f2364h = i5;
        }
        return i5;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f2367k = false;
        this.f2358b.b();
        this.f2363g = j6;
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        int iM = m(interfaceC1162q);
        int i5 = iM;
        int i6 = 0;
        int i7 = 0;
        do {
            interfaceC1162q.o(this.f2360d.e(), 0, 2);
            this.f2360d.U(0);
            if (C0414i.m(this.f2360d.N())) {
                i6++;
                if (i6 >= 4 && i7 > 188) {
                    return true;
                }
                interfaceC1162q.o(this.f2360d.e(), 0, 4);
                this.f2361e.p(14);
                int iH = this.f2361e.h(13);
                if (iH <= 6) {
                    i5++;
                    interfaceC1162q.g();
                    interfaceC1162q.k(i5);
                } else {
                    interfaceC1162q.k(iH - 6);
                    i7 += iH;
                }
            } else {
                i5++;
                interfaceC1162q.g();
                interfaceC1162q.k(i5);
            }
            i6 = 0;
            i7 = 0;
        } while (i5 - iM < 8192);
        return false;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        C0574a.i(this.f2362f);
        long jB = interfaceC1162q.b();
        int i6 = this.f2357a;
        if ((i6 & 2) != 0 || ((i6 & 1) != 0 && jB != -1)) {
            g(interfaceC1162q);
        }
        int iC = interfaceC1162q.c(this.f2359c.e(), 0, 2048);
        boolean z4 = iC == -1;
        l(jB, z4);
        if (z4) {
            return -1;
        }
        this.f2359c.U(0);
        this.f2359c.T(iC);
        if (!this.f2367k) {
            this.f2358b.f(this.f2363g, 4);
            this.f2367k = true;
        }
        this.f2358b.c(this.f2359c);
        return 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        this.f2362f = rVar;
        this.f2358b.d(rVar, new K.d(0, 1));
        rVar.n();
    }

    public C0413h(int i5) {
        this.f2357a = (i5 & 2) != 0 ? i5 | 1 : i5;
        this.f2358b = new C0414i(true);
        this.f2359c = new N0.v(2048);
        this.f2365i = -1;
        this.f2364h = -1L;
        N0.v vVar = new N0.v(10);
        this.f2360d = vVar;
        this.f2361e = new N0.u(vVar.e());
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
