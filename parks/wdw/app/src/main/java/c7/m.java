package c7;

import j6.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public final class m extends f {
    private final g j;
    private g.b k;
    private j7.g l;
    private long m;
    private volatile boolean n;

    public m(j6.f fVar, j6.j jVar, androidx.media3.common.a aVar, int i, Object obj, g gVar) {
        super(fVar, jVar, 2, aVar, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.j = gVar;
    }

    @Override // f7.m.e
    public void cancelLoad() {
        this.n = true;
    }

    public void e(g.b bVar) {
        this.k = bVar;
    }

    @Override // f7.m.e
    public void load() throws IOException {
        if (this.m == 0) {
            this.j.b(this.k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            j6.j jVarE = this.b.e(this.m);
            w wVar = this.i;
            j7.k kVar = new j7.k(wVar, jVarE.g, wVar.b(jVarE));
            while (!this.n && this.j.a(kVar)) {
                try {
                } catch (Throwable th2) {
                    this.m = kVar.getPosition() - this.b.g;
                    this.l = this.j.getChunkIndex();
                    throw th2;
                }
            }
            this.m = kVar.getPosition() - this.b.g;
            this.l = this.j.getChunkIndex();
            j6.i.a(this.i);
        } catch (Throwable th3) {
            j6.i.a(this.i);
            throw th3;
        }
    }
}
