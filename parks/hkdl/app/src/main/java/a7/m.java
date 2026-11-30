package a7;

import c6.b0;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m extends f {
    private final g j;
    private g.b k;
    private e7.g l;
    private long m;
    private volatile boolean n;

    public m(c6.g gVar, c6.k kVar, androidx.media3.common.a aVar, int i, Object obj, g gVar2) {
        super(gVar, kVar, 2, aVar, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.j = gVar2;
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void a() throws IOException {
        if (this.m == 0) {
            this.j.c(this.k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            c6.k kVarE = this.b.e(this.m);
            b0 b0Var = this.i;
            e7.k kVar = new e7.k(b0Var, kVarE.g, b0Var.open(kVarE));
            while (!this.n && this.j.a(kVar)) {
                try {
                } catch (Throwable th2) {
                    this.m = kVar.getPosition() - this.b.g;
                    this.l = this.j.b();
                    throw th2;
                }
            }
            this.m = kVar.getPosition() - this.b.g;
            this.l = this.j.b();
            c6.j.a(this.i);
        } catch (Throwable th3) {
            c6.j.a(this.i);
            throw th3;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void c() {
        this.n = true;
    }

    public void g(g.b bVar) {
        this.k = bVar;
    }
}
