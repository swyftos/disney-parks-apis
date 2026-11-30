package c7;

import androidx.preference.Preference;
import j7.u0;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class p extends a {
    private final int o;
    private final androidx.media3.common.a p;
    private long q;
    private boolean r;

    public p(j6.f fVar, j6.j jVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3, int i2, androidx.media3.common.a aVar2) {
        super(fVar, jVar, aVar, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.o = i2;
        this.p = aVar2;
    }

    @Override // f7.m.e
    public void cancelLoad() {
    }

    @Override // c7.n
    public boolean f() {
        return this.r;
    }

    @Override // f7.m.e
    public void load() throws IOException {
        c cVarH = h();
        cVarH.b(0L);
        u0 u0VarTrack = cVarH.track(0, this.o);
        u0VarTrack.d(this.p);
        try {
            long jB = this.i.b(this.b.e(this.q));
            if (jB != -1) {
                jB += this.q;
            }
            j7.k kVar = new j7.k(this.i, this.q, jB);
            for (int iG = 0; iG != -1; iG = u0VarTrack.g(kVar, Preference.DEFAULT_ORDER, true)) {
                this.q += (long) iG;
            }
            u0VarTrack.c(this.g, 1, (int) this.q, 0, null);
            j6.i.a(this.i);
            this.r = true;
        } catch (Throwable th2) {
            j6.i.a(this.i);
            throw th2;
        }
    }
}
