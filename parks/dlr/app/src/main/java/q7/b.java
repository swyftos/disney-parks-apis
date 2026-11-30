package q7;

import j7.m0;
import j7.p0;
import j7.q;
import j7.r;
import j7.s;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements q {
    private final q a;
    private final boolean b;

    public b(int i) {
        boolean z = (i & 1) != 0;
        this.b = z;
        if (z) {
            this.a = new p0(-1, -1, "image/heif");
        } else {
            this.a = new a();
        }
    }

    @Override // j7.q
    public void b(s sVar) {
        this.a.b(sVar);
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        return this.a.e(rVar, m0Var);
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        return this.b ? c.a(rVar, false) : this.a.f(rVar);
    }

    @Override // j7.q
    public void release() {
        this.a.release();
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.a.seek(j, j2);
    }
}
