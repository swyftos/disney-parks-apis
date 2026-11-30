package c7;

import e6.v;
import h6.c0;
import j6.w;
import j7.u0;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class k extends a {
    private final int o;
    private final long p;
    private final g q;
    private long r;
    private volatile boolean s;
    private boolean t;

    public k(j6.f fVar, j6.j jVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j10, g gVar) {
        super(fVar, jVar, aVar, i, obj, j, j2, j3, j4, j5);
        this.o = i2;
        this.p = j10;
        this.q = gVar;
    }

    private void k(c cVar) {
        if (v.q(this.d.n)) {
            androidx.media3.common.a aVar = this.d;
            int i = aVar.N;
            if ((i <= 1 && aVar.O <= 1) || i == -1 || aVar.O == -1) {
                return;
            }
            u0 u0VarTrack = cVar.track(0, 4);
            androidx.media3.common.a aVar2 = this.d;
            int i2 = aVar2.N * aVar2.O;
            long j = (this.h - this.g) / ((long) i2);
            for (int i3 = 1; i3 < i2; i3++) {
                u0VarTrack.e(new c0(), 0);
                u0VarTrack.c(((long) i3) * j, 0, 0, 0, null);
            }
        }
    }

    @Override // f7.m.e
    public final void cancelLoad() {
        this.s = true;
    }

    @Override // c7.n
    public long e() {
        return this.j + ((long) this.o);
    }

    @Override // c7.n
    public boolean f() {
        return this.t;
    }

    protected g.b j(c cVar) {
        return cVar;
    }

    protected void l() {
    }

    @Override // f7.m.e
    public final void load() throws IOException {
        c cVarH = h();
        if (this.r == 0) {
            cVarH.b(this.p);
            g gVar = this.q;
            g.b bVarJ = j(cVarH);
            long j = this.k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.p;
            long j3 = this.l;
            gVar.b(bVarJ, j2, j3 != -9223372036854775807L ? j3 - this.p : -9223372036854775807L);
        }
        try {
            j6.j jVarE = this.b.e(this.r);
            w wVar = this.i;
            j7.k kVar = new j7.k(wVar, jVarE.g, wVar.b(jVarE));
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
            k(cVarH);
            this.r = kVar.getPosition() - this.b.g;
            l();
            j6.i.a(this.i);
            this.t = !this.s;
        } catch (Throwable th3) {
            l();
            j6.i.a(this.i);
            throw th3;
        }
    }
}
