package androidx.media3.exoplayer.rtsp;

import android.os.SystemClock;
import j7.m0;
import j7.n0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class e implements j7.q {
    private final y6.k a;
    private final int d;
    private j7.s g;
    private boolean h;
    private boolean k;
    private final h6.c0 b = new h6.c0(65507);
    private final h6.c0 c = new h6.c0();
    private final Object e = new Object();
    private final g f = new g();
    private volatile long i = -9223372036854775807L;
    private volatile int j = -1;
    private long l = -9223372036854775807L;
    private long m = -9223372036854775807L;

    public e(h hVar, int i) {
        this.d = i;
        this.a = (y6.k) com.google.common.base.s.s(new y6.a().a(hVar));
    }

    private static long a(long j) {
        return j - 30;
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.a.c(sVar, this.d);
        sVar.endTracks();
        sVar.e(new n0.b(-9223372036854775807L));
        this.g = sVar;
    }

    @Override // j7.q
    public int e(j7.r rVar, m0 m0Var) throws IOException {
        com.google.common.base.s.s(this.g);
        int i = rVar.read(this.b.f(), 0, 65507);
        if (i == -1) {
            return -1;
        }
        if (i == 0) {
            return 0;
        }
        this.b.f0(0);
        this.b.e0(i);
        x6.a aVarD = x6.a.d(this.b);
        if (aVarD == null) {
            return 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jA = a(jElapsedRealtime);
        this.f.d(aVarD, jElapsedRealtime);
        x6.a aVarE = this.f.e(jA);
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
            this.a.a(this.i, this.j);
            this.h = true;
        }
        synchronized (this.e) {
            try {
                if (!this.k) {
                    do {
                        this.c.c0(aVarE.k);
                        this.a.b(this.c, aVarE.h, aVarE.g, aVarE.e);
                        aVarE = this.f.e(jA);
                    } while (aVarE != null);
                } else if (this.l != -9223372036854775807L && this.m != -9223372036854775807L) {
                    this.f.f();
                    this.a.seek(this.l, this.m);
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

    @Override // j7.q
    public boolean f(j7.r rVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    public boolean g() {
        return this.h;
    }

    public void h() {
        synchronized (this.e) {
            this.k = true;
        }
    }

    public void i(int i) {
        this.j = i;
    }

    public void j(long j) {
        this.i = j;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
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
}
