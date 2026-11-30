package n8;

import e7.m0;
import e7.p0;
import e7.q;
import e7.r;
import e7.s;
import java.io.IOException;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements q {
    private final e0 a = new e0(4);
    private final p0 b = new p0(-1, -1, "image/webp");

    @Override // e7.q
    public void a(long j, long j2) {
        this.b.a(j, j2);
    }

    @Override // e7.q
    public void b(s sVar) {
        this.b.b(sVar);
    }

    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws IOException {
        return this.b.c(rVar, m0Var);
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        this.a.b0(4);
        rVar.f(this.a.f(), 0, 4);
        if (this.a.S() != 1380533830) {
            return false;
        }
        rVar.n(4);
        this.a.b0(4);
        rVar.f(this.a.f(), 0, 4);
        return this.a.S() == 1464156752;
    }

    @Override // e7.q
    public void release() {
    }
}
