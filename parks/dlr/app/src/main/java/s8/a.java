package s8;

import h6.c0;
import j7.m0;
import j7.p0;
import j7.q;
import j7.r;
import j7.s;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a implements q {
    private final c0 a = new c0(4);
    private final p0 b = new p0(-1, -1, "image/webp");

    @Override // j7.q
    public void b(s sVar) {
        this.b.b(sVar);
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        return this.b.e(rVar, m0Var);
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        this.a.b0(4);
        rVar.peekFully(this.a.f(), 0, 4);
        if (this.a.S() != 1380533830) {
            return false;
        }
        rVar.advancePeekPosition(4);
        this.a.b0(4);
        rVar.peekFully(this.a.f(), 0, 4);
        return this.a.S() == 1464156752;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.b.seek(j, j2);
    }
}
