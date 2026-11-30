package c7;

import android.content.Context;
import android.view.Surface;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u {
    private final b a;
    private final w b;
    private final long c;
    private boolean d;
    private long g;
    private boolean j;
    private boolean m;
    private boolean n;
    private boolean o;
    private int e = 0;
    private long f = -9223372036854775807L;
    private long h = -9223372036854775807L;
    private long i = -9223372036854775807L;
    private float k = 1.0f;
    private z5.i l = z5.i.a;

    public static class a {
        private long a = -9223372036854775807L;
        private long b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.a = -9223372036854775807L;
            this.b = -9223372036854775807L;
        }

        public long f() {
            return this.a;
        }

        public long g() {
            return this.b;
        }
    }

    public interface b {
        /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
        boolean K(long j, long j2, long j3, boolean z, boolean z2);

        boolean n(long j, long j2);

        boolean u(long j, long j2, boolean z);
    }

    public u(Context context, b bVar, long j) {
        this.a = bVar;
        this.c = j;
        this.b = new w(context);
    }

    private long b(long j, long j2, long j3) {
        long j4 = (long) ((j3 - j) / ((double) this.k));
        return this.d ? j4 - (t0.U0(this.l.elapsedRealtime()) - j2) : j4;
    }

    private void f(int i) {
        this.e = Math.min(this.e, i);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    private boolean q(long j, long j2, long j3) {
        if (this.i != -9223372036854775807L && !this.j) {
            return false;
        }
        int i = this.e;
        if (i == 0) {
            return this.d;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return j >= j3;
        }
        if (i != 3) {
            throw new IllegalStateException();
        }
        long jU0 = t0.U0(this.l.elapsedRealtime()) - this.g;
        if (this.d) {
            if (!this.o) {
                long j4 = this.f;
                if (j4 != -9223372036854775807L && j4 != j) {
                    if (this.a.n(j2, jU0)) {
                        return true;
                    }
                }
            } else if (this.a.n(j2, jU0)) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        if (this.e == 0) {
            this.e = 1;
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    public int c(long j, long j2, long j3, long j4, boolean z, boolean z2, a aVar) {
        aVar.h();
        if (this.d && this.f == -9223372036854775807L) {
            this.f = j2;
        }
        if (this.h != j) {
            this.b.f(j);
            this.h = j;
        }
        aVar.a = b(j2, j3, j);
        if (z && !z2) {
            return 3;
        }
        if (!this.m) {
            if (this.a.K(aVar.a, j2, j3, z2, true)) {
                return 4;
            }
            if (this.d && aVar.a < 30000) {
                return 3;
            }
            this.n = true;
            return 5;
        }
        if (q(j2, aVar.a, j4)) {
            return 0;
        }
        if (!this.d || j2 == this.f) {
            return 5;
        }
        long jNanoTime = this.l.nanoTime();
        aVar.b = this.b.a((aVar.a * 1000) + jNanoTime, j);
        aVar.a = (aVar.b - jNanoTime) / 1000;
        boolean z3 = (this.i == -9223372036854775807L || this.j) ? false : true;
        if (this.a.K(aVar.a, j2, j3, z2, z3)) {
            return 4;
        }
        if (this.a.u(aVar.a, j3, z2)) {
            return z3 ? 3 : 2;
        }
        return aVar.a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z) {
        if (z && (this.e == 3 || (!this.m && this.n))) {
            this.i = -9223372036854775807L;
            return true;
        }
        if (this.i == -9223372036854775807L) {
            return false;
        }
        if (this.l.elapsedRealtime() < this.i) {
            return true;
        }
        this.i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z) {
        this.j = z;
        this.i = this.c > 0 ? this.l.elapsedRealtime() + this.c : -9223372036854775807L;
    }

    public boolean g() {
        boolean z = this.e != 3;
        this.e = 3;
        this.g = t0.U0(this.l.elapsedRealtime());
        return z;
    }

    public void h() {
        this.d = true;
        this.g = t0.U0(this.l.elapsedRealtime());
        this.b.i();
    }

    public void i() {
        this.d = false;
        this.i = -9223372036854775807L;
        this.b.j();
    }

    public void j(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                throw new IllegalStateException();
            }
            f(2);
        }
        this.b.h();
    }

    public void k() {
        this.b.h();
        this.h = -9223372036854775807L;
        this.f = -9223372036854775807L;
        f(1);
        this.i = -9223372036854775807L;
    }

    public void l(int i) {
        this.b.m(i);
    }

    public void m(z5.i iVar) {
        this.l = iVar;
    }

    public void n(float f) {
        this.b.e(f);
    }

    public void o(Surface surface) {
        this.m = surface != null;
        this.n = false;
        this.b.k(surface);
        f(1);
    }

    public void p(float f) {
        com.google.common.base.p.d(f > 0.0f);
        if (f == this.k) {
            return;
        }
        this.k = f;
        this.b.g(f);
    }
}
