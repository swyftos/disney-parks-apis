package a7;

import c6.b0;
import e7.u0;
import java.io.IOException;
import x5.v;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class k extends a {
    private final int o;
    private final long p;
    private final g q;
    private long r;
    private volatile boolean s;
    private boolean t;

    public k(c6.g gVar, c6.k kVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j10, g gVar2) {
        super(gVar, kVar, aVar, i, obj, j, j2, j3, j4, j5);
        this.o = i2;
        this.p = j10;
        this.q = gVar2;
    }

    private void m(c cVar) {
        if (v.q(this.d.n)) {
            androidx.media3.common.a aVar = this.d;
            int i = aVar.N;
            if ((i <= 1 && aVar.O <= 1) || i == -1 || aVar.O == -1) {
                return;
            }
            u0 u0VarD = cVar.d(0, 4);
            androidx.media3.common.a aVar2 = this.d;
            int i2 = aVar2.N * aVar2.O;
            long j = (this.h - this.g) / ((long) i2);
            for (int i3 = 1; i3 < i2; i3++) {
                u0VarD.a(new e0(), 0);
                u0VarD.b(((long) i3) * j, 0, 0, 0, null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public final void a() throws IOException {
        c cVarJ = j();
        if (this.r == 0) {
            cVarJ.b(this.p);
            g gVar = this.q;
            g.b bVarL = l(cVarJ);
            long j = this.k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.p;
            long j3 = this.l;
            gVar.c(bVarL, j2, j3 != -9223372036854775807L ? j3 - this.p : -9223372036854775807L);
        }
        try {
            c6.k kVarE = this.b.e(this.r);
            b0 b0Var = this.i;
            e7.k kVar = new e7.k(b0Var, kVarE.g, b0Var.open(kVarE));
            do {
                try {
                    if (this.s) {
                        break;
                    }
                } catch (Throwable th2) {
                    this.r = kVar.getPosition() - this.b.g;
                    throw th2;
                }
            } while (this.q.a(kVar));
            m(cVarJ);
            this.r = kVar.getPosition() - this.b.g;
            n();
            c6.j.a(this.i);
            this.t = !this.s;
        } catch (Throwable th3) {
            n();
            c6.j.a(this.i);
            throw th3;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public final void c() {
        this.s = true;
    }

    @Override // a7.n
    public long g() {
        return this.j + ((long) this.o);
    }

    @Override // a7.n
    public boolean h() {
        return this.t;
    }

    protected g.b l(c cVar) {
        return cVar;
    }

    protected void n() {
    }
}
