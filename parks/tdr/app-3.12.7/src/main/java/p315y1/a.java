package p315y1;

import M0.C1466a;
import M0.G;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p042d1.C3283s;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.K;

/* JADX INFO: compiled from: DefaultOggSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f60815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f60816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f60817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f60818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f60819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f60820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f60821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f60822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f60823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f60824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f60825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f60826l;

    /* JADX INFO: compiled from: DefaultOggSeeker.java */
    private final class b implements J {
        private b() {
        }

        @Override // p042d1.J
        public J.a d(long j10) {
            return new J.a(new K(j10, G.p((a.this.f60816b + BigInteger.valueOf(a.this.f60818d.c(j10)).multiply(BigInteger.valueOf(a.this.f60817c - a.this.f60816b)).divide(BigInteger.valueOf(a.this.f60820f)).longValue()) - 30000, a.this.f60816b, a.this.f60817c - 1)));
        }

        @Override // p042d1.J
        public boolean g() {
            return true;
        }

        @Override // p042d1.J
        public long m() {
            return a.this.f60818d.b(a.this.f60820f);
        }
    }

    public a(i iVar, long j10, long j11, long j12, long j13, boolean z10) {
        C1466a.a(j10 >= 0 && j11 > j10);
        this.f60818d = iVar;
        this.f60816b = j10;
        this.f60817c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f60820f = j13;
            this.f60819e = 4;
        } else {
            this.f60819e = 0;
        }
        this.f60815a = new f();
    }

    private long i(InterfaceC3282q interfaceC3282q) throws IOException {
        if (this.f60823i == this.f60824j) {
            return -1L;
        }
        long position = interfaceC3282q.getPosition();
        if (!this.f60815a.d(interfaceC3282q, this.f60824j)) {
            long j10 = this.f60823i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f60815a.a(interfaceC3282q, false);
        interfaceC3282q.f();
        long j11 = this.f60822h;
        f fVar = this.f60815a;
        long j12 = fVar.f60845c;
        long j13 = j11 - j12;
        int i10 = fVar.f60850h + fVar.f60851i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f60824j = position;
            this.f60826l = j12;
        } else {
            this.f60823i = interfaceC3282q.getPosition() + ((long) i10);
            this.f60825k = this.f60815a.f60845c;
        }
        long j14 = this.f60824j;
        long j15 = this.f60823i;
        if (j14 - j15 < 100000) {
            this.f60824j = j15;
            return j15;
        }
        long position2 = interfaceC3282q.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f60824j;
        long j17 = this.f60823i;
        return G.p(position2 + ((j13 * (j16 - j17)) / (this.f60826l - this.f60825k)), j17, j16 - 1);
    }

    private void k(InterfaceC3282q interfaceC3282q) throws IOException {
        while (true) {
            this.f60815a.c(interfaceC3282q);
            this.f60815a.a(interfaceC3282q, false);
            f fVar = this.f60815a;
            if (fVar.f60845c > this.f60822h) {
                interfaceC3282q.f();
                return;
            } else {
                interfaceC3282q.m(fVar.f60850h + fVar.f60851i);
                this.f60823i = interfaceC3282q.getPosition();
                this.f60825k = this.f60815a.f60845c;
            }
        }
    }

    @Override // p315y1.g
    public long a(InterfaceC3282q interfaceC3282q) throws IOException {
        int i10 = this.f60819e;
        if (i10 == 0) {
            long position = interfaceC3282q.getPosition();
            this.f60821g = position;
            this.f60819e = 1;
            long j10 = this.f60817c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jI = i(interfaceC3282q);
                if (jI != -1) {
                    return jI;
                }
                this.f60819e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(interfaceC3282q);
            this.f60819e = 4;
            return -(this.f60825k + 2);
        }
        this.f60820f = j(interfaceC3282q);
        this.f60819e = 4;
        return this.f60821g;
    }

    @Override // p315y1.g
    public void c(long j10) {
        this.f60822h = G.p(j10, 0L, this.f60820f - 1);
        this.f60819e = 2;
        this.f60823i = this.f60816b;
        this.f60824j = this.f60817c;
        this.f60825k = 0L;
        this.f60826l = this.f60820f;
    }

    @Override // p315y1.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f60820f != 0) {
            return new b();
        }
        return null;
    }

    long j(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f60815a.b();
        if (!this.f60815a.c(interfaceC3282q)) {
            throw new EOFException();
        }
        this.f60815a.a(interfaceC3282q, false);
        f fVar = this.f60815a;
        interfaceC3282q.m(fVar.f60850h + fVar.f60851i);
        long j10 = this.f60815a.f60845c;
        while (true) {
            f fVar2 = this.f60815a;
            if ((fVar2.f60844b & 4) == 4 || !fVar2.c(interfaceC3282q) || interfaceC3282q.getPosition() >= this.f60817c || !this.f60815a.a(interfaceC3282q, true)) {
                break;
            }
            f fVar3 = this.f60815a;
            if (!C3283s.e(interfaceC3282q, fVar3.f60850h + fVar3.f60851i)) {
                break;
            }
            j10 = this.f60815a.f60845c;
        }
        return j10;
    }
}
