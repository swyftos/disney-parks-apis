package androidx.media3.exoplayer.rtsp;

import android.os.SystemClock;
import e7.m0;
import e7.n0;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e implements e7.q {
    private final u6.k a;
    private final int d;
    private e7.s g;
    private boolean h;
    private boolean k;
    private final z5.e0 b = new z5.e0(65507);
    private final z5.e0 c = new z5.e0();
    private final Object e = new Object();
    private final g f = new g();
    private volatile long i = -9223372036854775807L;
    private volatile int j = -1;
    private long l = -9223372036854775807L;
    private long m = -9223372036854775807L;

    public e(h hVar, int i) {
        this.d = i;
        this.a = (u6.k) com.google.common.base.p.s(new u6.a().a(hVar));
    }

    private static long g(long j) {
        return j - 30;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        synchronized (this.e) {
            try {
                if (!this.k) {
                    this.k = true;
                }
                this.l = j;
                this.m = j2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        this.a.d(sVar, this.d);
        sVar.p();
        sVar.k(new n0.b(-9223372036854775807L));
        this.g = sVar;
    }

    @Override // e7.q
    public int c(e7.r rVar, m0 m0Var) throws IOException {
        com.google.common.base.p.s(this.g);
        int i = rVar.read(this.b.f(), 0, 65507);
        if (i == -1) {
            return -1;
        }
        if (i == 0) {
            return 0;
        }
        this.b.f0(0);
        this.b.e0(i);
        t6.a aVarD = t6.a.d(this.b);
        if (aVarD == null) {
            return 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jG = g(jElapsedRealtime);
        this.f.d(aVarD, jElapsedRealtime);
        t6.a aVarE = this.f.e(jG);
        if (aVarE == null) {
            return 0;
        }
        if (!this.h) {
            if (this.i == -9223372036854775807L) {
                this.i = aVarE.h;
            }
            if (this.j == -1) {
                this.j = aVarE.g;
            }
            this.a.b(this.i, this.j);
            this.h = true;
        }
        synchronized (this.e) {
            try {
                if (!this.k) {
                    do {
                        this.c.c0(aVarE.k);
                        this.a.c(this.c, aVarE.h, aVarE.g, aVarE.e);
                        aVarE = this.f.e(jG);
                    } while (aVarE != null);
                } else if (this.l != -9223372036854775807L && this.m != -9223372036854775807L) {
                    this.f.f();
                    this.a.a(this.l, this.m);
                    this.k = false;
                    this.l = -9223372036854775807L;
                    this.m = -9223372036854775807L;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 0;
    }

    @Override // e7.q
    public boolean f(e7.r rVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    public boolean h() {
        return this.h;
    }

    public void i() {
        synchronized (this.e) {
            this.k = true;
        }
    }

    public void j(int i) {
        this.j = i;
    }

    public void k(long j) {
        this.i = j;
    }

    @Override // e7.q
    public void release() {
    }
}
