package b7;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public final class z implements c0, c0.a {
    public final d0.b a;
    private final long b;
    private final f7.b c;
    private d0 d;
    private c0 e;
    private c0.a f;
    private a g;
    private boolean h;
    private long i = -9223372036854775807L;

    public interface a {
        void a(d0.b bVar, IOException iOException);

        void b(d0.b bVar);
    }

    public z(d0.b bVar, f7.b bVar2, long j) {
        this.a = bVar;
        this.c = bVar2;
        this.b = j;
    }

    private long k(long j) {
        long j2 = this.i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    @Override // b7.c0
    public long a(long j, l6.d0 d0Var) {
        return ((c0) h6.q0.i(this.e)).a(j, d0Var);
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        c0 c0Var = this.e;
        return c0Var != null && c0Var.b(k1Var);
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.f = aVar;
        c0 c0Var = this.e;
        if (c0Var != null) {
            c0Var.c(this, k(this.b));
        }
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        ((c0) h6.q0.i(this.e)).discardBuffer(j, z);
    }

    public void e(d0.b bVar) {
        long jK = k(this.b);
        c0 c0VarO = ((d0) com.google.common.base.s.s(this.d)).o(bVar, this.c, jK);
        this.e = c0VarO;
        if (this.f != null) {
            c0VarO.c(this, jK);
        }
    }

    @Override // b7.c0.a
    public void f(c0 c0Var) {
        ((c0.a) h6.q0.i(this.f)).f(this);
        a aVar = this.g;
        if (aVar != null) {
            aVar.b(this.a);
        }
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.i = -9223372036854775807L;
        return ((c0) h6.q0.i(this.e)).g(rVarArr, zArr, b1VarArr, zArr2, j);
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return ((c0) h6.q0.i(this.e)).getBufferedPositionUs();
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return ((c0) h6.q0.i(this.e)).getNextLoadPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return ((c0) h6.q0.i(this.e)).getTrackGroups();
    }

    public long i() {
        return this.i;
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        c0 c0Var = this.e;
        return c0Var != null && c0Var.isLoading();
    }

    public long j() {
        return this.b;
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(c0 c0Var) {
        ((c0.a) h6.q0.i(this.f)).d(this);
    }

    public void m(long j) {
        this.i = j;
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        try {
            c0 c0Var = this.e;
            if (c0Var != null) {
                c0Var.maybeThrowPrepareError();
                return;
            }
            d0 d0Var = this.d;
            if (d0Var != null) {
                d0Var.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e) {
            a aVar = this.g;
            if (aVar == null) {
                throw e;
            }
            if (this.h) {
                return;
            }
            this.h = true;
            aVar.a(this.a, e);
        }
    }

    public void n() {
        if (this.e != null) {
            ((d0) com.google.common.base.s.s(this.d)).h(this.e);
        }
    }

    public void o(d0 d0Var) {
        com.google.common.base.s.y(this.d == null);
        this.d = d0Var;
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        return ((c0) h6.q0.i(this.e)).readDiscontinuity();
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        ((c0) h6.q0.i(this.e)).reevaluateBuffer(j);
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        return ((c0) h6.q0.i(this.e)).seekToUs(j);
    }
}
