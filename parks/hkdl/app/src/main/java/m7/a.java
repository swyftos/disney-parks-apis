package m7;

import e7.m0;
import e7.p0;
import e7.q;
import e7.r;
import e7.s;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements q {
    private final q a;

    public a(int i) {
        if ((i & 1) != 0) {
            this.a = new p0(65496, 2, "image/jpeg");
        } else {
            this.a = new b();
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
        return this.a.f(rVar);
    }

    @Override // e7.q
    public void release() {
        this.a.release();
    }
}
