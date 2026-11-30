package a7;

import e7.u0;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Deprecated
public final class p extends a {
    private final int o;
    private final androidx.media3.common.a p;
    private long q;
    private boolean r;

    public p(c6.g gVar, c6.k kVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3, int i2, androidx.media3.common.a aVar2) {
        super(gVar, kVar, aVar, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.o = i2;
        this.p = aVar2;
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void a() throws IOException {
        c cVarJ = j();
        cVarJ.b(0L);
        u0 u0VarD = cVarJ.d(0, this.o);
        u0VarD.g(this.p);
        try {
            long jOpen = this.i.open(this.b.e(this.q));
            if (jOpen != -1) {
                jOpen += this.q;
            }
            e7.k kVar = new e7.k(this.i, this.q, jOpen);
            for (int iD = 0; iD != -1; iD = u0VarD.d(kVar, Integer.MAX_VALUE, true)) {
                this.q += (long) iD;
            }
            u0VarD.b(this.g, 1, (int) this.q, 0, null);
            c6.j.a(this.i);
            this.r = true;
        } catch (Throwable th2) {
            c6.j.a(this.i);
            throw th2;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void c() {
    }

    @Override // a7.n
    public boolean h() {
        return this.r;
    }
}
