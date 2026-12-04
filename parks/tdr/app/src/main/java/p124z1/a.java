package p124z1;

import N0.C0574a;
import N0.G;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p023e1.C1163s;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.K;

/* JADX INFO: compiled from: DefaultOggSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f21799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f21801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f21802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f21803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f21804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f21805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f21806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f21807l;

    /* JADX INFO: compiled from: DefaultOggSeeker.java */
    private final class b implements J {
        private b() {
        }

        @Override // p023e1.J
        public J.a d(long j5) {
            return new J.a(new K(j5, G.p((a.this.f21797b + BigInteger.valueOf(a.this.f21799d.c(j5)).multiply(BigInteger.valueOf(a.this.f21798c - a.this.f21797b)).divide(BigInteger.valueOf(a.this.f21801f)).longValue()) - 30000, a.this.f21797b, a.this.f21798c - 1)));
        }

        @Override // p023e1.J
        public boolean i() {
            return true;
        }

        @Override // p023e1.J
        public long m() {
            return a.this.f21799d.b(a.this.f21801f);
        }
    }

    public a(i iVar, long j5, long j6, long j7, long j8, boolean z4) {
        C0574a.a(j5 >= 0 && j6 > j5);
        this.f21799d = iVar;
        this.f21797b = j5;
        this.f21798c = j6;
        if (j7 == j6 - j5 || z4) {
            this.f21801f = j8;
            this.f21800e = 4;
        } else {
            this.f21800e = 0;
        }
        this.f21796a = new f();
    }

    private long i(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f21804i == this.f21805j) {
            return -1L;
        }
        long position = interfaceC1162q.getPosition();
        if (!this.f21796a.d(interfaceC1162q, this.f21805j)) {
            long j5 = this.f21804i;
            if (j5 != position) {
                return j5;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f21796a.a(interfaceC1162q, false);
        interfaceC1162q.g();
        long j6 = this.f21803h;
        f fVar = this.f21796a;
        long j7 = fVar.f21826c;
        long j8 = j6 - j7;
        int i5 = fVar.f21831h + fVar.f21832i;
        if (0 <= j8 && j8 < 72000) {
            return -1L;
        }
        if (j8 < 0) {
            this.f21805j = position;
            this.f21807l = j7;
        } else {
            this.f21804i = interfaceC1162q.getPosition() + ((long) i5);
            this.f21806k = this.f21796a.f21826c;
        }
        long j9 = this.f21805j;
        long j10 = this.f21804i;
        if (j9 - j10 < 100000) {
            this.f21805j = j10;
            return j10;
        }
        long position2 = interfaceC1162q.getPosition() - (((long) i5) * (j8 <= 0 ? 2L : 1L));
        long j11 = this.f21805j;
        long j12 = this.f21804i;
        return G.p(position2 + ((j8 * (j11 - j12)) / (this.f21807l - this.f21806k)), j12, j11 - 1);
    }

    private void k(InterfaceC1162q interfaceC1162q) throws IOException {
        while (true) {
            this.f21796a.c(interfaceC1162q);
            this.f21796a.a(interfaceC1162q, false);
            f fVar = this.f21796a;
            if (fVar.f21826c > this.f21803h) {
                interfaceC1162q.g();
                return;
            } else {
                interfaceC1162q.m(fVar.f21831h + fVar.f21832i);
                this.f21804i = interfaceC1162q.getPosition();
                this.f21806k = this.f21796a.f21826c;
            }
        }
    }

    @Override // p124z1.g
    public long a(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5 = this.f21800e;
        if (i5 == 0) {
            long position = interfaceC1162q.getPosition();
            this.f21802g = position;
            this.f21800e = 1;
            long j5 = this.f21798c - 65307;
            if (j5 > position) {
                return j5;
            }
        } else if (i5 != 1) {
            if (i5 == 2) {
                long jI = i(interfaceC1162q);
                if (jI != -1) {
                    return jI;
                }
                this.f21800e = 3;
            } else if (i5 != 3) {
                if (i5 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(interfaceC1162q);
            this.f21800e = 4;
            return -(this.f21806k + 2);
        }
        this.f21801f = j(interfaceC1162q);
        this.f21800e = 4;
        return this.f21802g;
    }

    @Override // p124z1.g
    public void c(long j5) {
        this.f21803h = G.p(j5, 0L, this.f21801f - 1);
        this.f21800e = 2;
        this.f21804i = this.f21797b;
        this.f21805j = this.f21798c;
        this.f21806k = 0L;
        this.f21807l = this.f21801f;
    }

    @Override // p124z1.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f21801f != 0) {
            return new b();
        }
        return null;
    }

    long j(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f21796a.b();
        if (!this.f21796a.c(interfaceC1162q)) {
            throw new EOFException();
        }
        this.f21796a.a(interfaceC1162q, false);
        f fVar = this.f21796a;
        interfaceC1162q.m(fVar.f21831h + fVar.f21832i);
        long j5 = this.f21796a.f21826c;
        while (true) {
            f fVar2 = this.f21796a;
            if ((fVar2.f21825b & 4) == 4 || !fVar2.c(interfaceC1162q) || interfaceC1162q.getPosition() >= this.f21798c || !this.f21796a.a(interfaceC1162q, true)) {
                break;
            }
            f fVar3 = this.f21796a;
            if (!C1163s.e(interfaceC1162q, fVar3.f21831h + fVar3.f21832i)) {
                break;
            }
            j5 = this.f21796a.f21826c;
        }
        return j5;
    }
}
