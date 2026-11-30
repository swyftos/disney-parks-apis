package l7;

import e7.m0;
import e7.p0;
import e7.q;
import e7.r;
import e7.s;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    @Override // e7.q
    public void a(long j, long j2) {
        this.a.a(j, j2);
    }

    @Override // e7.q
    public void b(s sVar) {
        this.a.b(sVar);
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws IOException {
        return this.a.c(rVar, m0Var);
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        return this.b ? c.a(rVar, false) : this.a.f(rVar);
    }

    @Override // e7.q
    public void release() {
        this.a.release();
    }
}
