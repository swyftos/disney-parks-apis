package h8;

import b8.k;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h implements k {
    private final c a;
    private final long[] b;
    private final Map<String, g> c;
    private final Map<String, e> d;
    private final Map<String, String> e;

    public h(c cVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.a = cVar;
        this.d = map2;
        this.e = map3;
        this.c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.b = cVar.j();
    }

    @Override // b8.k
    public long b(int i) {
        return this.b[i];
    }

    @Override // b8.k
    public int c() {
        return this.b.length;
    }

    @Override // b8.k
    public int d(long j) {
        int iD = t0.d(this.b, j, false, false);
        if (iD < this.b.length) {
            return iD;
        }
        return -1;
    }

    @Override // b8.k
    public List<y5.a> e(long j) {
        return this.a.h(j, this.c, this.d, this.e);
    }
}
